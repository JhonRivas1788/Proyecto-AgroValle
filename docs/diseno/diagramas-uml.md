# Diagramas UML Avanzados — AgroValle Connect (Mermaid.js)

## 1. Diagrama de Secuencia — Flujo de Orden de Compra con Strategy y Observer
```mermaid
sequenceDiagram
    autonumber
    actor Comprador
    participant JwtFilter as JwtAuthenticationFilter
    participant Ctrl as PedidoController
    participant Svc as PedidoService
    participant Strat as CalculadoraFleteService
    participant Repo as Producto/PedidoRepository
    participant Pub as ApplicationEventPublisher
    participant Obs as PedidoCreadoListener

    Comprador->>JwtFilter: POST /api/v1/pedidos (Bearer JWT)
    JwtFilter->>Ctrl: Autenticacion validada (ROLE_COMPRADOR)
    Ctrl->>Svc: crearPedido(correo, CrearPedidoRequest)
    Svc->>Repo: findById(productoId) & validar stock
    Svc->>Strat: calcular(municipioDestino, totalUnidades)
    Strat-->>Svc: costoFlete (EstrategiaFlete)
    Svc->>Repo: save(pedido) & actualizar stock
    Svc->>Pub: publishEvent(PedidoCreadoEvent)
    Pub-->>Obs: onPedidoCreado(event)
    Svc-->>Ctrl: PedidoResponse
    Ctrl-->>Comprador: HTTP 201 Created (JSON)
```

## 2. Diagrama de Secuencia — Registro y Autenticacion JWT
```mermaid
sequenceDiagram
    autonumber
    actor Agricultor
    participant AuthCtrl as AuthController
    participant AuthSvc as AutenticacionService
    participant Repo as Usuario/MunicipioRepo
    participant Jwt as JwtUtil

    Agricultor->>AuthCtrl: POST /api/v1/auth/registro (RegistroRequest)
    AuthCtrl->>AuthSvc: registrar(request)
    AuthSvc->>Repo: existsByCedula / existsByCorreo
    AuthSvc->>Repo: findByNombreIgnoreCase(municipio)
    AuthSvc->>Repo: save(Usuario con BCrypt)
    AuthSvc-->>AuthCtrl: RegistroResponse
    AuthCtrl-->>Agricultor: HTTP 201 Created

    Agricultor->>AuthCtrl: POST /api/v1/auth/login (LoginRequest)
    AuthCtrl->>AuthSvc: login(request)
    AuthSvc->>Jwt: generarToken(correo, rol)
    Jwt-->>AuthSvc: JWT firmado HMAC-SHA
    AuthSvc-->>AuthCtrl: LoginResponse
    AuthCtrl-->>Agricultor: HTTP 200 OK (token)
```

## 3. Diagrama de Secuencia — Publicacion de Cosecha con Observer
```mermaid
sequenceDiagram
    autonumber
    actor Agricultor
    participant ProdCtrl as ProductoController
    participant ProdSvc as ProductoService
    participant FincaRepo as FincaRepository
    participant ProdRepo as ProductoRepository
    participant Pub as ApplicationEventPublisher
    participant Obs as CosechaPublicadaListener

    Agricultor->>ProdCtrl: POST /api/v1/productos (PublicarCosechaRequest)
    ProdCtrl->>ProdSvc: publicarCosecha(correo, request)
    ProdSvc->>FincaRepo: findById(fincaId) & verificar dueno
    ProdSvc->>ProdRepo: save(Producto)
    ProdSvc->>Pub: publishEvent(CosechaPublicadaEvent)
    Pub-->>Obs: onCosechaPublicada(event)
    ProdSvc-->>ProdCtrl: OfertaCatalogoResponse
    ProdCtrl-->>Agricultor: HTTP 201 Created
```

## 4. Diagrama de Colaboracion 1 — Calculo Dinamico de Flete (Patron Strategy)
```mermaid
flowchart LR
    A[1: PedidoService] -->|1.1 calcular municipio, unidades| B[2: CalculadoraFleteService]
    B -->|1.2 buscar estrategia en Map| C[3: EstrategiaFlete Interface]
    C -->|1.3 calcularTarifa| D[4: FleteDagua / Palmira / Buga / Cali]
    D -->|1.4 BigDecimal tarifa| B
    B -->|1.5 costoFlete| A
```

## 5. Diagrama de Colaboracion 2 — Manejo Global de Excepciones REST
```mermaid
flowchart LR
    C[1: Cliente HTTP] -->|1.1 Request invalido| CTRL[2: RestController]
    CTRL -->|1.2 Invoca caso de uso| SVC[3: Service Layer]
    SVC -->|1.3 Lanza StockInsuficienteException| ADV[4: ManejadorErrores RestControllerAdvice]
    ADV -->|1.4 HTTP 400 JSON controlado sin stacktrace| C
```

## 6. Diagrama de Componentes
```mermaid
graph TD
    subgraph Frontend [Cliente Web HTML5/JS & Postman]
        UI[index.html / REST Client]
    end
    subgraph Backend [Spring Boot 3.2 - Java 17]
        SEC[Security & JWT Filter]
        API[REST Controllers + DTOs]
        BIZ[Business Services + Strategy + Observer]
        DAL[Spring Data JPA Repositories]
        FLY[Flyway Migrations]
    end
    subgraph DB [Persistencia Cloud]
        PG[(PostgreSQL 3FN)]
    end

    UI -->|HTTPS JSON| SEC
    SEC --> API
    API --> BIZ
    BIZ --> DAL
    DAL --> PG
    FLY -->|V1__schema_inicial.sql| PG
```

## 7. Diagrama de Despliegue Fisico
```mermaid
graph LR
    DEV[Desarrollador GitHub] -->|git push main| GHA[GitHub Actions CI/CD]
    GHA -->|./mvnw clean verify| CHECK[Checkstyle + JUnit 5 + JaCoCo >= 60%]
    GHA -->|Webhook Deploy| PAAS[Contenedor PaaS Render/Railway Java 17]
    PAAS -->|JDBC SSL| NEON[(PostgreSQL Cloud 3FN)]
    USER[Agricultor / Comprador] -->|HTTPS /api/v1/*| PAAS
```
