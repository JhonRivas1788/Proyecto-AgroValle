# Retrospectiva — Sprint de Diseño — AgroValle Connect

**Fecha:** 28 de septiembre de 2026. **Facilitador:** Jhon Stiven Rivas Angulo (Scrum Master). **Participantes:** Jhon Stiven Rivas Angulo, Reinaldo Daniel Niño Belalcazar, Kevin Andres Rosero Mestizo y Luis Eduardo Vera Orejuela.

## CONTINUE — Lo que funcionó

| Práctica | Por qué funcionó |
| :--- | :--- |
| Separar tablas maestras (`municipios` y `categorias`) en 3FN | Evitó duplicación de tarifas de flete y facilitó las restricciones referenciales desde el inicio. |
| Usar Java Records para los DTOs de entrada y salida | Eliminó código repetitivo y protegió las entidades JPA frente a exposiciones externas. |

## STOP — Lo que no debe repetirse

| Problema / Práctica | Impacto observado |
| :--- | :--- |
| Mezclar nombres de rutas en español e inglés en borradores de endpoints | Generó confusión inicial entre `/api/agricultores` y `/api/v1/auth`; se unificó todo bajo `/api/v1/*`. |

## START — Acciones de mejora para el Sprint 1

| Acción de mejora | Responsable | Criterio de verificación |
| :--- | :--- | :--- |
| Mantener el prefijo versionado `/api/v1/` en todos los controladores REST | Todos los Developers | 100% de endpoints bajo `/api/v1/*` |
| Implementar `@RestControllerAdvice` centralizado desde las primeras historias | Reinaldo Daniel Niño Belalcazar | Respuestas JSON controladas sin trazas internas |
