# Retrospectiva — Sprint 4 — AgroValle Connect (Cierre del Proyecto)

**Fecha:** 02 de diciembre de 2026. **Facilitador:** Jhon Stiven Rivas Angulo (Scrum Master). **Participantes:** Jhon Stiven Rivas Angulo, Reinaldo Daniel Niño Belalcazar, Kevin Andres Rosero Mestizo y Luis Eduardo Vera Orejuela.

## CONTINUE — Lo que funcionó

| Práctica | Por qué funcionó |
| :--- | :--- |
| Mantener velocidad estable entre sprints (promedio 15.75 SP/sprint) | Permitió cumplir el 100% del Product Backlog (63 SP) sin arrastrar deuda técnica al cierre. |
| Documentar la arquitectura como código con Mermaid.js y ADRs | Mantuvo sincronizados los diagramas de secuencia, colaboración, componentes y despliegue dentro del mismo repositorio Git. |
| Automatizar puertas de calidad con Husky + Checkstyle + JaCoCo + GitHub Actions | Garantizó que la rama `main` permaneciera siempre estable e integrable hasta la versión `v3.0.0-final`. |

## STOP — Lo que no debe repetirse

| Problema / Práctica | Impacto observado |
| :--- | :--- |
| Postergar la actualización de actas de sprints hasta el cierre final | Concentró carga documental en los últimos días antes de la sustentación. |

## START — Acciones para evolución futura del producto

| Acción de mejora | Responsable | Criterio de verificación |
| :--- | :--- | :--- |
| Incorporar paginación y pasarela de pagos en una futura versión `v4.0` | Equipo AgroValle Connect | Nuevas historias priorizadas en el Product Backlog |
| Mantener pruebas de humo sobre `/api/v1/estado` antes de cada demostración en vivo | Scrum Master | Instancia PaaS activa y verificada previo a la sustentación |
