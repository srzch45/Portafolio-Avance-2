import cr.ac.ucenfotec.ui.Menu;

public class Main {

    public static void main(String[] args) throws Exception {

        // Como la rutina menuPrincipal() de la clase Menu es una rutina estática,
        // se puede invocar directamente desde ella, sin necesidad de que haya un objeto como
        // intermediario.
        Menu.menuPrincipal();
    }
}
