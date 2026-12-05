package cr.ac.ucenfotec.dl.daos;

import cr.ac.ucenfotec.bl.entities.Libro;
import cr.ac.ucenfotec.bl.entities.Prestamo;
import cr.ac.ucenfotec.bl.entities.Socio;
import cr.ac.ucenfotec.dl.Connector;

import java.sql.Date;
import java.sql.ResultSet;
import java.util.ArrayList;

public class DAOPrestamo {
    // La clase DAOPrestamo implementa los métodos para manejar las operaciones relacionadas con
    // la tabla t_prestamos de la base de datos.

    // Métodos
    public static String insertarPrestamo(int idLibro, int idSocio, Prestamo prestamoInsertar) throws Exception {
        String statement = "INSERT INTO t_prestamos(id_libro, id_socio, fecha, devuelto) VALUES (?, ?, ?, ?);";
        Connector.getConnection().ejecutarStatement(statement, idLibro, idSocio,
                Date.valueOf(prestamoInsertar.getFecha()), prestamoInsertar.isDevuelto());
        return "El préstamo se registró en la base de datos correctamente.";
    }

    public static ArrayList<Prestamo> listarPrestamos() throws Exception {
        ArrayList<Prestamo> listaPrestamos = new ArrayList<>();
        String query = "SELECT p.fecha, p.devuelto, " +
                "l.titulo, l.autor, l.isbn, l.disponible, " +
                "s.nombre, s.cedula, s.correo, s.provincia, s.canton, s.detalle " +
                "FROM t_prestamos p " +
                "INNER JOIN t_libros l ON p.id_libro = l.id " +
                "INNER JOIN t_socios s ON p.id_socio = s.id " +
                "ORDER BY p.id;";
        try (ResultSet resultado = Connector.getConnection().ejecutarQuery(query)) {
            while (resultado.next()) {
                Libro libro = DAOLibro.construirLibro(resultado);
                Socio socio = DAOSocio.construirSocio(resultado);
                listaPrestamos.add(new Prestamo(libro, socio, resultado.getDate("fecha").toLocalDate(),
                        resultado.getBoolean("devuelto")));
            }
        }
        return listaPrestamos;
    }

    // Marca como devuelto el préstamo pendiente de un libro. Devuelve false si no había ninguno.
    public static boolean marcarDevuelto(int idLibro) throws Exception {
        String statement = "UPDATE t_prestamos SET devuelto = TRUE WHERE id_libro = ? AND devuelto = FALSE;";
        return Connector.getConnection().ejecutarStatement(statement, idLibro) > 0;
    }
}
