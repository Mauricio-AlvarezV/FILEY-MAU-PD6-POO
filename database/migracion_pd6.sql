-- ============================================
-- MIGRACION PD6: SISTEMA DE PAGOS
-- ============================================

-- 1. Agregar informacion financiera a reservaciones

ALTER TABLE reservaciones
ADD COLUMN IF NOT EXISTS costo_total NUMERIC(12,2);

ALTER TABLE reservaciones
ADD COLUMN IF NOT EXISTS fecha_limite_pago DATE;

-- 2. Calcular los datos de reservaciones existentes

UPDATE reservaciones r
SET costo_total = s.ancho * s.largo * s.precio_por_metro_cuadrado,
    fecha_limite_pago = r.fecha_reservacion + 30
FROM stands s
WHERE r.id_stand = s.identificador
AND (r.costo_total IS NULL OR r.fecha_limite_pago IS NULL);

-- 3. Establecer campos obligatorios

ALTER TABLE reservaciones
ALTER COLUMN costo_total SET NOT NULL;

ALTER TABLE reservaciones
ALTER COLUMN fecha_limite_pago SET NOT NULL;

-- 4. Funcion para calcular costo y fecha limite automaticamente

CREATE OR REPLACE FUNCTION calcular_datos_reservacion()
RETURNS TRIGGER AS $$
BEGIN
    SELECT ancho * largo * precio_por_metro_cuadrado
    INTO NEW.costo_total
    FROM stands
    WHERE identificador = NEW.id_stand;

    NEW.fecha_limite_pago := NEW.fecha_reservacion + 30;

    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

-- 5. Crear trigger

DROP TRIGGER IF EXISTS trg_calcular_reservacion ON reservaciones;

CREATE TRIGGER trg_calcular_reservacion
BEFORE INSERT OR UPDATE OF id_stand, fecha_reservacion
ON reservaciones
FOR EACH ROW
EXECUTE FUNCTION calcular_datos_reservacion();

-- 6. Crear tabla de pagos

CREATE TABLE IF NOT EXISTS pagos (
    identificador INTEGER PRIMARY KEY,
    id_reservacion INTEGER NOT NULL,
    monto NUMERIC(12,2) NOT NULL,
    fecha_pago DATE NOT NULL DEFAULT CURRENT_DATE,

    CONSTRAINT fk_pago_reservacion
        FOREIGN KEY (id_reservacion)
        REFERENCES reservaciones(identificador),

    CONSTRAINT chk_pago_monto
        CHECK (monto > 0)
);

-- 7. Crear indices para consultas

CREATE INDEX IF NOT EXISTS idx_pagos_fecha
ON pagos(fecha_pago);

CREATE INDEX IF NOT EXISTS idx_pagos_reservacion
ON pagos(id_reservacion);
