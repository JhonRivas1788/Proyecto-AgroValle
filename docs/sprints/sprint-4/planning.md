# Planificación del Sprint 4 — Cierre Técnico, UML Avanzado y Release Final

**Fecha:** 01 de diciembre de 2026. **Participantes:** Jhon Stiven Rivas Angulo (Scrum Master), Reinaldo Daniel Niño Belalcazar (Product Owner), Kevin Andres Rosero Mestizo (Developer) y Luis Eduardo Vera Orejuela (Developer).

## 1. Objetivo del Sprint 4 (Sprint Goal)

> **"Consolidar los módulos complementarios de contacto y manejo global de excepciones, completar la documentación arquitectónica (7 diagramas UML en Mermaid, ADRs y métricas ágiles de flujo) y liberar la versión final `v3.0.0-final` para la sustentación."**

- **Compromiso del Sprint:** 12 Story Points.
- **WIP Limits:** `In Progress <= 3` | `Code Review / Testing <= 2`.

## 2. Historias de Usuario y Tareas Planeadas

| HU | Historia de Usuario | Story Points | Responsable | Entregable Técnico |
| :--- | :--- | :---: | :--- | :--- |
| HU-11 | Contacto Directo Comprador-Agricultor | 3 | Luis Eduardo Vera Orejuela | `MensajeContacto.java`, `ContactoService.java`, `ContactoController.java` (`POST /api/v1/contactos`) |
| HU-12 | Manejador Global de Excepciones REST | 3 | Kevin Andres Rosero Mestizo | `ManejadorErrores.java` (`@RestControllerAdvice` con 7 excepciones de dominio) |
| HU-13 | Migración Relacional 3FN con Flyway y Documentación UML/ADRs | 3 | Jhon Stiven Rivas Angulo | `V1__schema_inicial.sql`, `docs/diseno/diagramas-uml.md`, `docs/architecture-decisions/ADR-001` y `ADR-002` |
| HU-15 | Endpoint de Salud, Métricas de Flujo y Release `v3.0.0-final` | 3 | Reinaldo Daniel Niño Belalcazar | `EstadoController.java`, `docs/metrics/sprint-metrics-corte3.md`, `index.html`, informe final PDF |
| **Total** | | **12 SP** | | |
