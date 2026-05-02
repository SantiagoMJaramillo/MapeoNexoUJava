package modulo;

/**
 * Ticket de soporte creado por un usuario.
 * La descripción se recorta automáticamente a 50 caracteres.
 */
public class Ticket {

    private static final int MAX_LONGITUD = 50;

    private String descripcion;

    public Ticket(String descripcion) {
        this.descripcion = truncar(descripcion);
    }

    // ── Getters / Setters ──────────────────────────────────────────────────────

    public String getDescripcion()                   { return descripcion; }
    public void   setDescripcion(String descripcion) { this.descripcion = truncar(descripcion); }

    // ── Helpers ────────────────────────────────────────────────────────────────

    private static String truncar(String texto) {
        if (texto == null) return "";
        return texto.length() > MAX_LONGITUD ? texto.substring(0, MAX_LONGITUD) : texto;
    }

    @Override
    public String toString() {
        return "Ticket{descripcion='" + descripcion + "'}";
    }
}
