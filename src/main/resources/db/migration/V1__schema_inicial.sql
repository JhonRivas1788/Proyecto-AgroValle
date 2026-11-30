-- Esquema Relacional Normalizado en Tercera Forma Normal (3FN)
-- Plataforma AgroValle Connect - Valle del Cauca

CREATE TABLE municipios (
    id SERIAL PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL UNIQUE,
    tarifa_flete NUMERIC(12, 2) NOT NULL CHECK (tarifa_flete >= 0)
);

CREATE TABLE categorias (
    id SERIAL PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE usuarios (
    id BIGSERIAL PRIMARY KEY,
    nombre VARCHAR(120) NOT NULL,
    cedula VARCHAR(15) NOT NULL UNIQUE,
    correo VARCHAR(150) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    rol VARCHAR(20) NOT NULL CHECK (rol IN ('AGRICULTOR', 'COMPRADOR')),
    municipio_id INT NOT NULL REFERENCES municipios(id),
    activo BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE fincas (
    id BIGSERIAL PRIMARY KEY,
    nombre VARCHAR(120) NOT NULL,
    vereda VARCHAR(120) NOT NULL,
    agricultor_id BIGINT NOT NULL REFERENCES usuarios(id),
    municipio_id INT NOT NULL REFERENCES municipios(id)
);

CREATE TABLE productos (
    id BIGSERIAL PRIMARY KEY,
    nombre VARCHAR(120) NOT NULL,
    precio_unitario NUMERIC(12, 2) NOT NULL CHECK (precio_unitario > 0),
    stock_disponible INT NOT NULL CHECK (stock_disponible >= 0),
    unidad_medida VARCHAR(30) NOT NULL,
    finca_id BIGINT NOT NULL REFERENCES fincas(id),
    categoria_id INT NOT NULL REFERENCES categorias(id)
);

CREATE TABLE pedidos (
    id BIGSERIAL PRIMARY KEY,
    comprador_id BIGINT NOT NULL REFERENCES usuarios(id),
    municipio_destino_id INT NOT NULL REFERENCES municipios(id),
    costo_flete NUMERIC(12, 2) NOT NULL,
    total NUMERIC(12, 2) NOT NULL,
    estado VARCHAR(30) NOT NULL DEFAULT 'CREADO',
    fecha_creacion TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE detalle_pedidos (
    pedido_id BIGINT NOT NULL REFERENCES pedidos(id),
    producto_id BIGINT NOT NULL REFERENCES productos(id),
    cantidad INT NOT NULL CHECK (cantidad > 0),
    subtotal NUMERIC(12, 2) NOT NULL,
    PRIMARY KEY (pedido_id, producto_id)
);

CREATE TABLE mensajes_contacto (
    id BIGSERIAL PRIMARY KEY,
    comprador_id BIGINT NOT NULL REFERENCES usuarios(id),
    agricultor_id BIGINT NOT NULL REFERENCES usuarios(id),
    producto_id BIGINT REFERENCES productos(id),
    mensaje VARCHAR(500) NOT NULL,
    fecha_envio TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO municipios (nombre, tarifa_flete) VALUES
('Dagua', 25000.00),
('Palmira', 18000.00),
('Buga', 30000.00),
('Tulua', 38000.00),
('Caicedonia', 45000.00),
('Jamundi', 15000.00),
('Cali', 12000.00);

INSERT INTO categorias (nombre) VALUES
('Frutas'),
('Verduras y Hortalizas'),
('Tuberculos'),
('Granos y Cereales');
