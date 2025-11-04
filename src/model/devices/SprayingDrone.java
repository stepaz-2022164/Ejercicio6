package model.devices;

import model.device.Device;
import model.interfaces.Actionable;
import model.interfaces.Recordable;

/**
 * Clase SprayingDrone
 * Representa un dron fumigador que puede ejecutar acciones y registrar datos
 * Implementa las interfaces Actionable y Recordable
 *
 * @author Sergio Eduardo Tepaz Vela - 25787
 * @version 1.0
 */
public class SprayingDrone extends Device implements Actionable, Recordable {
    private double tankCapacity;
    private double sprayWidth;
    private int flightAutonomy;
    private double currentLoad;
    private double applicationRate;
    private String currentAction;
    private boolean isRecording;
    private String recordedData;

    /**
     * Constructor de SprayingDrone
     * @param id Identificador único
     * @param name Nombre del dron
     * @param manufacturer Fabricante
     * @param powerConsumption Consumo eléctrico
     * @param installationDate Fecha de instalación
     * @param status Estado operativo
     * @param tankCapacity Capacidad del tanque en litros
     * @param sprayWidth Ancho de aplicación en metros
     * @param flightAutonomy Autonomía de vuelo en minutos
     * @param currentLoad Carga actual del tanque
     * @param applicationRate Tasa de aplicación en L/ha
     */
    public SprayingDrone(String id, String name, String manufacturer, double powerConsumption,
                         String installationDate, String status, double tankCapacity,
                         double sprayWidth, int flightAutonomy, double currentLoad,
                         double applicationRate) {
        super(id, name, manufacturer, powerConsumption, installationDate, status);
        this.tankCapacity = tankCapacity;
        this.sprayWidth = sprayWidth;
        this.flightAutonomy = flightAutonomy;
        this.currentLoad = currentLoad;
        this.applicationRate = applicationRate;
        this.currentAction = "En espera";
        this.isRecording = false;
        this.recordedData = "";
    }

    @Override
    public String getDeviceType() {
        return "Dron Fumigador";
    }

    // Implementación de Actionable
    @Override
    public boolean executeAction(String action) {
        this.currentAction = action;
        return true;
    }

    @Override
    public boolean stopAction() {
        this.currentAction = "Aplicación detenida";
        return true;
    }

    @Override
    public String getActionStatus() {
        return currentAction;
    }

    // Implementación de Recordable
    @Override
    public boolean startRecording() {
        this.isRecording = true;
        this.recordedData = "Registrando datos de aplicación...";
        return true;
    }

    @Override
    public boolean stopRecording() {
        this.isRecording = false;
        return true;
    }

    @Override
    public String getRecordedData() {
        return recordedData;
    }

    @Override
    public boolean clearRecords() {
        this.recordedData = "";
        return true;
    }

    // Métodos específicos
    public boolean refillTank(double liters) {
        if (liters > 0 && liters <= tankCapacity) {
            this.currentLoad = liters;
            return true;
        }
        return false;
    }

    public double getTankCapacity() {
        return tankCapacity;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(super.toString());
        sb.append("\n  Capacidad del tanque: ").append(String.format("%.1f L", tankCapacity));
        sb.append("\n  Ancho de aplicación: ").append(String.format("%.1f m", sprayWidth));
        sb.append("\n  Autonomía de vuelo: ").append(flightAutonomy).append(" min");
        sb.append("\n  Carga actual: ").append(String.format("%.1f L", currentLoad));
        sb.append("\n  Tasa de aplicación: ").append(String.format("%.1f L/ha", applicationRate));
        sb.append("\n  Acción actual: ").append(currentAction);
        return sb.toString();
    }
}
