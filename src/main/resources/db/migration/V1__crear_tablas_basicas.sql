CREATE TABLE IF NOT EXISTS usuarios (
  id       BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  email    VARCHAR(255) NOT NULL UNIQUE,
  password VARCHAR(255) NOT NULL,
  nombre   VARCHAR(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE IF NOT EXISTS topicos (
  id              BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  titulo          VARCHAR(255) NOT NULL,
  mensaje         VARCHAR(512) NOT NULL,
  autor           VARCHAR(255) NOT NULL,
  curso           VARCHAR(255) NOT NULL,
  fecha_creacion  TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  estado          VARCHAR(20)  NOT NULL DEFAULT 'ABIERTO',
  CONSTRAINT uk_topico_titulo_mensaje UNIQUE (titulo, mensaje),
  INDEX idx_topicos_fecha (fecha_creacion),
  INDEX idx_topicos_curso (curso)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
