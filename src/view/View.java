package view;

import model.device.Device;
import model.interfaces.Actionable;
import model.interfaces.Measurable;
import model.interfaces.Recordable;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.InputMismatchException;

/**
 * Clase View
 * Gestiona toda la interfaz de usuario y la interacción con el usuario
 * Parte de la implementación del patrón MVC
 *
 * @author Sergio Eduardo Tepaz Vela - 25787
 * @version 1.0
 * @since 2025-11-03
 */
public class View {
    private Scanner scanner;

    /**
     * Constructor de View
     * Inicializa el scanner para capturar entrada del usuario
     */
    public View() {
        this.scanner = new Scanner(System.in);
    }

    /**
     * Muestra el menú principal del sistema
     */
    public void displayMenu() {
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║   SISTEMA DE GESTIÓN DE DISPOSITIVOS AGRO-TECNOLÓGICOS ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        System.out.println("\n  [1] Listar todos los dispositivos");
        System.out.println("  [2] Buscar dispositivo por ID");
        System.out.println("  [3] Buscar dispositivo por nombre");
        System.out.println("  [4] Ordenar por consumo eléctrico");
        System.out.println("  [5] Agregar nuevo dispositivo");
        System.out.println("  [6] Salir");
        System.out.print("\n  → Seleccione una opción: ");
    }

    /**
     * Muestra el menú de tipos de dispositivos
     * @return Tipo de dispositivo seleccionado
     */
    public int getDeviceTypeMenu() {
        System.out.println("\n┌─ TIPOS DE DISPOSITIVOS ───────────────────────────────┐");
        System.out.println("  [1] Sensor de Suelo");
        System.out.println("  [2] Estación Meteorológica");
        System.out.println("  [3] Dron de Riego");
        System.out.println("  [4] Dron de Monitoreo");
        System.out.println("  [5] Controlador de Válvula");
        System.out.println("  [6] Dron Fumigador");
        System.out.println("└───────────────────────────────────────────────────────┘");
        System.out.print("\n  → Seleccione el tipo: ");

        try {
            int type = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer
            return type;
        } catch (InputMismatchException e) {
            scanner.nextLine(); // Limpiar buffer
            return -1;
        }
    }

    /**
     * Captura la opción seleccionada por el usuario
     * @return Número de opción seleccionada
     */
    public int getOption() {
        try {
            int option = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer
            return option;
        } catch (InputMismatchException e) {
            scanner.nextLine(); // Limpiar buffer en caso de error
            return -1;
        }
    }

    /**
     * Captura un valor entero del usuario
     * @param prompt Mensaje que se muestra al usuario
     * @return Valor entero ingresado
     */
    public int getIntInput(String prompt) {
        System.out.print(prompt);
        try {
            int value = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer
            return value;
        } catch (InputMismatchException e) {
            scanner.nextLine(); // Limpiar buffer
            displayError("Valor no válido, intente nuevamente");
            return getIntInput(prompt);
        }
    }

    /**
     * Captura un valor double del usuario
     * @param prompt Mensaje que se muestra al usuario
     * @return Valor double ingresado
     */
    public double getDoubleInput(String prompt) {
        System.out.print(prompt);
        try {
            double value = scanner.nextDouble();
            scanner.nextLine(); // Limpiar buffer
            return value;
        } catch (InputMismatchException e) {
            scanner.nextLine(); // Limpiar buffer
            displayError("Valor no válido, intente nuevamente");
            return getDoubleInput(prompt);
        }
    }

    /**
     * Muestra una lista de dispositivos con formato tabular
     * @param devices Lista de dispositivos a mostrar
     */
    public void displayDeviceList(ArrayList<Device> devices) {
        System.out.println("\n═══════════════════════════════════════════════════════════════════════════════════════");
        System.out.println("                            CATÁLOGO DE DISPOSITIVOS");
        System.out.println("═══════════════════════════════════════════════════════════════════════════════════════");

        if (devices.isEmpty()) {
            System.out.println("\n  ⚠ No hay dispositivos en el catálogo");
            return;
        }

        System.out.printf("%-10s %-25s %-22s %-12s %-15s%n",
                "ID", "NOMBRE", "TIPO", "CONSUMO", "ESTADO");
        System.out.println("───────────────────────────────────────────────────────────────────────────────────────");

        for (Device device : devices) {
            System.out.printf("%-10s %-25s %-22s %8.2f W   %-15s%n",
                    device.getId(),
                    device.getName(),
                    device.getDeviceType(),
                    device.getPowerConsumption(),
                    device.getStatus()
            );
        }

        System.out.println("═══════════════════════════════════════════════════════════════════════════════════════");
        System.out.println("Total de dispositivos: " + devices.size());
    }

    /**
     * Muestra la información detallada de un dispositivo
     * @param device Dispositivo a mostrar
     */
    public void displayDevice(Device device) {
        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║              INFORMACIÓN DETALLADA DEL DISPOSITIVO              ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝");
        System.out.println(device.toString());

        // Mostrar capacidades del dispositivo
        System.out.println("\n┌─ CAPACIDADES ─────────────────────────────────────────┐");

        if (device instanceof Measurable) {
            System.out.println("  ✓ Medible: Puede realizar mediciones");
        }

        if (device instanceof Actionable) {
            System.out.println("  ✓ Accionable: Puede ejecutar acciones");
        }

        if (device instanceof Recordable) {
            System.out.println("  ✓ Registrable: Puede registrar datos");
        }

        System.out.println("└───────────────────────────────────────────────────────┘");
    }

    /**
     * Muestra un mensaje al usuario
     * @param message Mensaje a mostrar
     */
    public void displayMessage(String message) {
        System.out.println(message);
    }

    /**
     * Captura una entrada de texto del usuario
     * @param prompt Mensaje que se muestra al usuario
     * @return Texto ingresado por el usuario
     */
    public String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    /**
     * Muestra un mensaje de error
     * @param error Mensaje de error a mostrar
     */
    public void displayError(String error) {
        System.out.println("\n  ✗ ERROR: " + error);
    }
}