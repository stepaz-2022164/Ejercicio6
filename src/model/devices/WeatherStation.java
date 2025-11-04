package model.devices;

import model.device.Device;
import model.interfaces.Measurable;
import model.interfaces.Recordable;

/**
 * Clase WeatherStation
 * Representa una estación meteorológica que puede medir y registrar datos climáticos
 * Implementa las interfaces Measurable y Recordable
 *
 * @author Sergio Eduardo Tepaz Vela - 25787
 * @version 1.0
 */
public class WeatherStation extends Device implements Measurable, Recordable {
    private double height;
    private double temperature;
    private double humidity;
    private double pressure;
    private double windSpeed;
    private String lastMeasurement;
    private boolean isRecording;
    private String recordedData;

    /**
     * Constructor de WeatherStation
     * @param id Identificador único
     * @param name Nombre de la estación
     * @param manufacturer Fabricante
     * @param powerConsumption Consumo eléctrico
     * @param installationDate Fecha de instalación
     * @param status Estado operativo
     * @param height Altura de instalación
     * @param temperature Temperatura medida
     * @param humidity Humedad relativa
     * @param pressure Presión atmosférica
     * @param windSpeed Velocidad del viento
     * @param lastMeasurement Timestamp de última medición
     */
    public WeatherStation(String id, String name, String manufacturer, double powerConsumption,
                          String installationDate, String status, double height, double temperature,
                          double humidity, double pressure, double windSpeed, String lastMeasurement) {
        super(id, name, manufacturer, powerConsumption, installationDate, status);
        this.height = height;
        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;
        this.windSpeed = windSpeed;
        this.lastMeasurement = lastMeasurement;
        this.isRecording = false;
        this.recordedData = "";
    }

    @Override
    public String getDeviceType() {
        return "Estación Meteorológica";
    }

    // Implementación de Measurable
    @Override
    public String takeMeasurement() {
        return String.format("Temp=%.1f°C, Humedad=%.1f%%, Presión=%.2f hPa, Viento=%.1f km/h",
                temperature, humidity, pressure, windSpeed);
    }

    @Override
    public String getLastMeasurement() {
        return lastMeasurement + " - " + takeMeasurement();
    }

    @Override
    public boolean calibrate() {
        return true;
    }

    // Implementación de Recordable
    @Override
    public boolean startRecording() {
        this.isRecording = true;
        this.recordedData = "Iniciando registro meteorológico...";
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

    // Getter específico
    public double getHeight() {
        return height;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(super.toString());
        sb.append("\n  Altura de instalación: ").append(String.format("%.1f m", height));
        sb.append("\n  Temperatura: ").append(String.format("%.1f °C", temperature));
        sb.append("\n  Humedad: ").append(String.format("%.1f%%", humidity));
        sb.append("\n  Presión: ").append(String.format("%.2f hPa", pressure));
        sb.append("\n  Velocidad del viento: ").append(String.format("%.1f km/h", windSpeed));
        sb.append("\n  Última medición: ").append(lastMeasurement);
        return sb.toString();
    }
}
