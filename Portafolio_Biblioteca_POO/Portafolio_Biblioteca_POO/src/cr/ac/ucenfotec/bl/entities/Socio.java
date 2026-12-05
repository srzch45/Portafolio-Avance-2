package cr.ac.ucenfotec.bl.entities;

/**
 * Socio: ABSTRACCIÓN de una persona inscrita en la biblioteca.
 *
 * COMPOSICIÓN: el Socio CREA su propia Direccion en el constructor.
 * La Direccion no existe fuera del Socio: si el Socio desaparece,
 * su Direccion desaparece con él.
 */
public class Socio {

    // Atributos
    private String nombre;
    private String cedula;
    private String correo;
    private Direccion direccion; // parte de la composición

    // Métodos
    // Constructor
    public Socio(String nombre, String cedula, String correo,
                 String provincia, String canton, String detalle) {
        this.nombre = nombre;
        this.cedula = cedula;
        this.correo = correo;
        // La parte se crea dentro del todo => composición
        this.direccion = new Direccion(provincia, canton, detalle);
    }

    // Getters
    public String getNombre() { return nombre; }
    public String getCedula() { return cedula; }
    public String getCorreo() { return correo; }
    public Direccion getDireccion() { return direccion; }

    // Setters
    public void setNombre(String nuevoNombre) { nombre = nuevoNombre; }
    public void setCorreo(String nuevoCorreo) { correo = nuevoCorreo; }

    // toString()
    public String toString() {
        return "Socio: " +
                "\nNombre: " + nombre +
                "\nCédula: " + cedula +
                "\nCorreo: " + correo +
                "\nDirección: " + direccion + "\n";
    }
}
