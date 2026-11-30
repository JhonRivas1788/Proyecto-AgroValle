package com.agrovalle.connect.service.flete;

import com.agrovalle.connect.exception.MunicipioSinTarifaException;
import java.math.BigDecimal;
import java.text.Normalizer;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class CalculadoraFleteService {

    private final Map<String, EstrategiaFlete> estrategias;

    public CalculadoraFleteService(List<EstrategiaFlete> listaEstrategias) {
        this.estrategias = listaEstrategias.stream()
                .collect(Collectors.toMap(
                        e -> normalizar(e.getMunicipio()),
                        Function.identity()
                ));
    }

    public BigDecimal calcular(String municipio, int cantidadUnidades) {
        if (municipio == null || municipio.isBlank()) {
            throw new MunicipioSinTarifaException("El municipio de destino es obligatorio.");
        }
        EstrategiaFlete estrategia = estrategias.get(normalizar(municipio));
        if (estrategia == null) {
            throw new MunicipioSinTarifaException(
                    "No existe tarifa de flete configurada para el municipio: " + municipio);
        }
        return estrategia.calcularTarifa(cantidadUnidades);
    }

    private String normalizar(String texto) {
        String sinAcentos = Normalizer.normalize(texto.trim(), Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "");
        return sinAcentos.toUpperCase(Locale.ROOT);
    }
}
