package com.agrovalle.connect.repository;

import com.agrovalle.connect.model.MensajeContacto;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MensajeContactoRepository extends JpaRepository<MensajeContacto, Long> {
    List<MensajeContacto> findByAgricultorId(Long agricultorId);
}
