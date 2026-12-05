package cr.ac.ucenfotec.bl.logic;

import cr.ac.ucenfotec.bl.entities.Socio;
import cr.ac.ucenfotec.dl.daos.DAOSocio;

import java.util.LinkedHashMap;

public class GestorSocio {
    // La clase GestorSocio contiene los métodos necesarios para implementar la lógica de negocios de la
    // clase Socio. El Socio construye su propia Direccion (composición), por lo que aquí solo se
    // le pasan los datos sueltos de la dirección.

    // Métodos
    public static String registrarSocio(String nombre, String cedula, String correo,
                                        String provincia, String canton, String detalle) throws Exception {
        if (DAOSocio.buscarIdPorCedula(cedula) != null) {
            return "Ya existe un socio registrado con la cédula " + cedula + ".";
        }
        Socio nuevoSocio = new Socio(nombre, cedula, correo, provincia, canton, detalle);
        return DAOSocio.insertarSocio(nuevoSocio);
    }

    public static LinkedHashMap<Integer, Socio> listarSociosID() throws Exception {
        return DAOSocio.listarSocios();
    }

    public static String modificarSocio(int idSocio, String nombre, String correo,
                                        String provincia, String canton, String detalle) throws Exception {
        // La cédula identifica al socio y no se modifica, por eso se conserva la actual.
        Socio socioActual = DAOSocio.listarSocios().get(idSocio);
        if (socioActual == null) return "No existe un socio con ese identificador.";
        Socio socioModificado = new Socio(nombre, socioActual.getCedula(), correo, provincia, canton, detalle);
        return DAOSocio.modificarSocio(idSocio, socioModificado);
    }

    public static String eliminarSocio(int idSocio) throws Exception {
        return DAOSocio.eliminarSocio(idSocio);
    }
}
