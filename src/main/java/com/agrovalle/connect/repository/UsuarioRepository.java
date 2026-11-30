package com.agrovalle.connect.repository;

import com.agrovalle.connect.model.Usuario;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByCorreoIgnoreCase(String correo);

    boolean existsByCedula(String cedula);

    boolean existsByCorreoIgnoreCase(String correo);
}
