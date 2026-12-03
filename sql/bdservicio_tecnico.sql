-- =====================================================================
-- Práctica integradora: Gestión de órdenes de servicio técnico
-- Base de datos: bdservicio_tecnico  |  Schema: servicios  |  PostgreSQL
-- =====================================================================
--
-- CÓMO EJECUTARLO (pgAdmin)
--   Bloque 1: conectado a la base "postgres", ejecutar SOLO la línea
--             CREATE DATABASE (quitarle el comentario).
--   Bloque 2: abrir un Query Tool sobre "bdservicio_tecnico" y ejecutar
--             de una vez desde "BLOQUE 2" hasta la consulta de resumen.
--   Bloque 3: pruebas de restricciones. Quitar el comentario y ejecutar
--             UNA POR UNA (seleccionar la sentencia y F5). Todas deben
--             dar error: eso demuestra que las restricciones funcionan.
-- =====================================================================


-- =====================================================================
-- BLOQUE 1: crear la base de datos (ejecutar sola, conectado a "postgres")
-- =====================================================================
-- CREATE DATABASE bdservicio_tecnico;


-- =====================================================================
-- BLOQUE 2: schema, tablas, restricciones y datos de prueba
-- =====================================================================

-- Reinicia todo si se vuelve a ejecutar (los IDs vuelven a empezar en 1)
DROP SCHEMA IF EXISTS servicios CASCADE;
CREATE SCHEMA servicios;

CREATE TABLE servicios.clientes (
    id_cliente  INTEGER GENERATED ALWAYS AS IDENTITY,
    nombre      VARCHAR(100) NOT NULL,
    telefono    VARCHAR(20)  NOT NULL,
    correo      VARCHAR(120) NOT NULL,
    CONSTRAINT pk_clientes PRIMARY KEY (id_cliente),
    CONSTRAINT uq_clientes_correo UNIQUE (correo)
);

CREATE TABLE servicios.ordenes_servicio (
    id_orden       INTEGER GENERATED ALWAYS AS IDENTITY,
    id_cliente     INTEGER       NOT NULL,
    fecha_orden    DATE          NOT NULL DEFAULT CURRENT_DATE,
    tipo_servicio  VARCHAR(100)  NOT NULL,
    costo          NUMERIC(10,2) NOT NULL,
    estado         VARCHAR(20)   NOT NULL,
    CONSTRAINT pk_ordenes_servicio PRIMARY KEY (id_orden),
    CONSTRAINT fk_ordenes_cliente FOREIGN KEY (id_cliente)
        REFERENCES servicios.clientes (id_cliente)
        ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT ck_ordenes_costo  CHECK (costo >= 0),
    CONSTRAINT ck_ordenes_estado CHECK (estado IN ('Pendiente', 'En proceso', 'Finalizada'))
);

-- Índice sobre la FK: acelera el filtro del reporte por cliente
CREATE INDEX idx_ordenes_id_cliente ON servicios.ordenes_servicio (id_cliente);

-- ---------------------------------------------------------------------
-- Datos de prueba: 6 clientes (el 6 SIN órdenes) y 16 órdenes
-- ---------------------------------------------------------------------
INSERT INTO servicios.clientes (nombre, telefono, correo) VALUES
('María José López',      '8888-1234', 'mjlopez@correo.com'),
('Carlos Andrés Ruiz',    '8765-4321', 'cruiz@correo.com'),
('Ana Lucía Martínez',    '8456-7890', 'amartinez@correo.com'),
('José Daniel Pérez',     '8321-6547', 'jdperez@correo.com'),
('Sofía Valeria Gómez',   '8222-3344', 'sgomez@correo.com'),
('Luis Fernando Castillo','8111-5566', 'lcastillo@correo.com');  -- id 6: SIN órdenes

