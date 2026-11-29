DROP DATABASE IF EXISTS tiendadigital;
CREATE DATABASE tiendadigital CHARACTER SET utf8mb4;
USE tiendadigital;

CREATE TABLE categoria (
  idCategoria INT NOT NULL AUTO_INCREMENT,
  nombre      VARCHAR(100) NOT NULL,
  descripcion VARCHAR(255),
  PRIMARY KEY (idCategoria)
);

CREATE TABLE producto (
  id          INT NOT NULL AUTO_INCREMENT,
  nombre      VARCHAR(150) NOT NULL,
  descripcion VARCHAR(500),
  idcategoria INT NOT NULL,
  stock       INT NOT NULL DEFAULT 0,
  precio      DOUBLE NOT NULL,
  PRIMARY KEY (id),
  FOREIGN KEY (idcategoria) REFERENCES categoria (idCategoria)
);

CREATE TABLE usuario (
  id         INT NOT NULL AUTO_INCREMENT,
  usuario    VARCHAR(45) NOT NULL UNIQUE,
  contrasena VARCHAR(128) NOT NULL,
  rol        VARCHAR(24) NOT NULL,
  PRIMARY KEY (id)
);

CREATE TABLE pedido (
  id        INT NOT NULL AUTO_INCREMENT,
  idUsuario INT NOT NULL,
  fecha     DATETIME NOT NULL,
  estado    VARCHAR(20) NOT NULL,
  total     DOUBLE NOT NULL,
  PRIMARY KEY (id),
  FOREIGN KEY (idUsuario) REFERENCES usuario (id)
);

CREATE TABLE detalle_pedido (
  id             INT NOT NULL AUTO_INCREMENT,
  idPedido       INT NOT NULL,
  idProducto     INT NOT NULL,
  cantidad       INT NOT NULL,
  precioUnitario DOUBLE NOT NULL,
  PRIMARY KEY (id),
  FOREIGN KEY (idPedido)   REFERENCES pedido (id) ON DELETE CASCADE,
  FOREIGN KEY (idProducto) REFERENCES producto (id)
);

INSERT INTO categoria (nombre, descripcion) VALUES
  ('Informática', 'Ordenadores y componentes'),
  ('Móviles', 'Smartphones y accesorios'),
  ('Audio', 'Auriculares y altavoces');

INSERT INTO producto (nombre, descripcion, idcategoria, stock, precio) VALUES
  ('Portátil Lenovo IdeaPad', 'Portátil 15 pulgadas 16GB RAM', 1, 10, 649.99),
  ('Ratón Logitech', 'Ratón inalámbrico', 1, 50, 24.99),
  ('Samsung Galaxy S24', 'Smartphone 256GB', 2, 15, 899.00),
  ('Funda iPhone 15', 'Funda de silicona', 2, 40, 19.99),
  ('Auriculares Sony WH-1000XM5', 'Auriculares con cancelación de ruido', 3, 8, 349.00);

INSERT INTO usuario (usuario, contrasena, rol) VALUES
  ('admin', '12345678', 'administrador'),
  ('usuario', 'usuario', 'cliente');

INSERT INTO pedido (idUsuario, fecha, estado, total) VALUES
  (2, NOW(), 'pendiente', 674.98);

INSERT INTO detalle_pedido (idPedido, idProducto, cantidad, precioUnitario) VALUES
  (1, 1, 1, 649.99),
  (1, 2, 1, 24.99);
