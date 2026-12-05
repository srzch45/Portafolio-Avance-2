package cr.ac.ucenfotec.bl.entities;

/**
 * Direccion: ABSTRACCIÓN de un lugar de residencia.
 * Solo se modelan los datos relevantes para la biblioteca.
 * ENCAPSULAMIENTO: atributos privados, acceso por getters.
 */
public class Direccion {

    // Atributos
    private String provincia;
    private String canton;
    private String detalle;

    // Métodos
    // Constructor
    public Direccion(String provincia, String canton, String detalle) {
        this.provincia = provincia;
        this.canton = canton;
        this.detalle = detalle;
    }

    // Getters
    public String getProvincia() { return provincia; }
    public String getCanton() { return canton; }
    public String getDetalle() { return detalle; }

    // toString()
    public String toString() {
        return provincia + ", " + canton + " (" + detalle + ")";
    }
}
