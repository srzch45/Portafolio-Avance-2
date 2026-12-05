package cr.ac.ucenfotec.dl;

import java.sql.*;

public class DBAccess {
    // La clase DBAccess tiene los miembros necesarios para controlar la conexión con la base de datos.

    // Atributos
    private final Connection connection;

    // Métodos
    // Constructor
    public DBAccess(String direccion, String usuario, String contrasenia) throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        connection = DriverManager.getConnection(direccion, usuario, contrasenia);
    }

    // Rutina que recibe un String con una sentencia de MySQL (INSERT, UPDATE o DELETE) con signos de
    // interrogación como parámetros, y los valores que los reemplazan, en orden. Devuelve la cantidad
    // de filas afectadas.
    public int ejecutarStatement(String pStatement, Object... pValores) throws SQLException {
        try (PreparedStatement preparedStatement = connection.prepareStatement(pStatement)) {
            asignarValores(preparedStatement, pValores);
            return preparedStatement.executeUpdate();
        }
    }

    // Rutina que recibe un String con un query de MySQL (con signos de interrogación como parámetros)
    // y los valores que los reemplazan, y lo ejecuta almacenando los resultados en un ResultSet.
    // El PreparedStatement se cierra automáticamente al cerrarse el ResultSet.
    public ResultSet ejecutarQuery(String pQuery, Object... pValores) throws SQLException {
        PreparedStatement preparedStatement = connection.prepareStatement(pQuery);
        preparedStatement.closeOnCompletion();
        asignarValores(preparedStatement, pValores);
        return preparedStatement.executeQuery();
    }

    private void asignarValores(PreparedStatement preparedStatement, Object[] pValores) throws SQLException {
        for (int i = 0; i < pValores.length; i++) {
            preparedStatement.setObject(i + 1, pValores[i]);
        }
    }
}
