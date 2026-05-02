package modulo;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Representa la reserva de un activo (libro o equipo).
 * Guarda el nombre del activo y la fecha límite de entrega.
 */
public class Reserva {

    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    private String    nombreActivo;
    private LocalDate fechaEntrega;

    public Reserva(String nombreActivo, LocalDate fechaEntrega) {
        this.nombreActivo = nombreActivo;
        this.fechaEntrega = fechaEntrega;
    }

    // ── Getters / Setters ──────────────────────────────────────────────────────

    public String getNombreActivo()                   { return nombreActivo; }
    public void   setNombreActivo(String nombreActivo){ this.nombreActivo = nombreActivo; }

    public LocalDate getFechaEntrega()                { return fechaEntrega; }
    public void      setFechaEntrega(LocalDate fecha) { this.fechaEntrega = fecha; }

    // ── Métodos de negocio ─────────────────────────────────────────────────────

    /** Extiende la reserva sumando los días indicados (1-30). */
    public boolean extender(int dias) {
        if (dias < 1 || dias > 30) return false;
        this.fechaEntrega = this.fechaEntrega.plusDays(dias);
        return true;
    }

    public String getFechaEntregaFormateada() {
        return fechaEntrega.format(FMT);
    }

    @Override
    public String toString() {
        return nombreActivo + " | Entrega: " + getFechaEntregaFormateada();
    }
}
