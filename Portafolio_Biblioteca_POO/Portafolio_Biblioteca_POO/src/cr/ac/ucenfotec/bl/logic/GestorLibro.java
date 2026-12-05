package cr.ac.ucenfotec.bl.logic;

import cr.ac.ucenfotec.bl.entities.Libro;
import cr.ac.ucenfotec.dl.daos.DAOLibro;

import java.util.LinkedHashMap;

public class GestorLibro {
    // La clase GestorLibro contiene los métodos necesarios para implementar la lógica de negocios de la
    // clase Libro. Cuando el usuario envíe señales a la vista que tengan que ver con algún
    // comportamiento que involucre a un Libro, el controlador invocará los métodos de esta clase.
    // A su vez, esta clase se comunicará con el DAO del Libro cuando sea necesario reflejar algún
    // procedimiento en la correspondiente tabla de la base de datos.

    // Métodos
    public static String agregarLibro(String titulo, String autor, String isbn) throws Exception {
        if (DAOLibro.buscarIdPorIsbn(isbn) != null) {
            return "Ya existe un libro registrado con el ISBN " + isbn + ".";
        }
        Libro nuevoLibro = new Libro(titulo, autor, isbn);
        return DAOLibro.insertarLibro(nuevoLibro);
    }

    public static LinkedHashMap<Integer, Libro> listarLibrosID() throws Exception {
        return DAOLibro.listarLibros();
    }

    public static String modificarLibro(int idLibro, String titulo, String autor, String isbn) throws Exception {
        Libro libroActual = DAOLibro.buscarLibro(idLibro);
        if (libroActual == null) return "No existe un libro con ese identificador.";
        Integer idConIsbn = DAOLibro.buscarIdPorIsbn(isbn);
        if (idConIsbn != null && idConIsbn != idLibro) {
            return "Ya existe otro libro registrado con el ISBN " + isbn + ".";
        }
        libroActual.setTitulo(titulo);
        libroActual.setAutor(autor);
        libroActual.setIsbn(isbn);
        return DAOLibro.modificarLibro(idLibro, libroActual);
    }

    public static String eliminarLibro(int idLibro) throws Exception {
        return DAOLibro.eliminarLibro(idLibro);
    }
}