INSERT INTO servicios.ordenes_servicio (id_cliente, fecha_orden, tipo_servicio, costo, estado) VALUES
(1, '2026-09-02', 'Diagnóstico de laptop',             350.00, 'Finalizada'),
(1, '2026-09-15', 'Cambio de pantalla',               2800.00, 'Finalizada'),
(1, '2026-10-20', 'Limpieza interna',                  500.00, 'En proceso'),
(1, '2026-11-28', 'Instalación de software',           400.00, 'Pendiente'),
(2, '2026-09-05', 'Mantenimiento preventivo PC',       600.00, 'Finalizada'),
(2, '2026-10-01', 'Reemplazo de disco SSD',           2200.00, 'Finalizada'),
(2, '2026-11-10', 'Recuperación de datos',            1500.00, 'En proceso'),
(2, '2026-11-30', 'Diagnóstico de impresora',            0.00, 'Pendiente'),  -- costo 0 es válido (>= 0)
(3, '2026-09-12', 'Eliminación de virus',              450.00, 'Finalizada'),
(3, '2026-10-18', 'Ampliación de memoria RAM',        1800.00, 'Finalizada'),
(3, '2026-11-22', 'Reparación de teclado',             750.00, 'En proceso'),
(4, '2026-09-25', 'Formateo e instalación de Windows', 900.00, 'Finalizada'),
(4, '2026-10-30', 'Cambio de batería',                1300.00, 'En proceso'),
(4, '2026-12-01', 'Diagnóstico de laptop',             350.00, 'Pendiente'),
(5, '2026-10-08', 'Configuración de red',             1100.00, 'Finalizada'),
(5, DEFAULT,      'Mantenimiento preventivo PC',       600.00, 'Pendiente');  -- prueba el DEFAULT CURRENT_DATE

-- ---------------------------------------------------------------------
-- Verificación (valores esperados)
--   Cliente 1: 4 órdenes, 4050.00   | Cliente 4: 3 órdenes, 2550.00
--   Cliente 2: 4 órdenes, 4300.00   | Cliente 5: 2 órdenes, 1700.00
--   Cliente 3: 3 órdenes, 3000.00   | Cliente 6: 0 órdenes
--   Total: 16 órdenes, 15600.00
-- ---------------------------------------------------------------------
SELECT current_database();   -- debe devolver bdservicio_tecnico

SELECT c.id_cliente, c.nombre, COUNT(o.id_orden) AS ordenes, COALESCE(SUM(o.costo), 0) AS total
FROM servicios.clientes c
LEFT JOIN servicios.ordenes_servicio o ON o.id_cliente = c.id_cliente
GROUP BY c.id_cliente, c.nombre
ORDER BY c.id_cliente;

SELECT COUNT(*) AS total_ordenes, SUM(costo) AS suma_costos FROM servicios.ordenes_servicio;  -- 16 | 15600.00
SELECT COUNT(*) AS total_clientes FROM servicios.clientes;                                    -- 6


-- =====================================================================
-- BLOQUE 3: pruebas de restricciones (ejecutar UNA POR UNA; todas fallan)
-- =====================================================================

-- INSERT INTO servicios.ordenes_servicio (id_cliente, tipo_servicio, costo, estado)
-- VALUES (1, 'Prueba', -50, 'Pendiente');                 -- viola ck_ordenes_costo

-- INSERT INTO servicios.ordenes_servicio (id_cliente, tipo_servicio, costo, estado)
-- VALUES (1, 'Prueba', 100, 'Cancelada');                 -- viola ck_ordenes_estado

-- INSERT INTO servicios.ordenes_servicio (id_cliente, tipo_servicio, costo, estado)
-- VALUES (999, 'Prueba', 100, 'Pendiente');               -- viola fk_ordenes_cliente

-- INSERT INTO servicios.clientes (nombre, telefono, correo)
-- VALUES ('Duplicado', '8000-0000', 'cruiz@correo.com');  -- viola uq_clientes_correo

-- DELETE FROM servicios.clientes WHERE id_cliente = 1;    -- viola fk_ordenes_cliente (RESTRICT: tiene órdenes)

-- Después de las pruebas, los conteos deben seguir en 16 órdenes y 6 clientes.
