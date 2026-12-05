package cr.ac.ucenfotec.bl.entities;

import java.time.LocalDate;

/**
 * Prestamo: registra que un Socio se llevó un Libro en una fecha.
 * ASOCIACIÓN: referencia a Libro y Socio, pero no los crea ni los controla.
 */
public class Prestamo {

    // Atributos
    private Libro libro;
    private Socio socio;
    private LocalDate fecha;
    private boolean devuelto;

    // Métodos
    // Constructores
    public Prestamo(Libro libro, Socio socio) {
        this(libro, socio, LocalDate.now(), false);
    }

    public Prestamo(Libro libro, Socio socio, LocalDate fecha, boolean devuelto) {
        this.libro = libro;
        this.socio = socio;
        this.fecha = fecha;
        this.devuelto = devuelto;
    }

    // Getters
    public Libro getLibro() { return libro; }
    public Socio getSocio() { return socio; }
    public LocalDate getFecha() { return fecha; }
    public boolean isDevuelto() { return devuelto; }

    // toString()
    public String toString() {
        return "Préstamo: " +
                "\n" + socio.getNombre() + " tomó \"" + libro.getTitulo() + "\" el " + fecha +
                "\nEstado: " + (devuelto ? "devuelto" : "pendiente de devolución") + "\n";
    }
}
