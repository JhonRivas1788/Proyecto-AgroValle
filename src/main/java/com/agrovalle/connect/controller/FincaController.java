package com.agrovalle.connect.controller;

import com.agrovalle.connect.dto.RegistroFincaRequest;
import com.agrovalle.connect.dto.RegistroFincaResponse;
import com.agrovalle.connect.service.FincaService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/fincas")
public class FincaController {

    private final FincaService fincaService;

    public FincaController(FincaService fincaService) {
        this.fincaService = fincaService;
    }

    @PostMapping
    public ResponseEntity<RegistroFincaResponse> crearFinca(
            Authentication authentication,
            @Valid @RequestBody RegistroFincaRequest request) {
        RegistroFincaResponse creada = fincaService.registrarFinca(authentication.getName(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    @GetMapping
    public ResponseEntity<List<RegistroFincaResponse>> listarFincas(Authentication authentication) {
        return ResponseEntity.ok(fincaService.listarMisFincas(authentication.getName()));
    }
}
