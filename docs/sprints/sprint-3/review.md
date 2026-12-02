# Sprint 3 Review — AgroValle Connect (Despliegue Producción)

**Fecha:** 01 de diciembre de 2026. **Participantes:** Jhon Stiven Rivas Angulo (Scrum Master), Reinaldo Daniel Niño Belalcazar (Product Owner), Kevin Andres Rosero Mestizo (Developer) y Luis Eduardo Vera Orejuela (Developer).

## 1. Resultado e Incremento Entregado

Se completaron **18 de 18 Story Points** comprometidos (**100% de cumplimiento**). El backend empresarial quedó desplegado en la nube (**Render + PostgreSQL en Neon**), superando el **81% de cobertura global en JaCoCo** (muy por encima del 60% exigido), **0 violaciones en Checkstyle** y pipelines **CI/CD** aprobados en verde.

## 2. Tabla de Entregables Verificados

| Entregable / HU | Estado | Evidencia Técnica en el Repositorio |
| :--- | :---: | :--- |
| HU-08 & HU-10: Órdenes de compra transaccionales con Strategy y Observer | Hecho | `PedidoController.java` (`POST /api/v1/pedidos`), `PedidoService.java`, `PedidoCreadoListener.java` |
| HU-14: Suite End-to-End MockMvc con cobertura JaCoCo del 81% | Hecho | Commit `8fca598` (`FlujoEndToEndIntegrationTest.java`, `pom.xml` con `minimum 0.60`) |
| Contenedorización Docker y Despliegue Continuo en PaaS (Render + Neon) | Hecho | Commits `58478fe` y `6c38665` (`Dockerfile`, `.github/workflows/cd.yml`, `application-prod.yml`) |
| Endpoint de salud activo en producción (`HTTP 200 OK`) | Hecho | `https://proyecto-agrovalle.onrender.com/api/v1/estado` (`"estado": "UP"`) |

## 3. Verificación de Definition of Done (DoD)

- [x] `./mvnw clean verify` ejecutado con **81% de cobertura de instrucciones** y **0 errores de Checkstyle**.
- [x] Workflows `CI Pipeline` y `CD Production` aprobados en verde sobre la rama `main`.
- [x] Verificación funcional en producción aprobada por el Product Owner.
