package model.devices;

import model.device.Device;
import model.interfaces.Actionable;
import model.interfaces.Recordable;

/**
 * Clase IrrigationDrone
 * Representa un dron de riego que puede ejecutar acciones y registrar datos
 * Implementa las interfaces Actionable y Recordable
 *
 * @author Sergio Eduardo Tepaz Vela - 25787
 * @version 1.0
 */
public class IrrigationDrone extends Device implements Actionable, Recordable {
    private double waterCapacity;
    private int flightAutonomy;
    private double coverageArea;
    private double currentWaterLevel;
    private String gpsCoordinates;
    private String currentAction;
    private boolean isRecording;
    private String recordedData;

    /**
     * Constructor de IrrigationDrone
     * @param id Identificador único
     * @param name Nombre del dron
     * @param manufacturer Fabricante
     * @param powerConsumption Consumo eléctrico
     * @param installationDate Fecha de instalación
     * @param status Estado operativo
     * @param waterCapacity Capacidad de agua en litros
     * @param flightAutonomy Autonomía de vuelo en minutos
     * @param coverageArea Área de cobertura en hectáreas
     * @param currentWaterLevel Nivel actual de agua
     * @param gpsCoordinates Coordenadas GPS
     */
    public IrrigationDrone(String id, String name, String manufacturer, double powerConsumption,
                           String installationDate, String status, double waterCapacity,
                           int flightAutonomy, double coverageArea, double currentWaterLevel,
                           String gpsCoordinates) {
        super(id, name, manufacturer, powerConsumption, installationDate, status);
        this.waterCapacity = waterCapacity;
        this.flightAutonomy = flightAutonomy;
        this.coverageArea = coverageArea;
        this.currentWaterLevel = currentWaterLevel;
        this.gpsCoordinates = gpsCoordinates;
        this.currentAction = "En espera";
        this.isRecording = false;
        this.recordedData = "";
    }

    @Override
    public String getDeviceType() {
        return "Dron de Riego";
    }

    // Implementación de Actionable
    @Override
    public boolean executeAction(String action) {
        this.currentAction = action;
        return true;
    }

    @Override
    public boolean stopAction() {
        this.currentAction = "Detenido";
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
        this.recordedData = "Registrando datos de vuelo y riego...";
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
    public boolean refillWater(double liters) {
        if (liters > 0 && liters <= waterCapacity) {
            this.currentWaterLevel = liters;
            return true;
        }
        return false;
    }

    public double getWaterCapacity() {
        return waterCapacity;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(super.toString());
        sb.append("\n  Capacidad de agua: ").append(String.format("%.1f L", waterCapacity));
        sb.append("\n  Autonomía de vuelo: ").append(flightAutonomy).append(" min");
        sb.append("\n  Área de cobertura: ").append(String.format("%.1f ha", coverageArea));
        sb.append("\n  Nivel actual de agua: ").append(String.format("%.1f L", currentWaterLevel));
        sb.append("\n  Coordenadas GPS: ").append(gpsCoordinates);
        sb.append("\n  Acción actual: ").append(currentAction);
        return sb.toString();
    }
}
