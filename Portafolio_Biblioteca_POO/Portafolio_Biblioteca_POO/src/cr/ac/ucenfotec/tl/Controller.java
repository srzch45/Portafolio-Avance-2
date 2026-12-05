package cr.ac.ucenfotec.tl;

import cr.ac.ucenfotec.bl.entities.Libro;
import cr.ac.ucenfotec.bl.entities.Prestamo;
import cr.ac.ucenfotec.bl.entities.Socio;
import cr.ac.ucenfotec.bl.logic.GestorLibro;
import cr.ac.ucenfotec.bl.logic.GestorPrestamo;
import cr.ac.ucenfotec.bl.logic.GestorSocio;
import cr.ac.ucenfotec.ui.Menu;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

public class Controller {
    // La clase Controller incluye todos los miembros necesarios para lograr la comunicación efectiva
    // entre la vista (i.e., Menu) y el modelo (i.e., los gestores).

    // Métodos
    public static void procesarSeleccionPrincipal(byte seleccion) throws Exception {
        switch(seleccion) {
            case 1:
                agregarLibro();
                break;
            case 2:
                registrarSocio();
                break;
            case 3:
                prestarLibro();
                break;
            case 4:
                devolverLibro();
                break;
            case 5:
                listarLibros();
                break;
            case 6:
                listarSocios();
                break;
            case 7:
                listarPrestamos();
                break;
            case 8:
                modificarLibro();
                break;
            case 9:
                modificarSocio();
                break;
            case 10:
                eliminarLibro();
                break;
            case 11:
                eliminarSocio();
                break;
            case 0:
                System.out.println("¡Gracias por utilizar nuestro programa! :D");
                break;
            default:
                System.out.println("La selección realizada no es válida.\n");
                break;
        }
    }

    // ---------- Libros ----------
    public static void agregarLibro() throws Exception {
        System.out.println("\n   --- Agregar un libro ---");
        String titulo = pedirTexto("Ingrese el título: ");
        String autor = pedirTexto("Ingrese el autor: ");
        String isbn = pedirTexto("Ingrese el ISBN: ");
        System.out.println(GestorLibro.agregarLibro(titulo, autor, isbn));
    }

    public static void listarLibros() throws Exception {
        LinkedHashMap<Integer, Libro> libros = GestorLibro.listarLibrosID();
        System.out.println("\n   --- Libros registrados ---");
        if (libros.isEmpty()) System.out.println("No hay libros registrados.");
        for (Libro libro : libros.values()) System.out.println(libro);
    }

    public static void modificarLibro() throws Exception {
        LinkedHashMap<Integer, Libro> libros = GestorLibro.listarLibrosID();
        if (libros.isEmpty()) {
            System.out.println("No hay libros registrados.");
            return;
        }
        System.out.println("\n   --- Modificar un libro ---");
        mostrarConID(libros);
        int id = pedirID("Ingrese el ID del libro a modificar: ", libros);
        if (id == -1) return;
        String titulo = pedirTexto("Ingrese el nuevo título: ");
        String autor = pedirTexto("Ingrese el nuevo autor: ");
        String isbn = pedirTexto("Ingrese el nuevo ISBN: ");
        System.out.println(GestorLibro.modificarLibro(id, titulo, autor, isbn));
    }

    public static void eliminarLibro() throws Exception {
        LinkedHashMap<Integer, Libro> libros = GestorLibro.listarLibrosID();
        if (libros.isEmpty()) {
            System.out.println("No hay libros registrados.");
            return;
        }
        System.out.println("\n   --- Eliminar un libro ---");
        mostrarConID(libros);
        int id = pedirID("Ingrese el ID del libro a eliminar: ", libros);
        if (id == -1) return;
        System.out.println(GestorLibro.eliminarLibro(id));
    }

    // ---------- Socios ----------
    public static void registrarSocio() throws Exception {
        System.out.println("\n   --- Registrar un socio ---");
        String nombre = pedirTexto("Ingrese el nombre: ");
        String cedula = pedirTexto("Ingrese la cédula: ");
        String correo = pedirTexto("Ingrese el correo: ");
        String provincia = pedirTexto("Ingrese la provincia: ");
        String canton = pedirTexto("Ingrese el cantón: ");
        String detalle = pedirTexto("Ingrese el detalle de la dirección: ");
        System.out.println(GestorSocio.registrarSocio(nombre, cedula, correo, provincia, canton, detalle));
    }

