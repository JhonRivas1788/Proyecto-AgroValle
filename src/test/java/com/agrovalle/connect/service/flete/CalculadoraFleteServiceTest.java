package com.agrovalle.connect.service.flete;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.agrovalle.connect.exception.MunicipioSinTarifaException;

class CalculadoraFleteServiceTest {

    private CalculadoraFleteService calculadora;

    @BeforeEach
    void setUp() {
        calculadora = new CalculadoraFleteService(List.of(
                new FleteDaguaStrategy(),
                new FletePalmiraStrategy(),
                new FleteBugaStrategy(),
                new FleteTuluaStrategy(),
                new FleteCaicedoniaStrategy(),
                new FleteJamundiStrategy(),
                new FleteCaliStrategy()
        ));
    }

    @Test
    void calcularFleteDaguaYPalmiraExitoso() {
        assertEquals(BigDecimal.valueOf(25000L), calculadora.calcular("Dagua", 5));
        assertEquals(BigDecimal.valueOf(36000L), calculadora.calcular("Palmira", 15));
        assertEquals(BigDecimal.valueOf(30000L), calculadora.calcular("Buga", 1));
        assertEquals(BigDecimal.valueOf(38000L), calculadora.calcular("Tulua", 2));
        assertEquals(BigDecimal.valueOf(45000L), calculadora.calcular("Caicedonia", 3));
        assertEquals(BigDecimal.valueOf(15000L), calculadora.calcular("Jamundi", 4));
        assertEquals(BigDecimal.valueOf(12000L), calculadora.calcular("Cali", 1));
    }

    @Test
    void calcularFleteMunicipioInvalidoLanzaExcepcion() {
        assertThrows(MunicipioSinTarifaException.class, () -> calculadora.calcular("Bogota", 3));
        assertThrows(MunicipioSinTarifaException.class, () -> calculadora.calcular("", 3));
        assertThrows(MunicipioSinTarifaException.class, () -> calculadora.calcular(null, 3));
    }
}
