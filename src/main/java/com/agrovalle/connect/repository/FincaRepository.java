package com.agrovalle.connect.repository;

import com.agrovalle.connect.model.Finca;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FincaRepository extends JpaRepository<Finca, Long> {
    List<Finca> findByAgricultorId(Long agricultorId);
}
