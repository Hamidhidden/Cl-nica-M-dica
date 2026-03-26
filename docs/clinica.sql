CREATE DATABASE IF NOT EXISTS clinica_db;
USE clinica_db;

CREATE TABLE IF NOT EXISTS paciente (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(255) NOT NULL,
    apellidos VARCHAR(255) NOT NULL,
    dni VARCHAR(20) NOT NULL,
    email VARCHAR(255),
    telefono VARCHAR(20)
);

CREATE TABLE IF NOT EXISTS medico (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(255) NOT NULL,
    apellidos VARCHAR(255) NOT NULL,
    especialidad VARCHAR(255) NOT NULL,
    numero_colegiado VARCHAR(50) NOT NULL
);

CREATE TABLE IF NOT EXISTS cita (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    fecha_hora DATETIME NOT NULL,
    motivo VARCHAR(500) NOT NULL,
    estado VARCHAR(50) NOT NULL,
    paciente_id BIGINT NOT NULL,
    medico_id BIGINT NOT NULL,
    FOREIGN KEY (paciente_id) REFERENCES paciente(id),
    FOREIGN KEY (medico_id) REFERENCES medico(id)
);

-- Datos iniciales de prueba
INSERT INTO paciente (nombre, apellidos, dni, email, telefono) VALUES 
('Juan', 'Pérez', '12345678A', 'juan@email.com', '600123456'),
('María', 'Gómez', '87654321B', 'maria@email.com', '600654321');

INSERT INTO medico (nombre, apellidos, especialidad, numero_colegiado) VALUES 
('Ana', 'López', 'Medicina General', 'MAD-12345'),
('Carlos', 'Ruiz', 'Pediatría', 'MAD-54321');

INSERT INTO cita (fecha_hora, motivo, estado, paciente_id, medico_id) VALUES 
('2024-12-01 10:00:00', 'Revisión anual', 'PENDIENTE', 1, 1),
('2024-12-02 11:30:00', 'Vacunación', 'COMPLETADA', 2, 2);
