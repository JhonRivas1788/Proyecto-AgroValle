# Retrospectiva — Sprint 1 — AgroValle Connect

**Fecha:** 30 de septiembre de 2026. **Facilitador:** Jhon Stiven Rivas Angulo (Scrum Master). **Participantes:** Jhon Stiven Rivas Angulo, Reinaldo Daniel Niño Belalcazar, Kevin Andres Rosero Mestizo y Luis Eduardo Vera Orejuela.

## CONTINUE — Lo que funcionó

| Práctica | Por qué funcionó |
| :--- | :--- |
| Uso de Bean Validation (`@Pattern`, `@Email`, `@Size`) en DTOs | Simplificó la validación de entradas antes de llegar a la capa de servicio. |
| Sincronizaciones Daily Scrum documentadas (`bitacora-daily-scrum.md`) | Permitió detectar y resolver rápido bloqueos de configuración en Checkstyle y H2. |

## STOP — Lo que no debe repetirse

| Problema / Práctica | Impacto observado |
| :--- | :--- |
| Escribir líneas superiores a 120 caracteres en clases y pruebas | Activó rechazos de Checkstyle (`LineLength`) durante los commits (`cbd74c8`). |
| Acumular revisiones de código al cierre del sprint | Generó congestión temporal en la columna *Code Review* del tablero Kanban. |

## START — Acciones de mejora para el Sprint 2

| Acción de mejora | Responsable | Criterio de verificación |
| :--- | :--- | :--- |
| Ejecutar `./mvnw checkstyle:check` localmente antes de cada commit | Todos los Developers | Commits limpios sin fallos de estilo |
| Implementar el patrón GoF Strategy para eliminar condicionales en tarifas de flete | Jhon Stiven Rivas Angulo | Interfaz `EstrategiaFlete` con implementaciones por municipio |
