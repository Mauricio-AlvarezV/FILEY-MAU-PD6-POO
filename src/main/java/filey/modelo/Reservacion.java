package filey.modelo;

import java.time.LocalDate;

public class Reservacion {

    private final int identificador;
    private final int idStand;
    private final int idEditorial;
    private final LocalDate fechaReservacion;

    public Reservacion(int identificador, int idStand,
                       int idEditorial, LocalDate fechaReservacion) {

        if (identificador <= 0 || idStand <= 0 || idEditorial <= 0
                || fechaReservacion == null) {
            throw new IllegalArgumentException("Datos de reservacion no validos.");
        }

        this.identificador = identificador;
        this.idStand = idStand;
        this.idEditorial = idEditorial;
        this.fechaReservacion = fechaReservacion;
    }

    public int getIdentificador() {
        return identificador;
    }

    public int getIdStand() {
        return idStand;
    }

    public int getIdEditorial() {
        return idEditorial;
    }

    public LocalDate getFechaReservacion() {
        return fechaReservacion;
    }

    @Override
    public String toString() {
        return "Reservacion #" + identificador
                + " | Stand: " + idStand
                + " | Editorial: " + idEditorial
                + " | Fecha: " + fechaReservacion;
    }
}
