package cr.ac.ucenfotec.dl.daos;

import cr.ac.ucenfotec.bl.entities.Socio;
import cr.ac.ucenfotec.dl.Connector;

import java.sql.ResultSet;
import java.util.LinkedHashMap;

public class DAOSocio {
    // La clase DAOSocio implementa los métodos para manejar las operaciones relacionadas con
    // la tabla t_socios de la base de datos. La Direccion (parte de la composición) se guarda
    // en las columnas provincia, canton y detalle de la misma tabla.

    // Métodos
    public static String insertarSocio(Socio socioInsertar) throws Exception {
        String statement = "INSERT INTO t_socios(nombre, cedula, correo, provincia, canton, detalle) " +
                "VALUES (?, ?, ?, ?, ?, ?);";
        Connector.getConnection().ejecutarStatement(statement, socioInsertar.getNombre(),
                socioInsertar.getCedula(), socioInsertar.getCorreo(),
                socioInsertar.getDireccion().getProvincia(), socioInsertar.getDireccion().getCanton(),
                socioInsertar.getDireccion().getDetalle());
        return "El socio se registró en la base de datos correctamente.";
    }

    // Devuelve un mapa id -> Socio con todos los socios, ordenados por id.
    public static LinkedHashMap<Integer, Socio> listarSocios() throws Exception {
        LinkedHashMap<Integer, Socio> listaSocios = new LinkedHashMap<>();
        try (ResultSet resultado = Connector.getConnection().ejecutarQuery("SELECT * FROM t_socios ORDER BY id;")) {
            while (resultado.next()) {
                listaSocios.put(resultado.getInt("id"), construirSocio(resultado));
            }
        }
        return listaSocios;
    }

    // Devuelve el id del socio con la cédula indicada, o null si no existe.
    public static Integer buscarIdPorCedula(String cedula) throws Exception {
        try (ResultSet resultado = Connector.getConnection().ejecutarQuery("SELECT id FROM t_socios WHERE cedula = ?;", cedula)) {
            return resultado.next() ? resultado.getInt("id") : null;
        }
    }

    public static String modificarSocio(int idSocio, Socio socioModificar) throws Exception {
        String statement = "UPDATE t_socios SET nombre = ?, correo = ?, provincia = ?, canton = ?, detalle = ? WHERE id = ?;";
        int filas = Connector.getConnection().ejecutarStatement(statement, socioModificar.getNombre(),
                socioModificar.getCorreo(), socioModificar.getDireccion().getProvincia(),
                socioModificar.getDireccion().getCanton(), socioModificar.getDireccion().getDetalle(), idSocio);
        return filas > 0 ? "El socio se modificó en la base de datos correctamente."
                : "No existe un socio con ese identificador.";
    }

    public static String eliminarSocio(int idSocio) throws Exception {
        int filas = Connector.getConnection().ejecutarStatement("DELETE FROM t_socios WHERE id = ?;", idSocio);
        return filas > 0 ? "El socio se eliminó de la base de datos correctamente."
                : "No existe un socio con ese identificador.";
    }

    static Socio construirSocio(ResultSet resultado) throws Exception {
        return new Socio(resultado.getString("nombre"), resultado.getString("cedula"),
                resultado.getString("correo"), resultado.getString("provincia"),
                resultado.getString("canton"), resultado.getString("detalle"));
    }
}
