package com.agrovalle.connect.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc
class FlujoEndToEndIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void endpointEstadoResponde200Ok() throws Exception {
        mockMvc.perform(get("/api/v1/estado"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.estado").value("UP"));
    }

    @Test
    void flujoCompletoAgricultorCompradorPedidoYObserver() throws Exception {
        String regAgricultor = """
                {
                  "nombre": "Don Pedro Agricultor",
                  "cedula": "10012345",
                  "correo": "pedro.dagua@agrovalle.co",
                  "password": "Password2026*",
                  "rol": "AGRICULTOR",
                  "municipio": "Dagua"
                }
                """;
        MvcResult resAgri = mockMvc.perform(post("/api/v1/auth/registro")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(regAgricultor))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.estado").value("Activo"))
                .andReturn();
        long agricultorId = objectMapper.readTree(resAgri.getResponse().getContentAsString()).get("id").asLong();

        mockMvc.perform(post("/api/v1/auth/registro")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(regAgricultor))
                .andExpect(status().isConflict());

        String regBogota = """
                {
                  "nombre": "Usuario Bogota",
                  "cedula": "99887766",
                  "correo": "bogota@test.co",
                  "password": "Password2026*",
                  "rol": "AGRICULTOR",
                  "municipio": "Bogota"
                }
                """;
        mockMvc.perform(post("/api/v1/auth/registro")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(regBogota))
                .andExpect(status().isBadRequest());

        MvcResult loginAgri = mockMvc.perform(post("/api/v1/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"correo\":\"pedro.dagua@agrovalle.co\",\"password\":\"Password2026*\"}"))
                .andExpect(status().isOk())
                .andReturn();
        String tokenAgricultor = objectMapper.readTree(
                loginAgri.getResponse().getContentAsString()).get("token").asText();

        String fincaJson = """
                {
                  "nombre": "Finca El Mirador",
                  "vereda": "El Queremal",
                  "municipio": "Dagua"
                }
                """;
        mockMvc.perform(post("/api/v1/fincas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(fincaJson))
                .andExpect(status().isUnauthorized());

        MvcResult fincaRes = mockMvc.perform(post("/api/v1/fincas")
                        .header("Authorization", "Bearer " + tokenAgricultor)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(fincaJson))
                .andExpect(status().isCreated())
                .andReturn();
        long fincaId = objectMapper.readTree(fincaRes.getResponse().getContentAsString()).get("id").asLong();

        String cosechaJson = String.format("""
                {
                  "nombre": "Pina Oro Miel",
                  "precioUnitario": 45000,
                  "stockDisponible": 20,
                  "unidadMedida": "Canastilla 20kg",
                  "fincaId": %d,
                  "categoria": "Frutas"
                }
                """, fincaId);
        MvcResult prodRes = mockMvc.perform(post("/api/v1/productos")
                        .header("Authorization", "Bearer " + tokenAgricultor)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(cosechaJson))
                .andExpect(status().isCreated())
                .andReturn();
        long productoId = objectMapper.readTree(prodRes.getResponse().getContentAsString()).get("id").asLong();

        mockMvc.perform(get("/api/v1/productos").param("municipio", "Dagua"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nombre").value("Pina Oro Miel"));

        mockMvc.perform(get("/api/v1/productos/promedio-precios"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].producto").value("Pina Oro Miel"));

        String regComprador = """
                {
                  "nombre": "Supermercados Cali",
                  "cedula": "20054321",
                  "correo": "compras@cali.co",
                  "password": "Password2026*",
                  "rol": "COMPRADOR",
                  "municipio": "Cali"
                }
                """;
        mockMvc.perform(post("/api/v1/auth/registro")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(regComprador))
                .andExpect(status().isCreated());

        MvcResult loginComp = mockMvc.perform(post("/api/v1/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"correo\":\"compras@cali.co\",\"password\":\"Password2026*\"}"))
                .andExpect(status().isOk())
                .andReturn();
        String tokenComprador = objectMapper.readTree(
                loginComp.getResponse().getContentAsString()).get("token").asText();

        String pedidoJson = String.format("""
                {
                  "municipioDestino": "Cali",
                  "items": [
                    { "productoId": %d, "cantidad": 4 }
                  ]
                }
                """, productoId);
        mockMvc.perform(post("/api/v1/pedidos")
                        .header("Authorization", "Bearer " + tokenComprador)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(pedidoJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.costoFlete").value(12000))
                .andExpect(jsonPath("$.total").value(192000));

        String pedidoExcesivo = String.format("""
                {
                  "municipioDestino": "Cali",
                  "items": [
                    { "productoId": %d, "cantidad": 99 }
                  ]
                }
                """, productoId);
        mockMvc.perform(post("/api/v1/pedidos")
                        .header("Authorization", "Bearer " + tokenComprador)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(pedidoExcesivo))
                .andExpect(status().isBadRequest());

        String contactoJson = String.format("""
                {
                  "agricultorId": %d,
                  "productoId": %d,
                  "mensaje": "Buen dia, requerimos 10 canastillas semanales."
                }
                """, agricultorId, productoId);
        mockMvc.perform(post("/api/v1/contactos")
                        .header("Authorization", "Bearer " + tokenComprador)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(contactoJson))
                .andExpect(status().isCreated());
    }
}
