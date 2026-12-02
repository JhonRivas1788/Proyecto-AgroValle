# Retrospectiva — Sprint 0 — AgroValle Connect

**Fecha:** 24 de septiembre de 2026. **Facilitador:** Jhon Stiven Rivas Angulo (Scrum Master). **Participantes:** Jhon Stiven Rivas Angulo, Reinaldo Daniel Niño Belalcazar, Kevin Andres Rosero Mestizo y Luis Eduardo Vera Orejuela.

## CONTINUE — Lo que funcionó

| Práctica | Por qué funcionó |
| :--- | :--- |
| Automatizar Checkstyle desde el arranque con Husky (`pre-commit`) | Impidió subir código sin formato estándar desde los primeros commits del equipo. |
| Firmar el `docs/dod.md` antes de codificar historias de negocio | Todos los integrantes tuvieron criterios objetivos para revisar y aprobar entregas. |
| Configurar límites WIP en GitHub Projects (`<= 3` en progreso) | Evitó que el equipo abriera múltiples tareas sin terminar simultáneamente. |

## STOP — Lo que no debe repetirse

| Problema / Práctica | Impacto observado |
| :--- | :--- |
| Subir documentos en formatos `.txt` duplicados junto a `.md` | Obligó a realizar limpieza posterior en el commit `181e75d` para unificar en Markdown. |
| No documentar requisitos locales de `JAVA_HOME` en el `README.md` | Generó bloqueos iniciales en algunos equipos al dispararse el hook de Husky. |

## START — Acciones de mejora para el Sprint de Diseño

| Acción de mejora | Responsable | Criterio de verificación |
| :--- | :--- | :--- |
| Documentar los comandos de verificación Maven (`./mvnw clean verify`) en `README.md` | Kevin Andres Rosero Mestizo | Guía clara visible en la raíz del repositorio |
| Estandarizar todas las actas y especificaciones en formato Markdown (`.md`) | Luis Eduardo Vera Orejuela | Cero archivos `.txt` residuales en `docs/` |
