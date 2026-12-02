# Sprint 2 Review — AgroValle Connect (Corte 2)

**Fecha:** 28 de octubre de 2026. **Participantes:** Jhon Stiven Rivas Angulo (Scrum Master), Reinaldo Daniel Niño Belalcazar (Product Owner), Kevin Andres Rosero Mestizo (Developer) y Luis Eduardo Vera Orejuela (Developer).

## 1. Resultado e Incremento Entregado

Se completaron **18 de 18 Story Points** comprometidos (**100% de cumplimiento**). El sistema quedó operando con catálogo regional filtrable, cálculo de promedios de mercado en COP, patrón **Strategy** con 7 estrategias municipales del Valle del Cauca (`Cali`, `Jamundi`, `Palmira`, `Dagua`, `Buga`, `Tulua`, `Caicedonia`) y pipeline de Integración Continua (`ci.yml`) activo en GitHub Actions.

## 2. Tabla de Entregables Verificados

| Entregable / HU | Estado | Evidencia Técnica en el Repositorio |
| :--- | :---: | :--- |
| HU-04: Publicación de cosechas asociada a finca del agricultor | Hecho | `ProductoController.java` (`POST /api/v1/productos`), `PublicarCosechaRequest.java` |
| HU-05 & HU-06: Catálogo filtrado por municipio y promedios JPQL | Hecho | `ProductoRepository.java` (`calcularPromedioPreciosPorProducto`), `OfertaCatalogoResponse.java` |
| HU-09: Patrón GoF Strategy y pruebas unitarias | Hecho | Commit `60a35c4` (`CalculadoraFleteService.java`, `CalculadoraFleteServiceTest.java`) |
| Pipeline CI automatizado con Maven, Checkstyle y JaCoCo | Hecho | Commits `742b09b`, `1340d75` (`.github/workflows/ci.yml`) |

## 3. Verificación de Definition of Done (DoD)

- [x] Cobertura del 100% en el paquete `com.agrovalle.connect.service.flete` verificada por JaCoCo.
- [x] Pipeline `CI Pipeline` ejecutado en verde en GitHub Actions.
- [x] Criterios BDD de cálculo de tarifas y filtrado de ofertas aprobados por el Product Owner.
