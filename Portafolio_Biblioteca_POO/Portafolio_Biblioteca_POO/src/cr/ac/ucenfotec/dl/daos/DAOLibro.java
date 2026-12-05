package cr.ac.ucenfotec.dl.daos;

import cr.ac.ucenfotec.bl.entities.Libro;
import cr.ac.ucenfotec.dl.Connector;

import java.sql.ResultSet;
import java.util.LinkedHashMap;

public class DAOLibro {
    // La clase DAOLibro implementa los métodos para manejar las operaciones relacionadas con
    // la tabla t_libros de la base de datos.

    // Métodos
    public static String insertarLibro(Libro libroInsertar) throws Exception {
        String statement = "INSERT INTO t_libros(titulo, autor, isbn, disponible) VALUES (?, ?, ?, ?);";
        Connector.getConnection().ejecutarStatement(statement, libroInsertar.getTitulo(),
                libroInsertar.getAutor(), libroInsertar.getIsbn(), libroInsertar.isDisponible());
        return "El libro se registró en la base de datos correctamente.";
    }

    // Devuelve un mapa id -> Libro con todos los libros, ordenados por id.
    public static LinkedHashMap<Integer, Libro> listarLibros() throws Exception {
        LinkedHashMap<Integer, Libro> listaLibros = new LinkedHashMap<>();
        try (ResultSet resultado = Connector.getConnection().ejecutarQuery("SELECT * FROM t_libros ORDER BY id;")) {
            while (resultado.next()) {
                listaLibros.put(resultado.getInt("id"), construirLibro(resultado));
            }
        }
        return listaLibros;
    }

    // Devuelve el id del libro con el ISBN indicado, o null si no existe.
    public static Integer buscarIdPorIsbn(String isbn) throws Exception {
        try (ResultSet resultado = Connector.getConnection().ejecutarQuery("SELECT id FROM t_libros WHERE isbn = ?;", isbn)) {
            return resultado.next() ? resultado.getInt("id") : null;
        }
    }

    // Devuelve el libro con el id indicado, o null si no existe.
    public static Libro buscarLibro(int idLibro) throws Exception {
        try (ResultSet resultado = Connector.getConnection().ejecutarQuery("SELECT * FROM t_libros WHERE id = ?;", idLibro)) {
            return resultado.next() ? construirLibro(resultado) : null;
        }
    }

    public static String modificarLibro(int idLibro, Libro libroModificar) throws Exception {
        String statement = "UPDATE t_libros SET titulo = ?, autor = ?, isbn = ? WHERE id = ?;";
        int filas = Connector.getConnection().ejecutarStatement(statement, libroModificar.getTitulo(),
                libroModificar.getAutor(), libroModificar.getIsbn(), idLibro);
        return filas > 0 ? "El libro se modificó en la base de datos correctamente."
                : "No existe un libro con ese identificador.";
    }

    public static void actualizarDisponibilidad(int idLibro, boolean disponible) throws Exception {
        Connector.getConnection().ejecutarStatement("UPDATE t_libros SET disponible = ? WHERE id = ?;", disponible, idLibro);
    }

    public static String eliminarLibro(int idLibro) throws Exception {
        int filas = Connector.getConnection().ejecutarStatement("DELETE FROM t_libros WHERE id = ?;", idLibro);
        return filas > 0 ? "El libro se eliminó de la base de datos correctamente."
                : "No existe un libro con ese identificador.";
    }

    static Libro construirLibro(ResultSet resultado) throws Exception {
        return new Libro(resultado.getString("titulo"), resultado.getString("autor"),
                resultado.getString("isbn"), resultado.getBoolean("disponible"));
    }
}
