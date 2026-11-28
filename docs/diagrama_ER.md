# Diagrama Entidad-Relación

El sistema FILEY utiliza cuatro entidades principales: STANDS, EDITORIALES, RESERVACIONES y PAGOS.

## Diagrama

```mermaid
erDiagram
    STANDS {
        INTEGER identificador PK
        DOUBLE ancho
        DOUBLE largo
        DOUBLE precio_por_metro_cuadrado
        VARCHAR estado
    }

    EDITORIALES {
        INTEGER identificador PK
        VARCHAR nombre
        VARCHAR correo
    }

    RESERVACIONES {
        INTEGER identificador PK
        INTEGER id_stand FK
        INTEGER id_editorial FK
        DATE fecha_reservacion
        NUMERIC costo_total
        DATE fecha_limite_pago
    }

    PAGOS {
        INTEGER identificador PK
        INTEGER id_reservacion FK
        NUMERIC monto
        DATE fecha_pago
    }

    STANDS ||--o{ RESERVACIONES : tiene
    EDITORIALES ||--o{ RESERVACIONES : realiza
    RESERVACIONES ||--o{ PAGOS : recibe



```
