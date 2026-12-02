# Sprint 1 Review — AgroValle Connect (Corte 1)

**Fecha:** 30 de septiembre de 2026. **Participantes:** Jhon Stiven Rivas Angulo (Scrum Master), Reinaldo Daniel Niño Belalcazar (Product Owner), Kevin Andres Rosero Mestizo (Developer) y Luis Eduardo Vera Orejuela (Developer).

## 1. Resultado e Incremento Entregado

Se completaron **15 de 15 Story Points** comprometidos (**100% de cumplimiento**). El sistema permite registrar usuarios validando cédula única (6-10 dígitos) y municipios válidos del Valle del Cauca, autenticar con contraseñas cifradas en **BCrypt** emitiendo tokens **JWT** y registrar fincas protegidas por rol `AGRICULTOR`.

## 2. Tabla de Entregables Verificados

| Entregable / HU | Estado | Evidencia Técnica en el Repositorio |
| :--- | :---: | :--- |
| HU-01: Registro de usuarios con validación Bean Validation y BCrypt | Hecho | `AuthController.java` (`POST /api/v1/auth/registro`), `AutenticacionService.java` |
| HU-02: Seguridad Stateless con Spring Security y JJWT 0.12.5 | Hecho | `SecurityConfig.java`, `JwtUtil.java`, `JwtAuthenticationFilter.java` |
| HU-03 & HU-07: Creación y consulta de fincas por agricultor autenticado | Hecho | `FincaController.java` (`POST` y `GET /api/v1/fincas`), `FincaService.java` |
| Corrección de Checkstyle, pruebas de arranque y bitácoras Daily Scrum | Hecho | Commits `cbd74c8`, `7aa32a8`, `a3fd5f8` (`bitacora-daily-scrum.md`) |

## 3. Verificación de Definition of Done (DoD)

- [x] Validación de reglas de estilo con `./mvnw checkstyle:check` aprobada con 0 errores.
- [x] Pruebas de arranque de contexto y escenarios BDD verificados.
- [x] Aceptación funcional por parte del Product Owner.
