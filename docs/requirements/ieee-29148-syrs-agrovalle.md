# Especificacion de Requisitos de Software (SyRS — IEEE 29148)
## Plataforma Web Agricola AgroValle Connect

### 1. Proposito y Alcance
Conectar directamente a productores agricolas de Dagua, Palmira, Buga, Tulua, Caicedonia y Jamundi con compradores comerciales de Cali y el Valle del Cauca, eliminando intermediarios y garantizando trazabilidad de precios, inventarios y fletes.

### 2. Requisitos Funcionales Principales
- **RF-01 (Registro de Usuarios):** Validar nombre, cedula numerica unica (6-10 digitos), correo unico, contrasena (>= 8 caracteres), rol (`AGRICULTOR` o `COMPRADOR`) y municipio valido del Valle del Cauca.
- **RF-02 (Autenticacion JWT):** Emitir token Bearer JWT tras validar credenciales cifradas con BCrypt.
- **RF-03 (Gestion de Fincas):** Permitir a usuarios `AGRICULTOR` registrar fincas asociadas a su cuenta y municipio.
- **RF-04 (Publicacion de Cosechas):** Permitir publicar productos con precio unitario, stock y categoria, disparando `CosechaPublicadaEvent`.
- **RF-05 (Catalogo y Promedio de Precios):** Consultar ofertas activas filtradas por municipio o categoria y calcular el promedio regional de precios.
- **RF-06 (Ordenes de Compra, Strategy y Observer):** Crear pedidos descontando stock transaccionalmente, calculando flete por municipio mediante `EstrategiaFlete` y notificando mediante `PedidoCreadoEvent`.
- **RF-07 (Contacto Directo):** Permitir a compradores enviar mensajes directos a agricultores.

### 3. Requisitos No Funcionales (ISO/IEC 25010)
- **Seguridad:** Rutas protegidas con JWT y respuestas de error controladas mediante `@RestControllerAdvice` sin exposicion de stacktraces.
- **Mantenibilidad y Calidad:** Cobertura JaCoCo >= 60%, Checkstyle con 0 errores y arquitectura MVC en 4 capas.
