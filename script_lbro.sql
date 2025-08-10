DROP DATABASE IF EXISTS db_libros;

CREATE DATABASE db_libros;

USE db_libros;

CREATE TABLE libro (
    id_libro BIGINT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(255) NOT NULL,
    autor VARCHAR(255) NOT NULL,
    disponible BOOLEAN DEFAULT TRUE
);

INSERT INTO libro (titulo, autor, disponible) VALUES 
('Cien años de soledad', 'Gabriel García Márquez', TRUE),
('1984', 'George Orwell', TRUE),
('El principito', 'Antoine de Saint-Exupéry', TRUE),
('Don Quijote de la Mancha', 'Miguel de Cervantes', TRUE),
('La sombra del viento', 'Carlos Ruiz Zafón', TRUE),
('Fahrenheit 451', 'Ray Bradbury', TRUE),
('Rayuela', 'Julio Cortázar', TRUE),
('Crónica de una muerte anunciada', 'Gabriel García Márquez', TRUE),
('Orgullo y prejuicio', 'Jane Austen', TRUE),
('El amor en los tiempos del cólera', 'Gabriel García Márquez', TRUE);
