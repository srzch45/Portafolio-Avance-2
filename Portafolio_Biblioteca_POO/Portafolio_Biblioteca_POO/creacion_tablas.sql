-- Creación de la base de datos
CREATE DATABASE bd_biblioteca;

-- Activación de una cierta base de datos
USE bd_biblioteca;

-- Creación de las tablas
CREATE TABLE t_libros(
	id INT PRIMARY KEY AUTO_INCREMENT,
	titulo VARCHAR(150) NOT NULL,
	autor VARCHAR(100) NOT NULL,
	isbn VARCHAR(20) NOT NULL UNIQUE,
	disponible BOOLEAN NOT NULL DEFAULT TRUE
);

-- La dirección es parte del socio (composición), por eso sus datos viven en la misma tabla.
CREATE TABLE t_socios(
	id INT PRIMARY KEY AUTO_INCREMENT,
	nombre VARCHAR(100) NOT NULL,
	cedula VARCHAR(20) NOT NULL UNIQUE,
	correo VARCHAR(100),
	provincia VARCHAR(50),
	canton VARCHAR(50),
	detalle VARCHAR(200)
);

CREATE TABLE t_prestamos(
	id INT PRIMARY KEY AUTO_INCREMENT,
	id_libro INT NOT NULL,
	id_socio INT NOT NULL,
	fecha DATE NOT NULL,
	devuelto BOOLEAN NOT NULL DEFAULT FALSE,
	FOREIGN KEY (id_libro) REFERENCES t_libros(id) ON DELETE CASCADE,
	FOREIGN KEY (id_socio) REFERENCES t_socios(id) ON DELETE CASCADE
);
