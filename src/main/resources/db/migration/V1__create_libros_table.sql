-- Flyway migration V1: create libros table (MySQL compatible)
-- If you use H2 for development the DDL is also compatible in most cases.
CREATE TABLE IF NOT EXISTS libros (
  id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  titulo VARCHAR(200) NOT NULL,
  autor VARCHAR(120) NOT NULL,
  isbn VARCHAR(40),
  disponible TINYINT(1) NOT NULL DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
