package com.agrovalle.connect.service;

import com.agrovalle.connect.dto.LoginRequest;
import com.agrovalle.connect.dto.LoginResponse;
import com.agrovalle.connect.dto.RegistroRequest;
import com.agrovalle.connect.dto.RegistroResponse;
import com.agrovalle.connect.exception.MunicipioNoPermitidoException;
import com.agrovalle.connect.exception.RecursoDuplicadoException;
import com.agrovalle.connect.exception.ReglaNegocioException;
import com.agrovalle.connect.model.Municipio;
import com.agrovalle.connect.model.Usuario;
import com.agrovalle.connect.repository.MunicipioRepository;
import com.agrovalle.connect.repository.UsuarioRepository;
import com.agrovalle.connect.security.JwtUtil;
import java.util.Locale;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AutenticacionService {

    private final UsuarioRepository usuarioRepository;
    private final MunicipioRepository municipioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AutenticacionService(
            UsuarioRepository usuarioRepository,
            MunicipioRepository municipioRepository,
            PasswordEncoder passwordEncoder,
            JwtUtil jwtUtil) {
        this.usuarioRepository = usuarioRepository;
        this.municipioRepository = municipioRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @Transactional
    public RegistroResponse registrar(RegistroRequest request) {
        String rolNormalizado = request.rol().trim().toUpperCase(Locale.ROOT);
        if (!rolNormalizado.equals("AGRICULTOR") && !rolNormalizado.equals("COMPRADOR")) {
            throw new ReglaNegocioException("El rol debe ser AGRICULTOR o COMPRADOR.");
        }
        if (usuarioRepository.existsByCedula(request.cedula().trim())) {
            throw new RecursoDuplicadoException("La cedula ya se encuentra registrada en el sistema.");
        }
        if (usuarioRepository.existsByCorreoIgnoreCase(request.correo().trim())) {
            throw new RecursoDuplicadoException("El correo electronico ya esta registrado.");
        }

        Municipio municipio = municipioRepository.findByNombreIgnoreCase(request.municipio().trim())
                .orElseThrow(() -> new MunicipioNoPermitidoException(
                        "El municipio '" + request.municipio() + "' no pertenece al catalogo del Valle del Cauca."));

        Usuario usuario = new Usuario();
        usuario.setNombre(request.nombre().trim());
        usuario.setCedula(request.cedula().trim());
        usuario.setCorreo(request.correo().trim().toLowerCase(Locale.ROOT));
        usuario.setPasswordHash(passwordEncoder.encode(request.password()));
        usuario.setRol(rolNormalizado);
        usuario.setMunicipio(municipio);
        usuario.setActivo(true);

        Usuario guardado = usuarioRepository.save(usuario);
        return new RegistroResponse(
                guardado.getId(),
                guardado.getNombre(),
                guardado.getCedula(),
                guardado.getCorreo(),
                guardado.getRol(),
                guardado.getMunicipio().getNombre(),
                "Activo"
        );
    }

    @Transactional(readOnly = true)
    public LoginResponse login(LoginRequest request) {
        Usuario usuario = usuarioRepository.findByCorreoIgnoreCase(request.correo().trim())
                .orElseThrow(() -> new BadCredentialsException("Correo o contrasena incorrectos."));

        if (!passwordEncoder.matches(request.password(), usuario.getPasswordHash())) {
            throw new BadCredentialsException("Correo o contrasena incorrectos.");
        }

        String token = jwtUtil.generarToken(usuario.getCorreo(), usuario.getRol());
        return new LoginResponse(token, "Bearer", usuario.getCorreo(), usuario.getRol());
    }
}