    public static void listarSocios() throws Exception {
        LinkedHashMap<Integer, Socio> socios = GestorSocio.listarSociosID();
        System.out.println("\n   --- Socios registrados ---");
        if (socios.isEmpty()) System.out.println("No hay socios registrados.");
        for (Socio socio : socios.values()) System.out.println(socio);
    }

    public static void modificarSocio() throws Exception {
        LinkedHashMap<Integer, Socio> socios = GestorSocio.listarSociosID();
        if (socios.isEmpty()) {
            System.out.println("No hay socios registrados.");
            return;
        }
        System.out.println("\n   --- Modificar un socio ---");
        mostrarConID(socios);
        int id = pedirID("Ingrese el ID del socio a modificar: ", socios);
        if (id == -1) return;
        String nombre = pedirTexto("Ingrese el nuevo nombre: ");
        String correo = pedirTexto("Ingrese el nuevo correo: ");
        String provincia = pedirTexto("Ingrese la nueva provincia: ");
        String canton = pedirTexto("Ingrese el nuevo cantón: ");
        String detalle = pedirTexto("Ingrese el nuevo detalle de la dirección: ");
        System.out.println(GestorSocio.modificarSocio(id, nombre, correo, provincia, canton, detalle));
    }

    public static void eliminarSocio() throws Exception {
        LinkedHashMap<Integer, Socio> socios = GestorSocio.listarSociosID();
        if (socios.isEmpty()) {
            System.out.println("No hay socios registrados.");
            return;
        }
        System.out.println("\n   --- Eliminar un socio ---");
        mostrarConID(socios);
        int id = pedirID("Ingrese el ID del socio a eliminar: ", socios);
        if (id == -1) return;
        System.out.println(GestorSocio.eliminarSocio(id));
    }

    // ---------- Préstamos ----------
    public static void prestarLibro() throws Exception {
        System.out.println("\n   --- Prestar un libro ---");
        String isbn = pedirTexto("Ingrese el ISBN del libro: ");
        String cedula = pedirTexto("Ingrese la cédula del socio: ");
        System.out.println(GestorPrestamo.prestarLibro(isbn, cedula));
    }

    public static void devolverLibro() throws Exception {
        System.out.println("\n   --- Devolver un libro ---");
        String isbn = pedirTexto("Ingrese el ISBN del libro: ");
        System.out.println(GestorPrestamo.devolverLibro(isbn));
    }

    public static void listarPrestamos() throws Exception {
        ArrayList<Prestamo> prestamos = GestorPrestamo.listarPrestamos();
        System.out.println("\n   --- Préstamos registrados ---");
        if (prestamos.isEmpty()) System.out.println("No hay préstamos registrados.");
        for (Prestamo prestamo : prestamos) System.out.println(prestamo);
    }

    // ---------- Auxiliares de comunicación con la vista ----------
    private static String pedirTexto(String mensaje) throws Exception {
        String texto;
        do {
            System.out.print(mensaje);
            texto = Menu.leerTexto().trim();
            if (texto.isEmpty()) System.out.println("El dato no puede estar vacío.");
        } while (texto.isEmpty());
        return texto;
    }

    private static <T> void mostrarConID(Map<Integer, T> elementos) {
        for (Map.Entry<Integer, T> e : elementos.entrySet()) {
            System.out.println("ID " + e.getKey() + ":\n" + e.getValue());
        }
    }

    // Devuelve el ID elegido, o -1 si el usuario cancela con 0.
    private static <T> int pedirID(String mensaje, Map<Integer, T> elementos) throws Exception {
        while (true) {
            try {
                System.out.print(mensaje + "(0 para cancelar) ");
                int id = Integer.parseInt(Menu.leerTexto().trim());
                if (id == 0) return -1;
                if (elementos.containsKey(id)) return id;
                System.out.println("El ID indicado no existe en la lista.");
            } catch (NumberFormatException e) {
                System.out.println("El dato ingresado no es un número válido.");
            }
        }
    }
}
