
DROP DATABASE IF EXISTS amasanderia_san_pedro;
CREATE DATABASE amasanderia_san_pedro CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci;
USE `amasanderia_san_pedro`;

DROP TABLE IF EXISTS producto;
DROP TABLE IF EXISTS tipo_producto;


CREATE TABLE tipo_producto (
 id_tipo INT NOT NULL,
 descripcion VARCHAR(30) NOT NULL,
 CONSTRAINT pk_tipo_producto PRIMARY KEY (id_tipo),
 CONSTRAINT un_descripcion UNIQUE (descripcion)
);

CREATE TABLE producto (
 id INT NOT NULL AUTO_INCREMENT,
 id_tipo INT NOT NULL,
 nombre VARCHAR(30) NOT NULL,
 peso DOUBLE NOT NULL,
 precio DOUBLE NOT NULL,
 stock INT(3) NOT NULL,
 celiacos BOOLEAN NOT NULL,
 chicharrones BOOLEAN NULL,
 integral BOOLEAN NULL,
 endulzante VARCHAR(30) NULL,
 ingredientes VARCHAR (100) NULL,
 descripcion VARCHAR (200) NULL,
 preparacion VARCHAR (100) NULL,
 temperatura DOUBLE NULL,
 CONSTRAINT pk_producto PRIMARY KEY (id),
 CONSTRAINT fk_producto_tipo FOREIGN KEY (id_tipo) REFERENCES tipo_producto(id_tipo),
 CONSTRAINT ck_producto_peso CHECK (peso > 0),
 CONSTRAINT ck_producto_precio CHECK (precio > 0)
);



INSERT INTO tipo_producto (id_tipo, descripcion) VALUES (1, 'Panes');
INSERT INTO tipo_producto (id_tipo, descripcion) VALUES (2, 'Reposteria');
INSERT INTO tipo_producto (id_tipo, descripcion) VALUES (3, 'Masa Congelada');


