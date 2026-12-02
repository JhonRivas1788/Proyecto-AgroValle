# Planificación del Sprint 1 — Identidad, Seguridad JWT y Fincas (Corte 1)

**Fecha:** 25 de septiembre de 2026. **Participantes:** Jhon Stiven Rivas Angulo (Scrum Master), Reinaldo Daniel Niño Belalcazar (Product Owner), Kevin Andres Rosero Mestizo (Developer) y Luis Eduardo Vera Orejuela (Developer).

## 1. Objetivo del Sprint 1 (Sprint Goal)

> **"Habilitar el registro de agricultores y compradores del Valle del Cauca, la autenticación stateless mediante tokens JWT y la gestión de fincas productoras sobre arquitectura MVC en 4 capas."**

- **Compromiso del Sprint:** 15 Story Points (dentro de la capacidad del equipo).
- **WIP Limits:** `In Progress <= 3` | `Code Review / Testing <= 2`.

## 2. Historias de Usuario y Tareas Planeadas

| HU | Historia de Usuario | Story Points | Responsable | Entregable Técnico |
| :--- | :--- | :---: | :--- | :--- |
| HU-01 | Registro de Agricultores y Compradores | 5 | Kevin Andres Rosero Mestizo | `Usuario.java`, `Municipio.java`, `RegistroRequest.java`, `AutenticacionService.java`, `AuthController.java` |
| HU-02 | Autenticación Segura con JWT | 5 | Jhon Stiven Rivas Angulo | `SecurityConfig.java`, `JwtUtil.java`, `JwtAuthenticationFilter.java`, `LoginRequest.java` |
| HU-03 | Registro de Fincas Productoras | 3 | Luis Eduardo Vera Orejuela | `Finca.java`, `FincaRepository.java`, `FincaService.java`, `FincaController.java` |
| HU-07 | Consulta de Perfil y Fincas del Agricultor | 2 | Reinaldo Daniel Niño Belalcazar | `GET /api/v1/fincas`, `RegistroFincaResponse.java` |
| **Total** | | **15 SP** | | |
