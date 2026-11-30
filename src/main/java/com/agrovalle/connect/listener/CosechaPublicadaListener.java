package com.agrovalle.connect.listener;

import com.agrovalle.connect.event.CosechaPublicadaEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class CosechaPublicadaListener {

    private static final Logger LOG = LoggerFactory.getLogger(CosechaPublicadaListener.class);

    @EventListener
    public void onCosechaPublicada(CosechaPublicadaEvent event) {
        LOG.info("[OBSERVER - CATALOGO] Nueva cosecha publicada: {} (ID {}) en {} | Precio: ${} | Stock: {}",
                event.nombreProducto(), event.productoId(), event.municipio(),
                event.precioUnitario(), event.stock());
    }
}
