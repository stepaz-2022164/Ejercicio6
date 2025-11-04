package model.interfaces;

/**
 * Interface Recordable
 * Contrato para dispositivos que pueden registrar datos
 *
 * @author Sergio Eduardo Tepaz Vela - 25787
 * @version 1.0
 */
public interface Recordable {

    /**
     * Inicia el registro de datos del dispositivo
     * @return true si el registro inició correctamente, false en caso contrario
     */
    boolean startRecording();

    /**
     * Detiene el registro de datos del dispositivo
     * @return true si el registro se detuvo correctamente, false en caso contrario
     */
    boolean stopRecording();

    /**
     * Obtiene los datos registrados por el dispositivo
     * @return String con los datos registrados
     */
    String getRecordedData();

    /**
     * Limpia los registros almacenados en el dispositivo
     * @return true si se limpiaron correctamente, false en caso contrario
     */
    boolean clearRecords();
}
