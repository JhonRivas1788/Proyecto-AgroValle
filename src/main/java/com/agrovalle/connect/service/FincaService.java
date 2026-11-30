package com.agrovalle.connect.service;

import com.agrovalle.connect.dto.RegistroFincaRequest;
import com.agrovalle.connect.dto.RegistroFincaResponse;
import com.agrovalle.connect.exception.AccesoDenegadoException;
import com.agrovalle.connect.exception.MunicipioNoPermitidoException;
import com.agrovalle.connect.exception.RecursoNoEncontradoException;
import com.agrovalle.connect.model.Finca;
import com.agrovalle.connect.model.Municipio;
import com.agrovalle.connect.model.Usuario;
import com.agrovalle.connect.repository.FincaRepository;
import com.agrovalle.connect.repository.MunicipioRepository;
import com.agrovalle.connect.repository.UsuarioRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class FincaService {

    private final FincaRepository fincaRepository;
    private final UsuarioRepository usuarioRepository;
    private final MunicipioRepository municipioRepository;

    public FincaService(
            FincaRepository fincaRepository,
            UsuarioRepository usuarioRepository,
            MunicipioRepository municipioRepository) {
        this.fincaRepository = fincaRepository;
        this.usuarioRepository = usuarioRepository;
        this.municipioRepository = municipioRepository;
    }

    @Transactional
    public RegistroFincaResponse registrarFinca(String correoAgricultor, RegistroFincaRequest request) {
        Usuario agricultor = usuarioRepository.findByCorreoIgnoreCase(correoAgricultor)
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado."));

        if (!"AGRICULTOR".equals(agricultor.getRol())) {
            throw new AccesoDenegadoException("Solo los usuarios con rol AGRICULTOR pueden registrar fincas.");
        }

        Municipio municipio = municipioRepository.findByNombreIgnoreCase(request.municipio().trim())
                .orElseThrow(() -> new MunicipioNoPermitidoException(
                        "Municipio no habilitado en Valle del Cauca: " + request.municipio()));

        Finca finca = new Finca();
        finca.setNombre(request.nombre().trim());
        finca.setVereda(request.vereda().trim());
        finca.setAgricultor(agricultor);
        finca.setMunicipio(municipio);

        Finca guardada = fincaRepository.save(finca);
        return new RegistroFincaResponse(
                guardada.getId(),
                guardada.getNombre(),
                guardada.getVereda(),
                guardada.getMunicipio().getNombre(),
                agricultor.getNombre()
        );
    }

    @Transactional(readOnly = true)
    public List<RegistroFincaResponse> listarMisFincas(String correoAgricultor) {
        Usuario agricultor = usuarioRepository.findByCorreoIgnoreCase(correoAgricultor)
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado."));
        return fincaRepository.findByAgricultorId(agricultor.getId()).stream()
                .map(f -> new RegistroFincaResponse(
                        f.getId(),
                        f.getNombre(),
                        f.getVereda(),
                        f.getMunicipio().getNombre(),
                        agricultor.getNombre()))
                .toList();
    }
}
