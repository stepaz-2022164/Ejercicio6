package model.devices;

import model.device.Device;
import model.interfaces.Measurable;
import model.interfaces.Recordable;

/**
 * Clase SoilSensor
 * Representa un sensor de suelo que puede medir y registrar datos
 * Implementa las interfaces Measurable y Recordable
 *
 * @author Sergio Eduardo Tepaz Vela - 25787
 * @version 1.0
 */
public class SoilSensor extends Device implements Measurable, Recordable {
    private double depth;
    private double soilMoisture;
    private double phLevel;
    private String nutrients;
    private String sector;
    private boolean isRecording;
    private String recordedData;

    /**
     * Constructor de SoilSensor
     * @param id Identificador único
     * @param name Nombre del sensor
     * @param manufacturer Fabricante
     * @param powerConsumption Consumo eléctrico
     * @param installationDate Fecha de instalación
     * @param status Estado operativo
     * @param depth Profundidad de medición en cm
     * @param soilMoisture Humedad del suelo
     * @param phLevel Nivel de pH
     * @param nutrients Niveles de nutrientes
     * @param sector Sector asignado
     */
    public SoilSensor(String id, String name, String manufacturer, double powerConsumption,
                      String installationDate, String status, double depth, double soilMoisture,
                      double phLevel, String nutrients, String sector) {
        super(id, name, manufacturer, powerConsumption, installationDate, status);
        this.depth = depth;
        this.soilMoisture = soilMoisture;
        this.phLevel = phLevel;
        this.nutrients = nutrients;
        this.sector = sector;
        this.isRecording = false;
        this.recordedData = "";
    }

    @Override
    public String getDeviceType() {
        return "Sensor de Suelo";
    }

    // Implementación de Measurable
    @Override
    public String takeMeasurement() {
        return String.format("Medición: Humedad=%.1f%%, pH=%.1f, Nutrientes=%s",
                soilMoisture, phLevel, nutrients);
    }

    @Override
    public String getLastMeasurement() {
        return takeMeasurement();
    }

    @Override
    public boolean calibrate() {
        return true;
    }

    // Implementación de Recordable
    @Override
    public boolean startRecording() {
        this.isRecording = true;
        this.recordedData = "Iniciando registro de datos del suelo...";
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

    // Getters específicos
    public double getDepth() {
        return depth;
    }

    public String getSector() {
        return sector;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(super.toString());
        sb.append("\n  Profundidad: ").append(String.format("%.1f cm", depth));
        sb.append("\n  Humedad del suelo: ").append(String.format("%.1f%%", soilMoisture));
        sb.append("\n  Nivel de pH: ").append(String.format("%.1f", phLevel));
        sb.append("\n  Nutrientes: ").append(nutrients);
        sb.append("\n  Sector: ").append(sector);
        return sb.toString();
    }
}
