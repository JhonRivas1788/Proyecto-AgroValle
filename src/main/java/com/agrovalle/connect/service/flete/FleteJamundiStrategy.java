package com.agrovalle.connect.service.flete;

import java.math.BigDecimal;
import org.springframework.stereotype.Component;

@Component
public class FleteJamundiStrategy implements EstrategiaFlete {

    private static final BigDecimal TARIFA_BASE = BigDecimal.valueOf(15000L);

    @Override
    public String getMunicipio() {
        return "JAMUNDI";
    }

    @Override
    public BigDecimal calcularTarifa(int cantidadUnidades) {
        int factor = Math.max(1, (int) Math.ceil(cantidadUnidades / 10.0));
        return TARIFA_BASE.multiply(BigDecimal.valueOf(factor));
    }
}
