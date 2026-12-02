package com.agrovalle.connect.service;

import com.agrovalle.connect.dto.MensajeContactoRequest;
import com.agrovalle.connect.dto.MensajeContactoResponse;
import com.agrovalle.connect.exception.AccesoDenegadoException;
import com.agrovalle.connect.exception.RecursoNoEncontradoException;
import com.agrovalle.connect.exception.ReglaNegocioException;
import com.agrovalle.connect.model.MensajeContacto;
import com.agrovalle.connect.model.Producto;
import com.agrovalle.connect.model.Usuario;
import com.agrovalle.connect.repository.MensajeContactoRepository;
import com.agrovalle.connect.repository.ProductoRepository;
import com.agrovalle.connect.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ContactoService {

    private final MensajeContactoRepository mensajeContactoRepository;
    private final UsuarioRepository usuarioRepository;
    private final ProductoRepository productoRepository;

    public ContactoService(
            MensajeContactoRepository mensajeContactoRepository,
            UsuarioRepository usuarioRepository,
            ProductoRepository productoRepository) {
        this.mensajeContactoRepository = mensajeContactoRepository;
        this.usuarioRepository = usuarioRepository;
        this.productoRepository = productoRepository;
    }

    @Transactional
    public MensajeContactoResponse enviarMensaje(String correoComprador, MensajeContactoRequest request) {
        Usuario comprador = usuarioRepository.findByCorreoIgnoreCase(correoComprador)
                .orElseThrow(() -> new RecursoNoEncontradoException("Comprador no encontrado."));

        if (!"COMPRADOR".equals(comprador.getRol())) {
            throw new AccesoDenegadoException("Solo los usuarios con rol COMPRADOR pueden enviar mensajes.");
        }

        Usuario agricultor = usuarioRepository.findById(request.agricultorId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Agricultor destinatario no encontrado."));

        if (!"AGRICULTOR".equals(agricultor.getRol())) {
            throw new ReglaNegocioException("El destinatario seleccionado no es un agricultor registrado.");
        }

        Producto producto = null;
        if (request.productoId() != null) {
            producto = productoRepository.findById(request.productoId())
                    .orElseThrow(() -> new RecursoNoEncontradoException("Producto de referencia no encontrado."));
        }

        MensajeContacto entidad = new MensajeContacto();
        entidad.setComprador(comprador);
        entidad.setAgricultor(agricultor);
        entidad.setProducto(producto);
        entidad.setMensaje(request.mensaje().trim());

        MensajeContacto guardado = mensajeContactoRepository.save(entidad);
        return new MensajeContactoResponse(
                guardado.getId(),
                comprador.getNombre(),
                agricultor.getNombre(),
                producto != null ? producto.getNombre() : "Consulta general",
                guardado.getMensaje(),
                guardado.getFechaEnvio()
        );
    }
}
