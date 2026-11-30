# Definition of Done (DoD) — AgroValle Connect (ISO/IEC 25010)

1. **Funcionalidad y Criterios BDD:** Todos los escenarios Given-When-Then de la Historia de Usuario implementados y verificados.
2. **Arquitectura Limpia:** Separacion estricta MVC en 4 capas (`controller` con DTOs, `service` con `@Transactional`, `repository`, `model` 3FN) y aplicacion de patrones GoF (`Strategy`, `Observer`, `Repository`, `DTO`).
3. **Estandar de Codigo:** Ejecucion de `./mvnw checkstyle:check` con **0 errores** y **0 advertencias**.
4. **Cobertura de Pruebas (TDD):** Suite automatizada JUnit 5 + MockMvc con cobertura de lineas **>= 60%** verificada por JaCoCo (`./mvnw clean verify`).
5. **Integracion y Despliegue Continuo:** Workflows `.github/workflows/ci.yml` y `.github/workflows/cd.yml` ejecutados en verde en `main`, con endpoint `/api/v1/estado` respondiendo `HTTP 200 OK`.

**Firmado por Celula Scrum:**
- Jhon Stiven Rivas Angulo (Scrum Master)
- Reinaldo Daniel Nino Belalcazar (Product Owner)
- Kevin Andres Rosero Mestizo (Developer)
- Luis Eduardo Vera Orejuela (Developer)
