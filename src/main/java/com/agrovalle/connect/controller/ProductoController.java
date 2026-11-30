package com.agrovalle.connect.controller;

import com.agrovalle.connect.dto.OfertaCatalogoResponse;
import com.agrovalle.connect.dto.PromedioPrecioResponse;
import com.agrovalle.connect.dto.PublicarCosechaRequest;
import com.agrovalle.connect.service.ProductoService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/productos")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @PostMapping
    public ResponseEntity<OfertaCatalogoResponse> publicarCosecha(
            Authentication authentication,
            @Valid @RequestBody PublicarCosechaRequest request) {
        OfertaCatalogoResponse creada = productoService.publicarCosecha(authentication.getName(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    @GetMapping
    public ResponseEntity<List<OfertaCatalogoResponse>> listarCatalogo(
            @RequestParam(required = false) String municipio,
            @RequestParam(required = false) String categoria) {
        return ResponseEntity.ok(productoService.consultarCatalogo(municipio, categoria));
    }

    @GetMapping("/promedio-precios")
    public ResponseEntity<List<PromedioPrecioResponse>> promediosPrecios() {
        return ResponseEntity.ok(productoService.obtenerPromediosPrecios());
    }
}
