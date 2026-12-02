# Retrospectiva — Sprint 3 — AgroValle Connect

**Fecha:** 01 de diciembre de 2026. **Facilitador:** Jhon Stiven Rivas Angulo (Scrum Master). **Participantes:** Jhon Stiven Rivas Angulo, Reinaldo Daniel Niño Belalcazar, Kevin Andres Rosero Mestizo y Luis Eduardo Vera Orejuela.

## CONTINUE — Lo que funcionó

| Práctica | Por qué funcionó |
| :--- | :--- |
| Pruebas de integración completas con `MockMvc` (`FlujoEndToEndIntegrationTest`) | Permitió validar en un solo flujo registro, JWT, fincas, cosechas, pedidos, Strategy y Observer, elevando JaCoCo al 81%. |
| Despliegue mediante `Dockerfile` multi-etapa y variables de entorno | Permitió conectar Render con PostgreSQL en Neon sin exponer credenciales en el código fuente. |

## STOP — Lo que no debe repetirse

| Problema / Práctica | Impacto observado |
| :--- | :--- |
| Mantener paquetes duplicados tras refactorizaciones entre integrantes | Generó conflictos de clases duplicadas que tuvieron que depurarse en el commit `8fca598`. |
| Copiar secretos en GitHub Actions con saltos de línea o espacios | Provocó error `curl: (3) URL rejected` en `CD Production` hasta limpiar `DEPLOY_HOOK_URL`. |

## START — Acciones de mejora para el Sprint 4

| Acción de mejora | Responsable | Criterio de verificación |
| :--- | :--- | :--- |
| Completar los 7 diagramas UML en Mermaid.js, ADRs y métricas de flujo | Equipo completo | Documentación verificada en `docs/diseno/` y `docs/metrics/` |
| Refinar la interfaz web `index.html` y ensayar la sustentación técnica de 15 minutos | Jhon Stiven Rivas Angulo | Demo en vivo fluida contra producción |
