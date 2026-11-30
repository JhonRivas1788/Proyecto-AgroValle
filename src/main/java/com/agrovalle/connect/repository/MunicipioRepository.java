package com.agrovalle.connect.repository;

import com.agrovalle.connect.model.Municipio;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MunicipioRepository extends JpaRepository<Municipio, Integer> {
    Optional<Municipio> findByNombreIgnoreCase(String nombre);
}
