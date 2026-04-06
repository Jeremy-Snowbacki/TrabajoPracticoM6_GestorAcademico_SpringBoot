-- Crear la base de datos
CREATE DATABASE IF NOT EXISTS gestor_academico;
USE gestor_academico;

-- Tabla de Estudiantes
CREATE TABLE IF NOT EXISTS estudiante (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tabla de Cursos
CREATE TABLE IF NOT EXISTS curso (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(150) NOT NULL,
    descripcion TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Crear índices para optimizar búsquedas
CREATE INDEX idx_estudiante_email ON estudiante(email);
CREATE INDEX idx_curso_nombre ON curso(nombre);

-- (Opcional) Datos de prueba
INSERT INTO estudiante (nombre, email) VALUES 
('Juan Pérez', 'juan@example.com'),
('María García', 'maria@example.com'),
('Carlos López', 'carlos@example.com');

INSERT INTO curso (nombre, descripcion) VALUES 
('Programación en Java', 'Curso avanzado de Java con Spring Boot'),
('Bases de Datos', 'Diseño y gestión de bases de datos con MySQL'),
('Desarrollo Web', 'Frontend y Backend con tecnologías modernas');
