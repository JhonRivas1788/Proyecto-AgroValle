# Product Backlog Priorizado (MoSCoW) y Criterios BDD (Given-When-Then)

| ID | Historia de Usuario | Prioridad | Story Points | Estado |
| :--- | :--- | :---: | :---: | :---: |
| HU-01 | Registro de Agricultores y Compradores | Must | 5 | Done |
| HU-02 | Autenticacion Segura con JWT | Must | 5 | Done |
| HU-03 | Registro de Fincas Productoras | Must | 3 | Done |
| HU-04 | Publicacion de Cosechas (Observer) | Must | 5 | Done |
| HU-05 | Catalogo Regional con Filtro por Municipio | Must | 5 | Done |
| HU-06 | Calculo de Promedio de Precios Regionales | Must | 3 | Done |
| HU-07 | Consulta de Perfil y Fincas del Agricultor | Should | 2 | Done |
| HU-08 | Validacion Transaccional de Stock | Must | 5 | Done |
| HU-09 | Calculo Dinamico de Fletes por Municipio (Strategy) | Must | 5 | Done |
| HU-10 | Emision de Orden de Compra y Notificacion (Observer) | Must | 8 | Done |
| HU-11 | Contacto Directo Comprador-Agricultor | Should | 3 | Done |
| HU-12 | Manejador Global de Excepciones REST | Must | 3 | Done |
| HU-13 | Migracion Relacional 3FN con Flyway | Must | 3 | Done |
| HU-14 | Pipeline CI/CD y Cobertura JaCoCo >= 60% | Must | 5 | Done |
| HU-15 | Endpoint de Salud /api/v1/estado y Despliegue Cloud | Must | 3 | Done |

## Escenarios BDD Destacados (Given-When-Then)

### HU-01: Registro de Agricultores
- **Escenario Exitoso:**
  - **Given** un agricultor sin cuenta en la plataforma
  - **When** envia nombre, cedula numerica de 6-10 digitos, correo unico, password y municipio del Valle del Cauca (ej. Dagua)
  - **Then** el sistema crea la cuenta en estado "Activo" y responde `HTTP 201 Created`.
- **Escenario Fallido (Municipio fuera del Valle):**
  - **Given** un usuario intenta registrarse indicando municipio "Bogota"
  - **When** envia el formulario de registro
  - **Then** el sistema rechaza la solicitud con `HTTP 400 Bad Request` indicando que el municipio no pertenece al Valle del Cauca.

### HU-10: Emision de Orden de Compra con Strategy y Observer
- **Escenario Exitoso:**
  - **Given** un comprador autenticado con JWT y un producto con stock suficiente
  - **When** crea un pedido hacia "Cali" por 4 unidades
  - **Then** el sistema descuenta el stock, calcula el flete con `FleteCaliStrategy` ($12,000), dispara `PedidoCreadoEvent` y retorna `HTTP 201 Created`.
