-- Datos de prueba para editoriales
INSERT INTO editoriales (identificador, nombre, correo)
VALUES
    (1, 'Editorial Alfa', 'alfa@correo.com'),
    (2, 'Editorial Beta', 'beta@correo.com'),
    (3, 'Editorial Gamma', 'gamma@correo.com');

-- Datos de prueba para stands
INSERT INTO stands (
    identificador,
    ancho,
    largo,
    precio_por_metro_cuadrado,
    estado
)
VALUES
    (1, 3.0, 3.0, 1500, 'DISPONIBLE'),
    (2, 4.0, 3.0, 1500, 'RESERVADO'),
    (3, 5.0, 4.0, 1800, 'VENDIDO');

-- Datos de prueba para reservaciones
INSERT INTO reservaciones (
    identificador,
    id_stand,
    id_editorial,
    fecha_reservacion
)
VALUES
    (1, 2, 1, '2026-11-16'),
    (2, 3, 2, '2026-11-15');