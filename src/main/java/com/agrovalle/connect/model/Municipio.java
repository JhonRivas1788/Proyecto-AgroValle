package com.agrovalle.connect.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;

@Entity
@Table(name = "municipios")
public class Municipio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, unique = true, length = 100)
    private String nombre;

    @Column(name = "tarifa_flete", nullable = false, precision = 12, scale = 2)
    private BigDecimal tarifaFlete;

    public Municipio() {
    }

    public Municipio(String nombre, BigDecimal tarifaFlete) {
        this.nombre = nombre;
        this.tarifaFlete = tarifaFlete;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public BigDecimal getTarifaFlete() {
        return tarifaFlete;
    }

    public void setTarifaFlete(BigDecimal tarifaFlete) {
        this.tarifaFlete = tarifaFlete;
    }
}
