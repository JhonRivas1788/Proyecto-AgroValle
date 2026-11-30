# Arquitectura Empresarial MVC en 4 Capas y Patrones GoF

## 1. Arquitectura MVC Estricta en 4 Capas
1. **Capa de Presentacion (`controller` + `dto` + `exception`):** Controladores RESTful (`/api/v1/*`) desacoplados de las entidades JPA mediante Java Records DTO (`RegistroRequest`, `PublicarCosechaRequest`, `CrearPedidoRequest`, etc.) y manejo centralizado de errores con `@RestControllerAdvice` (`ManejadorErrores`) para ocultar trazas internas del servidor.
2. **Capa de Logica de Negocio (`service` + `service.flete` + `event` + `listener`):** Orquestacion transaccional (`@Transactional`), reglas de dominio del Valle del Cauca, calculo dinamico de tarifas y publicacion de eventos de dominio.
3. **Capa de Acceso a Datos (`repository`):** Interfaces Spring Data JPA (`JpaRepository`) con consultas derivadas y JPQL (`calcularPromedioPreciosPorProducto`).
4. **Capa de Persistencia Relacional (`model` + PostgreSQL 3FN + Flyway):** Esquema normalizado en Tercera Forma Normal gestionado con migraciones versionadas en `V1__schema_inicial.sql`.

## 2. Patrones de Diseno GoF y Enterprise Implementados
- **Strategy (`EstrategiaFlete`):** Encapsula las tarifas logisticas por municipio del Valle del Cauca (`FleteDaguaStrategy`, `FletePalmiraStrategy`, `FleteBugaStrategy`, `FleteTuluaStrategy`, `FleteCaicedoniaStrategy`, `FleteJamundiStrategy`, `FleteCaliStrategy`) inyectadas por constructor en `CalculadoraFleteService` (cumpliendo Principio Abierto/Cerrado OCP).
- **Observer (`ApplicationEventPublisher` + `@EventListener`):** Desacopla las notificaciones de negocio tras publicar una cosecha (`CosechaPublicadaEvent` -> `CosechaPublicadaListener`) y emitir una orden de compra (`PedidoCreadoEvent` -> `PedidoCreadoListener`).
- **Repository & DTO:** Aislamiento del modelo relacional frente a los contratos JSON externos.
- **IoC / Dependency Injection:** Inyeccion por constructor en todos los servicios, filtros de seguridad y controladores.
