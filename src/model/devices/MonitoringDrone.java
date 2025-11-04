package model.devices;

import model.device.Device;
import model.interfaces.Recordable;

/**
 * Clase MonitoringDrone
 * Representa un dron de monitoreo que puede registrar imágenes
 * Implementa la interfaz Recordable
 *
 * @author Sergio Eduardo Tepaz Vela - 25787
 * @version 1.0
 */
public class MonitoringDrone extends Device implements Recordable {
    private String cameraResolution;
    private int spectralBands;
    private int flightAutonomy;
    private int storageCapacity;
    private int lastImageCount;
    private boolean isRecording;
    private String recordedData;

    /**
     * Constructor de MonitoringDrone
     * @param id Identificador único
     * @param name Nombre del dron
     * @param manufacturer Fabricante
     * @param powerConsumption Consumo eléctrico
     * @param installationDate Fecha de instalación
     * @param status Estado operativo
     * @param cameraResolution Resolución de cámara
     * @param spectralBands Número de bandas espectrales
     * @param flightAutonomy Autonomía de vuelo en minutos
     * @param storageCapacity Capacidad de almacenamiento en GB
     * @param lastImageCount Cantidad de imágenes capturadas
     */
    public MonitoringDrone(String id, String name, String manufacturer, double powerConsumption,
                           String installationDate, String status, String cameraResolution,
                           int spectralBands, int flightAutonomy, int storageCapacity,
                           int lastImageCount) {
        super(id, name, manufacturer, powerConsumption, installationDate, status);
        this.cameraResolution = cameraResolution;
        this.spectralBands = spectralBands;
        this.flightAutonomy = flightAutonomy;
        this.storageCapacity = storageCapacity;
        this.lastImageCount = lastImageCount;
        this.isRecording = false;
        this.recordedData = "";
    }

    @Override
    public String getDeviceType() {
        return "Dron de Monitoreo";
    }

    // Implementación de Recordable
    @Override
    public boolean startRecording() {
        this.isRecording = true;
        this.recordedData = "Capturando imágenes multiespectrales...";
        return true;
    }

    @Override
    public boolean stopRecording() {
        this.isRecording = false;
        return true;
    }

    @Override
    public String getRecordedData() {
        return recordedData + String.format(" (Total imágenes: %d)", lastImageCount);
    }

    @Override
    public boolean clearRecords() {
        this.recordedData = "";
        this.lastImageCount = 0;
        return true;
    }

    // Getters específicos
    public String getCameraResolution() {
        return cameraResolution;
    }

    public int getSpectralBands() {
        return spectralBands;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(super.toString());
        sb.append("\n  Resolución de cámara: ").append(cameraResolution);
        sb.append("\n  Bandas espectrales: ").append(spectralBands);
        sb.append("\n  Autonomía de vuelo: ").append(flightAutonomy).append(" min");
        sb.append("\n  Capacidad de almacenamiento: ").append(storageCapacity).append(" GB");
        sb.append("\n  Imágenes capturadas: ").append(lastImageCount);
        return sb.toString();
    }
}
