package com.agrovalle.connect.service.flete;

import java.math.BigDecimal;

public interface EstrategiaFlete {

    String getMunicipio();

    BigDecimal calcularTarifa(int cantidadUnidades);
}
