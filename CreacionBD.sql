CREATE DATABASE IF NOT EXISTS laboratorio_analogico;
USE laboratorio_analogico;

-- 1. Tabla CLIENTE
CREATE TABLE cliente (
    id_cliente INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    telefono VARCHAR(20),
    correo VARCHAR(120)
);

-- 2. Tabla PEDIDO
CREATE TABLE pedido (
    id_pedido INT AUTO_INCREMENT PRIMARY KEY,
    id_cliente INT NOT NULL,
    fecha_recepcion DATE NOT NULL,
    fecha_entrega DATE,
    estado VARCHAR(20),
    observaciones VARCHAR(255),
    FOREIGN KEY (id_cliente) REFERENCES cliente(id_cliente)
);

-- 3. Tabla MATERIAL_FOTOGRAFICO
CREATE TABLE material_fotografico (
    id_material INT AUTO_INCREMENT PRIMARY KEY,
    id_pedido INT NOT NULL,
    marca VARCHAR(80) NOT NULL,
    formato VARCHAR(10) NOT NULL,
    sensibilidad_iso INT NOT NULL,
    numero_exposiciones INT,
    estado VARCHAR(20),
    tipo_material VARCHAR(20) NOT NULL,
    FOREIGN KEY (id_pedido) REFERENCES pedido(id_pedido)
);

-- 4. Tabla PELICULA_COLOR
CREATE TABLE pelicula_color (
    id_material INT PRIMARY KEY,
    proceso_color VARCHAR(45) NOT NULL,
    perfil_color VARCHAR(45),
    FOREIGN KEY (id_material) REFERENCES material_fotografico(id_material)
);

-- 5. Tabla PELICULA_BLANCO_NEGRO
CREATE TABLE pelicula_blanco_negro (
    id_material INT PRIMARY KEY,
    tipo_emulsion VARCHAR(45) NOT NULL,
    revelador_recomendado VARCHAR(80),
    FOREIGN KEY (id_material) REFERENCES material_fotografico(id_material)
);

-- 6. Tabla SERVICIO_FOTOGRAFICO
CREATE TABLE servicio_fotografico (
    id_servicio INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    descripcion VARCHAR(255),
    precio DECIMAL(10, 2) NOT NULL
);

-- 7. Tabla DETALLE_PEDIDO
CREATE TABLE detalle_pedido (
    id_detalle INT AUTO_INCREMENT PRIMARY KEY,
    id_pedido INT NOT NULL,
    id_servicio INT NOT NULL,
    cantidad INT NOT NULL,
    subtotal DECIMAL(10, 2) NOT NULL,
    FOREIGN KEY (id_pedido) REFERENCES pedido(id_pedido),
    FOREIGN KEY (id_servicio) REFERENCES servicio_fotografico(id_servicio)
);

-- 8. Tabla RESULTADO
CREATE TABLE resultado (
    id_resultado INT AUTO_INCREMENT PRIMARY KEY,
    id_pedido INT NOT NULL,
    tipo_entrega VARCHAR(50) NOT NULL,
    url_descarga VARCHAR(255),
    resolucion VARCHAR(50),
    fecha_generacion DATE,
    FOREIGN KEY (id_pedido) REFERENCES pedido(id_pedido)
);