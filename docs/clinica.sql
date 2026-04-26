-- SCRIPT DE CREACIÓN DE BASE DE DATOS - CLÍNICA MÉDICA
CREATE DATABASE IF NOT EXISTS clinica_db;
USE clinica_db;

-- Tabla de Usuarios (Seguridad)
CREATE TABLE IF NOT EXISTS usuarios (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL
);

-- Tabla de Pacientes
CREATE TABLE IF NOT EXISTS paciente (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(255) NOT NULL,
    apellidos VARCHAR(255) NOT NULL,
    dni VARCHAR(20) NOT NULL,
    email VARCHAR(255),
    telefono VARCHAR(20),
    notas TEXT,
    foto LONGTEXT,
    username VARCHAR(255) -- Para vinculación con seguridad
);

-- Tabla de Médicos
CREATE TABLE IF NOT EXISTS medico (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(255) NOT NULL,
    apellidos VARCHAR(255) NOT NULL,
    especialidad VARCHAR(255) NOT NULL,
    numero_colegiado VARCHAR(50) NOT NULL,
    foto LONGTEXT,
    username VARCHAR(255) -- Para vinculación con seguridad
);

-- Tabla de Citas
CREATE TABLE IF NOT EXISTS cita (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    fecha_hora DATETIME NOT NULL,
    motivo VARCHAR(500) NOT NULL,
    estado VARCHAR(50) NOT NULL,
    paciente_id BIGINT NOT NULL,
    medico_id BIGINT NOT NULL,
    FOREIGN KEY (paciente_id) REFERENCES paciente(id) ON DELETE CASCADE,
    FOREIGN KEY (medico_id) REFERENCES medico(id) ON DELETE CASCADE
);

-- Tabla de Notificaciones
CREATE TABLE IF NOT EXISTS notificacion (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    mensaje VARCHAR(500) NOT NULL,
    fecha DATETIME NOT NULL,
    leida BOOLEAN DEFAULT FALSE
);

-- Datos iniciales de prueba (Opcional, el sistema los crea vía DataInitializer)
INSERT INTO usuarios (username, password, role) VALUES 
('admin', '$2a$10$8.UnVuG9HHgffUDAlk8qfOuVGkqRzgVymGe07xd00DMxs.7u41W3u', 'ROLE_ADMIN'); -- pass: admin123
