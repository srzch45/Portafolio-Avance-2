package cr.ac.ucenfotec.bl.logic;

import cr.ac.ucenfotec.bl.entities.Libro;
import cr.ac.ucenfotec.bl.entities.Prestamo;
import cr.ac.ucenfotec.bl.entities.Socio;
import cr.ac.ucenfotec.dl.daos.DAOLibro;
import cr.ac.ucenfotec.dl.daos.DAOPrestamo;
import cr.ac.ucenfotec.dl.daos.DAOSocio;

import java.util.ArrayList;

public class GestorPrestamo {
    // La clase GestorPrestamo implementa la lógica de préstamos y devoluciones.
    // DEPENDENCIA: usa Libro, Socio y Prestamo solo como variables locales dentro de sus métodos.

    // Métodos
    public static String prestarLibro(String isbn, String cedula) throws Exception {
        Integer idLibro = DAOLibro.buscarIdPorIsbn(isbn);
        if (idLibro == null) return "No existe un libro con ISBN " + isbn + ".";
        Integer idSocio = DAOSocio.buscarIdPorCedula(cedula);
        if (idSocio == null) return "No existe un socio con cédula " + cedula + ".";

        Libro libro = DAOLibro.buscarLibro(idLibro);
        Socio socio = DAOSocio.listarSocios().get(idSocio);
        try {
            libro.prestar(); // la regla de negocio vive en la entidad
        } catch (IllegalStateException e) {
            return e.getMessage();
        }
        DAOLibro.actualizarDisponibilidad(idLibro, libro.isDisponible());
        return DAOPrestamo.insertarPrestamo(idLibro, idSocio, new Prestamo(libro, socio));
    }

    public static String devolverLibro(String isbn) throws Exception {
        Integer idLibro = DAOLibro.buscarIdPorIsbn(isbn);
        if (idLibro == null) return "No existe un libro con ISBN " + isbn + ".";
        Libro libro = DAOLibro.buscarLibro(idLibro);
        if (libro.isDisponible()) return "El libro no está prestado.";
        libro.devolver();
        DAOLibro.actualizarDisponibilidad(idLibro, libro.isDisponible());
        DAOPrestamo.marcarDevuelto(idLibro);
        return "El libro se devolvió correctamente.";
    }

    public static ArrayList<Prestamo> listarPrestamos() throws Exception {
        return DAOPrestamo.listarPrestamos();
    }
}
