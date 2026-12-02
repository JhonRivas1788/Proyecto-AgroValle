package com.agrovalle.connect.service;

import com.agrovalle.connect.dto.CrearPedidoRequest;
import com.agrovalle.connect.dto.ItemPedidoRequest;
import com.agrovalle.connect.dto.ItemPedidoResponse;
import com.agrovalle.connect.dto.PedidoResponse;
import com.agrovalle.connect.event.PedidoCreadoEvent;
import com.agrovalle.connect.exception.AccesoDenegadoException;
import com.agrovalle.connect.exception.MunicipioNoPermitidoException;
import com.agrovalle.connect.exception.RecursoNoEncontradoException;
import com.agrovalle.connect.exception.StockInsuficienteException;
import com.agrovalle.connect.model.DetallePedido;
import com.agrovalle.connect.model.Municipio;
import com.agrovalle.connect.model.Pedido;
import com.agrovalle.connect.model.Producto;
import com.agrovalle.connect.model.Usuario;
import com.agrovalle.connect.repository.MunicipioRepository;
import com.agrovalle.connect.repository.PedidoRepository;
import com.agrovalle.connect.repository.ProductoRepository;
import com.agrovalle.connect.repository.UsuarioRepository;
import com.agrovalle.connect.service.flete.CalculadoraFleteService;
import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ProductoRepository productoRepository;
    private final UsuarioRepository usuarioRepository;
    private final MunicipioRepository municipioRepository;
    private final CalculadoraFleteService calculadoraFleteService;
    private final ApplicationEventPublisher eventPublisher;

    public PedidoService(
            PedidoRepository pedidoRepository,
            ProductoRepository productoRepository,
            UsuarioRepository usuarioRepository,
            MunicipioRepository municipioRepository,
            CalculadoraFleteService calculadoraFleteService,
            ApplicationEventPublisher eventPublisher) {
        this.pedidoRepository = pedidoRepository;
        this.productoRepository = productoRepository;
        this.usuarioRepository = usuarioRepository;
        this.municipioRepository = municipioRepository;
        this.calculadoraFleteService = calculadoraFleteService;
        this.eventPublisher = eventPublisher;
    }

    @Transactional
    public PedidoResponse crearPedido(String correoComprador, CrearPedidoRequest request) {
        Usuario comprador = usuarioRepository.findByCorreoIgnoreCase(correoComprador)
                .orElseThrow(() -> new RecursoNoEncontradoException("Comprador no encontrado."));

        if (!"COMPRADOR".equals(comprador.getRol())) {
            throw new AccesoDenegadoException("Solo los usuarios con rol COMPRADOR pueden crear pedidos.");
        }

        Municipio municipioDestino = municipioRepository.findByNombreIgnoreCase(request.municipioDestino().trim())
                .orElseThrow(() -> new MunicipioNoPermitidoException(
                        "Municipio de destino no valido: " + request.municipioDestino()));

        Map<Long, Integer> cantidadesPorProducto = new LinkedHashMap<>();
        for (ItemPedidoRequest item : request.items()) {
            cantidadesPorProducto.merge(item.productoId(), item.cantidad(), Integer::sum);
        }

        Pedido pedido = new Pedido();
        pedido.setComprador(comprador);
        pedido.setMunicipioDestino(municipioDestino);

        BigDecimal subtotalProductos = BigDecimal.ZERO;
        int totalUnidades = 0;

        for (Map.Entry<Long, Integer> entrada : cantidadesPorProducto.entrySet()) {
            Long productoId = entrada.getKey();
            int cantidad = entrada.getValue();

            Producto producto = productoRepository.findById(productoId)
                    .orElseThrow(() -> new RecursoNoEncontradoException(
                            "Producto no encontrado con ID: " + productoId));

            if (producto.getStockDisponible() < cantidad) {
                throw new StockInsuficienteException(
                        "Stock insuficiente para '" + producto.getNombre()
                                + "'. Disponible: " + producto.getStockDisponible());
            }

            producto.setStockDisponible(producto.getStockDisponible() - cantidad);
            productoRepository.save(producto);

            BigDecimal subtotalItem = producto.getPrecioUnitario()
                    .multiply(BigDecimal.valueOf(cantidad));
            subtotalProductos = subtotalProductos.add(subtotalItem);
            totalUnidades += cantidad;

            DetallePedido detalle = new DetallePedido(producto, cantidad, subtotalItem);
            pedido.agregarDetalle(detalle);
        }

        BigDecimal costoFlete = calculadoraFleteService.calcular(municipioDestino.getNombre(), totalUnidades);
        pedido.setCostoFlete(costoFlete);
        pedido.setTotal(subtotalProductos.add(costoFlete));

        Pedido guardado = pedidoRepository.save(pedido);

        eventPublisher.publishEvent(new PedidoCreadoEvent(
                guardado.getId(),
                comprador.getCorreo(),
                municipioDestino.getNombre(),
                guardado.getCostoFlete(),
                guardado.getTotal()
        ));

        return mapearPedido(guardado);
    }

    @Transactional(readOnly = true)
    public List<PedidoResponse> listarPedidosComprador(String correoComprador) {
        Usuario comprador = usuarioRepository.findByCorreoIgnoreCase(correoComprador)
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado."));
        return pedidoRepository.findByCompradorId(comprador.getId()).stream()
                .map(this::mapearPedido)
                .toList();
    }

    private PedidoResponse mapearPedido(Pedido pedido) {
        List<ItemPedidoResponse> items = pedido.getDetalles().stream()
                .map(d -> new ItemPedidoResponse(
                        d.getProducto().getId(),
                        d.getProducto().getNombre(),
                        d.getCantidad(),
                        d.getProducto().getPrecioUnitario(),
                        d.getSubtotal()
                ))
                .toList();

        return new PedidoResponse(
                pedido.getId(),
                pedido.getComprador().getNombre(),
                pedido.getMunicipioDestino().getNombre(),
                pedido.getCostoFlete(),
                pedido.getTotal(),
                pedido.getEstado(),
                pedido.getFechaCreacion(),
                items
        );
    }
}