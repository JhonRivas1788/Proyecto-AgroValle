package com.agrovalle.connect.controller;

import java.time.Instant;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class EstadoController {

    @GetMapping("/estado")
    public ResponseEntity<Map<String, Object>> estado() {
        return ResponseEntity.ok(Map.of(
                "servicio", "AgroValle Connect API",
                "estado", "UP",
                "version", "v3.0.0-final",
                "timestamp", Instant.now().toString()
        ));
    }
}
