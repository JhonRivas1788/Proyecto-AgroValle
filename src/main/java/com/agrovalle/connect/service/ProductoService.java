package com.agrovalle.connect.service;

import com.agrovalle.connect.dto.OfertaCatalogoResponse;
import com.agrovalle.connect.dto.PromedioPrecioResponse;
import com.agrovalle.connect.dto.PublicarCosechaRequest;
import com.agrovalle.connect.event.CosechaPublicadaEvent;
import com.agrovalle.connect.exception.AccesoDenegadoException;
import com.agrovalle.connect.exception.RecursoNoEncontradoException;
import com.agrovalle.connect.model.Categoria;
import com.agrovalle.connect.model.Finca;
import com.agrovalle.connect.model.Producto;
import com.agrovalle.connect.model.Usuario;
import com.agrovalle.connect.repository.CategoriaRepository;
import com.agrovalle.connect.repository.FincaRepository;
import com.agrovalle.connect.repository.ProductoRepository;
import com.agrovalle.connect.repository.UsuarioRepository;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final FincaRepository fincaRepository;
    private final CategoriaRepository categoriaRepository;
    private final UsuarioRepository usuarioRepository;
    private final ApplicationEventPublisher eventPublisher;

    public ProductoService(
            ProductoRepository productoRepository,
            FincaRepository fincaRepository,
            CategoriaRepository categoriaRepository,
            UsuarioRepository usuarioRepository,
            ApplicationEventPublisher eventPublisher) {
        this.productoRepository = productoRepository;
        this.fincaRepository = fincaRepository;
        this.categoriaRepository = categoriaRepository;
        this.usuarioRepository = usuarioRepository;
        this.eventPublisher = eventPublisher;
    }

    @Transactional
    public OfertaCatalogoResponse publicarCosecha(String correoAgricultor, PublicarCosechaRequest request) {
        Usuario agricultor = usuarioRepository.findByCorreoIgnoreCase(correoAgricultor)
                .orElseThrow(() -> new RecursoNoEncontradoException("Agricultor no encontrado."));

        if (!"AGRICULTOR".equals(agricultor.getRol())) {
            throw new AccesoDenegadoException("Solo los usuarios con rol AGRICULTOR pueden publicar cosechas.");
        }

        Finca finca = fincaRepository.findById(request.fincaId())
                .orElseThrow(() -> new RecursoNoEncontradoException("La finca indicada no existe."));

        if (!finca.getAgricultor().getId().equals(agricultor.getId())) {
            throw new AccesoDenegadoException("No puedes publicar cosechas en una finca de otro agricultor.");
        }

        Categoria categoria = categoriaRepository.findByNombreIgnoreCase(request.categoria().trim())
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Categoria no encontrada: " + request.categoria()));

        Producto producto = new Producto();
        producto.setNombre(request.nombre().trim());
        producto.setPrecioUnitario(request.precioUnitario());
        producto.setStockDisponible(request.stockDisponible());
        producto.setUnidadMedida(request.unidadMedida().trim());
        producto.setFinca(finca);
        producto.setCategoria(categoria);

        Producto guardado = productoRepository.save(producto);

        eventPublisher.publishEvent(new CosechaPublicadaEvent(
                guardado.getId(),
                guardado.getNombre(),
                finca.getMunicipio().getNombre(),
                guardado.getPrecioUnitario(),
                guardado.getStockDisponible()
        ));

        return mapearOferta(guardado);
    }

    @Transactional(readOnly = true)
    public List<OfertaCatalogoResponse> consultarCatalogo(String municipio, String categoria) {
        List<Producto> productos;
        if (municipio != null && !municipio.isBlank()) {
            productos = productoRepository
                    .findByFincaMunicipioNombreIgnoreCaseAndStockDisponibleGreaterThan(municipio.trim(), 0);
        } else if (categoria != null && !categoria.isBlank()) {
            productos = productoRepository
                    .findByCategoriaNombreIgnoreCaseAndStockDisponibleGreaterThan(categoria.trim(), 0);
        } else {
            productos = productoRepository.findByStockDisponibleGreaterThan(0);
        }
        return productos.stream().map(this::mapearOferta).toList();
    }

    @Transactional(readOnly = true)
    public List<PromedioPrecioResponse> obtenerPromediosPrecios() {
        return productoRepository.calcularPromedioPreciosPorProducto().stream()
                .map(fila -> new PromedioPrecioResponse(
                        (String) fila[0],
                        BigDecimal.valueOf(((Number) fila[1]).doubleValue()).setScale(2, RoundingMode.HALF_UP),
                        ((Number) fila[2]).longValue()
                ))
                .toList();
    }

    private OfertaCatalogoResponse mapearOferta(Producto p) {
        return new OfertaCatalogoResponse(
                p.getId(),
                p.getNombre(),
                p.getPrecioUnitario(),
                p.getStockDisponible(),
                p.getUnidadMedida(),
                p.getCategoria().getNombre(),
                p.getFinca().getNombre(),
                p.getFinca().getMunicipio().getNombre(),
                p.getFinca().getAgricultor().getId(),
                p.getFinca().getAgricultor().getNombre()
        );
    }
}