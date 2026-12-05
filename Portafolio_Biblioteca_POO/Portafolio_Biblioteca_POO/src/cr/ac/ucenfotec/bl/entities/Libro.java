package cr.ac.ucenfotec.bl.entities;

/**
 * Libro: ABSTRACCIÓN de un libro físico de la biblioteca.
 * ENCAPSULAMIENTO: atributos privados; el estado "disponible"
 * solo cambia mediante prestar() y devolver(), no desde afuera.
 */
public class Libro {

    // Atributos
    private String titulo;
    private String autor;
    private String isbn;
    private boolean disponible;

    // Métodos
    // Constructores
    public Libro(String titulo, String autor, String isbn) {
        this(titulo, autor, isbn, true); // todo libro nuevo está disponible
    }

    public Libro(String titulo, String autor, String isbn, boolean disponible) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.disponible = disponible;
    }

    // Getters
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public String getIsbn() { return isbn; }
    public boolean isDisponible() { return disponible; }

    // Setters
    public void setTitulo(String nuevoTitulo) { titulo = nuevoTitulo; }
    public void setAutor(String nuevoAutor) { autor = nuevoAutor; }
    public void setIsbn(String nuevoIsbn) { isbn = nuevoIsbn; }

    // toString()
    public String toString() {
        return "Libro: " +
                "\nTítulo: " + titulo +
                "\nAutor: " + autor +
                "\nISBN: " + isbn +
                "\nEstado: " + (disponible ? "disponible" : "prestado") + "\n";
    }

    // Operaciones
    /** Marca el libro como prestado (regla de negocio protegida). */
    public void prestar() {
        if (!disponible) {
            throw new IllegalStateException("El libro ya está prestado.");
        }
        disponible = false;
    }

    /** Marca el libro como disponible otra vez. */
    public void devolver() {
        disponible = true;
    }
}
