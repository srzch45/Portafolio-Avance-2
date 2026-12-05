package cr.ac.ucenfotec.ui;

import cr.ac.ucenfotec.bl.exceptions.OpcionInvalidaException;
import cr.ac.ucenfotec.tl.Controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Menu {

    // Atributos
    private static final BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

    // Métodos
    public static void menuPrincipal() throws Exception {
        byte opcion = -1;
        do {
            System.out.println("\n   --- Sistema de Biblioteca: menú principal ---");
            System.out.println("1) Agregar libro");
            System.out.println("2) Registrar socio");
            System.out.println("3) Prestar libro");
            System.out.println("4) Devolver libro");
            System.out.println("5) Listar libros");
            System.out.println("6) Listar socios");
            System.out.println("7) Listar préstamos");
            System.out.println("8) Modificar libro");
            System.out.println("9) Modificar socio");
            System.out.println("10) Eliminar libro");
            System.out.println("11) Eliminar socio");
            System.out.println("0) Salir");
            System.out.print("Seleccione una opción: ");
            try {
                opcion = Byte.parseByte(leerTexto());
                if ((opcion < 0) || (opcion > 11)) throw new OpcionInvalidaException("La opción indicada no está entre las ofrecidas.\n");
                Controller.procesarSeleccionPrincipal(opcion);
            } catch (NumberFormatException e) {
                System.out.println("El formato del dato ingresado no es válido.\n");
            } catch (OpcionInvalidaException e) {
                System.out.println(e.getMessage());
            }
        } while(opcion != 0);
    }

    public static String leerTexto() throws IOException {
        String linea = entrada.readLine();
        if (linea == null) throw new IOException("Se cerró la entrada de datos.");
        return linea;
    }
}
