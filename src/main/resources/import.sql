CREATE DATABASE backend;

-- USE backend;

-- CREATE TABLE docente (
--     id BIGINT AUTO_INCREMENT PRIMARY KEY,
--     nombre VARCHAR(100) NOT NULL,
--     paterno VARCHAR(100) NOT NULL,
--     materno VARCHAR(100),
--     salario DECIMAL(10, 2) NOT NULL
-- );

INSERT INTO docente (nombre, paterno, materno, salario) VALUES
('Juan', 'Pérez', 'Gómez', 4500.00),
('María', 'López', 'Hernández', 5200.50),
('Carlos', 'García', 'Martínez', 3800.75),
('Ana', 'Martínez', 'Sánchez', 6100.00),
('Luis', 'Rodríguez', NULL, 4950.25),
('Sofía', 'Hernández', 'Díaz', 5500.00),
('Pedro', 'Díaz', 'Flores', 4200.00),
('Laura', 'Sánchez', 'Vargas', 5800.50),
('Jorge', 'Ramírez', 'Jiménez', 5300.75),
('Elena', 'Flores', 'Ortega', 4900.00);
