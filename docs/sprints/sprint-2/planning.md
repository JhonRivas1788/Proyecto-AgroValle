# Planificación del Sprint 2 — Cosechas, Catálogo Regional y Strategy de Fletes (Corte 2)

**Fecha:** 01 de octubre de 2026. **Participantes:** Jhon Stiven Rivas Angulo (Scrum Master), Reinaldo Daniel Niño Belalcazar (Product Owner), Kevin Andres Rosero Mestizo (Developer) y Luis Eduardo Vera Orejuela (Developer).

## 1. Objetivo del Sprint 2 (Sprint Goal)

> **"Implementar la publicación de cosechas, la consulta del catálogo filtrado por municipio con cálculo de promedios regionales y el cálculo dinámico de fletes mediante el patrón GoF Strategy."**

- **Compromiso del Sprint:** 18 Story Points.
- **WIP Limits:** `In Progress <= 3` | `Code Review / Testing <= 2`.

## 2. Historias de Usuario y Tareas Planeadas

| HU | Historia de Usuario | Story Points | Responsable | Entregable Técnico |
| :--- | :--- | :---: | :--- | :--- |
| HU-04 | Publicación de Cosechas con notificación de evento | 5 | Kevin Andres Rosero Mestizo | `Producto.java`, `Categoria.java`, `ProductoService.java`, `CosechaPublicadaEvent.java` |
| HU-05 | Catálogo Regional con Filtro por Municipio | 5 | Luis Eduardo Vera Orejuela | `ProductoRepository.java`, `ProductoController.java` (`GET /api/v1/productos`) |
| HU-06 | Cálculo de Promedio de Precios Regionales | 3 | Reinaldo Daniel Niño Belalcazar | `GET /api/v1/productos/promedio-precios`, `PromedioPrecioResponse.java` |
| HU-09 | Cálculo Dinámico de Fletes por Municipio (Patrón Strategy) | 5 | Jhon Stiven Rivas Angulo | `EstrategiaFlete.java`, `CalculadoraFleteService.java`, 7 estrategias municipales, `CalculadoraFleteServiceTest.java` |
| **Total** | | **18 SP** | | |
