package com.agrovalle.connect.controller;

import com.agrovalle.connect.dto.MensajeContactoRequest;
import com.agrovalle.connect.dto.MensajeContactoResponse;
import com.agrovalle.connect.service.ContactoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/contactos")
public class ContactoController {

    private final ContactoService contactoService;

    public ContactoController(ContactoService contactoService) {
        this.contactoService = contactoService;
    }

    @PostMapping
    public ResponseEntity<MensajeContactoResponse> contactarAgricultor(
            Authentication authentication,
            @Valid @RequestBody MensajeContactoRequest request) {
        MensajeContactoResponse enviado = contactoService.enviarMensaje(authentication.getName(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(enviado);
    }
}
