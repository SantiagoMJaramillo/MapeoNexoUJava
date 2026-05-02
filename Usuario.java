package modulo;

import java.util.ArrayList;
import java.util.List;

public class Usuario {

    private String nombre;
    private String contrasena;

    private List<Reserva> librosReservados   = new ArrayList<>();
    private List<Reserva> equiposReservados  = new ArrayList<>();
    private List<String>  activosDevueltos   = new ArrayList<>();
    private List<Ticket>  tickets            = new ArrayList<>();

    public Usuario(String nombre, String contrasena) {
        this.nombre    = nombre;
        this.contrasena = contrasena;
    }

    // ── Getters / Setters ──────────────────────────────────────────────────────

    public String getNombre()               { return nombre; }
    public void   setNombre(String nombre)  { this.nombre = nombre; }

    public String getContrasena()                   { return contrasena; }
    public void   setContrasena(String contrasena)  { this.contrasena = contrasena; }

    public List<Reserva> getLibrosReservados()  { return librosReservados; }
    public List<Reserva> getEquiposReservados() { return equiposReservados; }
    public List<String>  getActivosDevueltos()  { return activosDevueltos; }
    public List<Ticket>  getTickets()           { return tickets; }

    // ── Métodos de negocio ─────────────────────────────────────────────────────

    public boolean verificarContrasena(String pass) {
        return this.contrasena.equals(pass);
    }

    public void agregarLibroReservado(Reserva reserva) {
        librosReservados.add(reserva);
    }

    public void agregarEquipoReservado(Reserva reserva) {
        equiposReservados.add(reserva);
    }

    public void devolverLibro(int indice) {
        if (indice >= 0 && indice < librosReservados.size()) {
            activosDevueltos.add(librosReservados.get(indice).getNombreActivo());
            librosReservados.remove(indice);
        }
    }

    public void devolverEquipo(int indice) {
        if (indice >= 0 && indice < equiposReservados.size()) {
            activosDevueltos.add(equiposReservados.get(indice).getNombreActivo());
            equiposReservados.remove(indice);
        }
    }

    public void agregarTicket(Ticket ticket) {
        tickets.add(ticket);
    }

    @Override
    public String toString() {
        return "Usuario{nombre='" + nombre + "'}";
    }
}
