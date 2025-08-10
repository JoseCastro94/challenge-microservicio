DROP DATABASE IF EXISTS db_prestamos;

CREATE DATABASE db_prestamos;

USE db_prestamos;

CREATE TABLE prestamo (
    id_prestamo INT AUTO_INCREMENT PRIMARY KEY,
    id_libro INT NOT NULL,
    lector VARCHAR(100) NOT NULL,
    fecha_prestamo TIMESTAMP NOT NULL,
    fecha_devolucion TIMESTAMP NULL
);
