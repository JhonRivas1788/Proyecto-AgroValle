package com.agrovalle.connect.repository;

import com.agrovalle.connect.model.Producto;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    List<Producto> findByStockDisponibleGreaterThan(Integer stockMinimo);

    List<Producto> findByFincaMunicipioNombreIgnoreCaseAndStockDisponibleGreaterThan(
            String municipio, Integer stockMinimo);

    List<Producto> findByCategoriaNombreIgnoreCaseAndStockDisponibleGreaterThan(
            String categoria, Integer stockMinimo);

    @Query("SELECT p.nombre, AVG(p.precioUnitario), COUNT(p) FROM Producto p "
            + "WHERE p.stockDisponible > 0 GROUP BY p.nombre")
    List<Object[]> calcularPromedioPreciosPorProducto();
}
