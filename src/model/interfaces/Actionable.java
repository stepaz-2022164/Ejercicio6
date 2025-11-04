package model.interfaces;

/**
 * Interface Actionable
 * Contrato para dispositivos que pueden ejecutar acciones
 *
 * @author Sergio Eduardo Tepaz Vela - 25787
 * @version 1.0
 */
public interface Actionable {

    /**
     * Ejecuta una acción específica en el dispositivo
     * @param action Nombre de la acción a ejecutar
     * @return true si la acción se ejecutó correctamente, false en caso contrario
     */
    boolean executeAction(String action);

    /**
     * Detiene la acción actual del dispositivo
     * @return true si se detuvo correctamente, false en caso contrario
     */
    boolean stopAction();

    /**
     * Obtiene el estado actual de la acción
     * @return String con el estado de la acción
     */
    String getActionStatus();
}
