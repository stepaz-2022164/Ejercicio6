package model.interfaces;

/**
 * Interface Measurable
 * Contrato para dispositivos que pueden realizar mediciones
 *
 * @author Sergio Eduardo Tepaz Vela - 25787
 * @version 1.0
 */
public interface Measurable {

    /**
     * Realiza una medición con el dispositivo
     * @return String con el resultado de la medición
     */
    String takeMeasurement();

    /**
     * Obtiene la última medición registrada
     * @return String con la última medición
     */
    String getLastMeasurement();

    /**
     * Calibra el dispositivo de medición
     * @return true si la calibración fue exitosa, false en caso contrario
     */
    boolean calibrate();
}
