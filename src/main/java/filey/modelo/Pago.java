package filey.modelo;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Pago {

    private final int identificador;
    private final int idReservacion;
    private final BigDecimal monto;
    private final LocalDate fechaPago;

    public Pago(int identificador, int idReservacion,
                BigDecimal monto, LocalDate fechaPago) {

        if (identificador <= 0 || idReservacion <= 0) {
            throw new IllegalArgumentException(
                "Los identificadores deben ser positivos."
            );
        }

        if (monto == null || monto.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                "El monto debe ser mayor que cero."
            );
        }

        if (fechaPago == null) {
            throw new IllegalArgumentException(
                "La fecha de pago es obligatoria."
            );
        }

        this.identificador = identificador;
        this.idReservacion = idReservacion;
        this.monto = monto;
        this.fechaPago = fechaPago;
    }

    public int getIdentificador() {
        return identificador;
    }

    public int getIdReservacion() {
        return idReservacion;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public LocalDate getFechaPago() {
        return fechaPago;
    }

    @Override
    public String toString() {
        return "Pago #" + identificador
            + " | Reservacion: " + idReservacion
            + " | Monto: $" + monto
            + " | Fecha: " + fechaPago;
    }
}
