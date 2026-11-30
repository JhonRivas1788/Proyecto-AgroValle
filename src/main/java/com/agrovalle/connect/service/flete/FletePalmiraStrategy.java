package com.agrovalle.connect.service.flete;

import java.math.BigDecimal;
import org.springframework.stereotype.Component;

@Component
public class FletePalmiraStrategy implements EstrategiaFlete {

    private static final BigDecimal TARIFA_BASE = BigDecimal.valueOf(18000L);

    @Override
    public String getMunicipio() {
        return "PALMIRA";
    }

    @Override
    public BigDecimal calcularTarifa(int cantidadUnidades) {
        int factor = Math.max(1, (int) Math.ceil(cantidadUnidades / 10.0));
        return TARIFA_BASE.multiply(BigDecimal.valueOf(factor));
    }
}
