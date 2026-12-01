CREATE TABLE IF NOT EXISTS stands (
    identificador INTEGER PRIMARY KEY,
    ancho DOUBLE PRECISION NOT NULL,
    largo DOUBLE PRECISION NOT NULL,
    precio_por_metro_cuadrado DOUBLE PRECISION NOT NULL,
    estado VARCHAR(20) NOT NULL DEFAULT 'DISPONIBLE',
    CHECK (ancho > 0),
    CHECK (largo > 0),
    CHECK (precio_por_metro_cuadrado > 0),
    CHECK (estado IN ('DISPONIBLE', 'RESERVADO', 'VENDIDO'))
);

CREATE TABLE IF NOT EXISTS editoriales (
    identificador INTEGER PRIMARY KEY,
    nombre VARCHAR(150) NOT NULL,
    correo VARCHAR(150) NOT NULL
);

CREATE TABLE IF NOT EXISTS reservaciones (
    identificador INTEGER PRIMARY KEY,
    id_stand INTEGER NOT NULL,
    id_editorial INTEGER NOT NULL,
    fecha_reservacion DATE NOT NULL,
    CONSTRAINT fk_reservacion_stand
        FOREIGN KEY (id_stand)
        REFERENCES stands(identificador),
    CONSTRAINT fk_reservacion_editorial
        FOREIGN KEY (id_editorial)
        REFERENCES editoriales(identificador)
);