# AgroValle Connect (`v3.0.0-final`)

Plataforma Web Empresarial Agricola desarrollada en **Java 17 LTS**, **Spring Boot 3.2**, **Spring Security JWT**, **PostgreSQL (3FN)** con migraciones **Flyway**, patrones GoF (**Strategy**, **Observer**, **Repository**, **DTO**) y despliegue continuo en la nube.

## Equipo Scrum (UNIAJC — Ingenieria de Software II)
- **Scrum Master:** Jhon Stiven Rivas Angulo (`@JhonRivas1788`)
- **Product Owner:** Reinaldo Daniel Nino Belalcazar
- **Developers:** Kevin Andres Rosero Mestizo, Luis Eduardo Vera Orejuela

## Ejecucion Local y Verificacion de Calidad
```bash
# Validar Checkstyle (0 errores), ejecutar pruebas JUnit 5 + MockMvc y verificar JaCoCo (>= 60%)
./mvnw clean verify

# Levantar aplicacion en modo local
./mvnw spring-boot:run
```

## Endpoints Principales (`/api/v1`)
- `GET /api/v1/estado` -> Verificacion de salud en produccion (`HTTP 200 OK`)
- `POST /api/v1/auth/registro` -> Registro de Agricultores y Compradores del Valle del Cauca
- `POST /api/v1/auth/login` -> Autenticacion y emision de Token JWT
- `POST /api/v1/fincas` -> Registro de fincas (JWT `AGRICULTOR`)
- `POST /api/v1/productos` -> Publicacion de cosechas con Patron Observer
- `GET /api/v1/productos?municipio=Dagua` -> Catalogo regional filtrado
- `GET /api/v1/productos/promedio-precios` -> Promedio de precios por producto
- `POST /api/v1/pedidos` -> Orden de compra con Patron Strategy (fletes) y Observer (despacho)
- `POST /api/v1/contactos` -> Mensajeria directa comprador-agricultor
