# Sprint 4 Review — AgroValle Connect (Cierre v3.0.0-final)

**Fecha:** 02 de diciembre de 2026. **Participantes:** Jhon Stiven Rivas Angulo (Scrum Master), Reinaldo Daniel Niño Belalcazar (Product Owner), Kevin Andres Rosero Mestizo (Developer) y Luis Eduardo Vera Orejuela (Developer).

## 1. Resultado e Incremento Entregado

Se completaron **12 de 12 Story Points** comprometidos (**100% de cumplimiento**), alcanzando los **63 Story Points totales** del Product Backlog (`15 + 18 + 18 + 12 SP`). El sistema quedó cerrado con mensajería directa comprador-agricultor, manejo global de errores sin exposición de trazas internas, 7 diagramas UML en Mermaid.js, registros ADR, métricas cuantitativas de flujo e interfaz web conectada a producción.

## 2. Tabla de Entregables Verificados

| Entregable / HU | Estado | Evidencia Técnica en el Repositorio |
| :--- | :---: | :--- |
| HU-11: Mensajería directa entre compradores y agricultores | Hecho | `ContactoController.java` (`POST /api/v1/contactos`), `ContactoService.java` |
| HU-12: Manejo centralizado de excepciones HTTP (400, 403, 404, 409) | Hecho | `ManejadorErrores.java` (`@RestControllerAdvice`) |
| HU-13: 7 Diagramas UML en Mermaid.js y Decisiones Arquitectónicas (ADRs) | Hecho | Commit `ffff1b6` (`docs/diseno/diagramas-uml.md`, `ADR-001`, `ADR-002`) |
| HU-15: Métricas ágiles (Velocity 15.75 SP, CFD, Lead/Cycle Time) e interfaz web | Hecho | Commit `6c38665` (`docs/metrics/sprint-metrics-corte3.md`, `index.html`) |

## 3. Verificación de Definition of Done (DoD)

- [x] 100% de las 15 Historias de Usuario en estado `Done` tanto en `BACKLOG.md` como en GitHub Projects.
- [x] Cobertura JaCoCo del **81%** y **0 errores de Checkstyle**.
- [x] Sistema desplegado y operativo en `https://proyecto-agrovalle.onrender.com/api/v1/estado`.
