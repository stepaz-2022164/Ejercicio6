import controller.Controller;

/**
 * Clase Main
 * Punto de entrada del sistema de gestión de dispositivos agro-tecnológicos
 *
 * @author Sergio Eduardo Tepaz Vela - 25787
 * @version 1.0
 */
public class Main {
    private Controller controller;

    /**
     * Constructor de Main
     * Inicializa el controlador del sistema
     */
    public Main() {
        this.controller = new Controller();
    }

    /**
     * Metodo principal que inicia la ejecución del programa
     * @param args Argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        Main main = new Main();
        main.controller.showMenu();
    }
}