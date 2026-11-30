package com.agrovalle.connect.listener;

import com.agrovalle.connect.event.PedidoCreadoEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class PedidoCreadoListener {

    private static final Logger LOG = LoggerFactory.getLogger(PedidoCreadoListener.class);

    @EventListener
    public void onPedidoCreado(PedidoCreadoEvent event) {
        LOG.info("[OBSERVER - DESPACHO] Orden #{} generada por {} | Destino: {} | Flete: ${} | Total: ${}",
                event.pedidoId(), event.correoComprador(), event.municipioDestino(),
                event.costoFlete(), event.total());
    }
}
