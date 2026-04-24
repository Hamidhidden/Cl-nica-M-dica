CREATE DATABASE IF NOT EXISTS clinica_db;
USE clinica_db;

CREATE TABLE IF NOT EXISTS paciente (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(255) NOT NULL,
    apellidos VARCHAR(255) NOT NULL,
    dni VARCHAR(20) NOT NULL,
    email VARCHAR(255),
    telefono VARCHAR(20),
    notas TEXT,
    foto LONGTEXT
);

CREATE TABLE IF NOT EXISTS medico (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(255) NOT NULL,
    apellidos VARCHAR(255) NOT NULL,
    especialidad VARCHAR(255) NOT NULL,
    numero_colegiado VARCHAR(50) NOT NULL,
    foto LONGTEXT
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

CREATE TABLE IF NOT EXISTS notificacion (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    mensaje VARCHAR(500) NOT NULL,
    fecha DATETIME NOT NULL,
    leida BOOLEAN DEFAULT FALSE
);

-- Datos iniciales de prueba
INSERT INTO paciente (nombre, apellidos, dni, email, telefono, notas) VALUES 
('Hamidreza', 'Kamalvand', 'Z1616839J', 'hamid@example.com', '600123456', 'Paciente con alergia al polen.'),
('Juana', 'De Dios', 'Z3495317N', 'juana@example.com', '600987654', 'Revision anual pendiente.');

INSERT INTO medico (nombre, apellidos, especialidad, numero_colegiado) VALUES 
('Doctor', 'Alfa', 'General', 'DOC-001'),
('Doctor', 'Beta', 'Cardiología', 'DOC-002');

INSERT INTO cita (fecha_hora, motivo, estado, paciente_id, medico_id) VALUES 
(NOW(), 'Consulta General', 'PENDIENTE', 1, 1),
(DATE_ADD(NOW(), INTERVAL 1 DAY), 'Revision Cardiaca', 'CONFIRMADA', 2, 2);
