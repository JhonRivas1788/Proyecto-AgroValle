# Retrospectiva — Sprint 2 — AgroValle Connect

**Fecha:** 28 de octubre de 2026. **Facilitador:** Jhon Stiven Rivas Angulo (Scrum Master). **Participantes:** Jhon Stiven Rivas Angulo, Reinaldo Daniel Niño Belalcazar, Kevin Andres Rosero Mestizo y Luis Eduardo Vera Orejuela.

## CONTINUE — Lo que funcionó

| Práctica | Por qué funcionó |
| :--- | :--- |
| Inyección por constructor de `List<EstrategiaFlete>` en Spring | Permitió cumplir el Principio Abierto/Cerrado (OCP) sin sentencias `switch` ni `if/else`. |
| Aislamiento de pruebas unitarias de lógica pura (`CalculadoraFleteServiceTest`) | Garantizó ejecuciones rápidas y deterministas en los contenedores de GitHub Actions. |

## STOP — Lo que no debe repetirse

| Problema / Práctica | Impacto observado |
| :--- | :--- |
| Configurar pruebas de contexto dependientes de PostgreSQL local en CI | Falló en GitHub Actions al no existir servidor PostgreSQL externo, obligando a usar H2 en `src/test/resources`. |
| Mantener temporalmente el umbral de JaCoCo en 0.40 (`1340d75`) | Dejó deuda de cobertura de integración que debió elevarse nuevamente a >= 60% en el Sprint 3. |

## START — Acciones de mejora para el Sprint 3

| Acción de mejora | Responsable | Criterio de verificación |
| :--- | :--- | :--- |
| Configurar base de datos en memoria H2 para pruebas End-to-End con `MockMvc` | Kevin Andres Rosero Mestizo | `FlujoEndToEndIntegrationTest` ejecutándose en CI |
| Elevar el umbral obligatorio de JaCoCo en `pom.xml` a `0.60` (60%) | Jhon Stiven Rivas Angulo | `./mvnw clean verify` aprobando >= 60% de cobertura |
