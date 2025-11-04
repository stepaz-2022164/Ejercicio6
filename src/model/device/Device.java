package model.device;

/**
 * Clase abstracta Device
 * Representa un dispositivo agro-tecnológico genérico
 * Clase base para todos los tipos de dispositivos del sistema
 *
 * @author Sergio Eduardo Tepaz Vela - 25787
 * @version 1.0
 */
public abstract class Device implements Comparable<Device> {
    protected String id;
    protected String name;
    protected String manufacturer;
    protected double powerConsumption;
    protected String installationDate;
    protected String status;

    /**
     * Constructor de Device
     * @param id Identificador único del dispositivo
     * @param name Nombre del dispositivo
     * @param manufacturer Fabricante del dispositivo
     * @param powerConsumption Consumo eléctrico en watts
     * @param installationDate Fecha de instalación
     * @param status Estado operativo del dispositivo
     */
    public Device(String id, String name, String manufacturer, double powerConsumption,
                  String installationDate, String status) {
        this.id = id;
        this.name = name;
        this.manufacturer = manufacturer;
        this.powerConsumption = powerConsumption;
        this.installationDate = installationDate;
        this.status = status;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public double getPowerConsumption() {
        return powerConsumption;
    }

    public String getInstallationDate() {
        return installationDate;
    }

    public String getStatus() {
        return status;
    }

    // Setters
    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * Metodo abstracto que debe ser implementado por las clases hijas
     * @return Tipo específico del dispositivo
     */
    public abstract String getDeviceType();

    /**
     * Compara dispositivos por consumo eléctrico
     * Implementación de Comparable para ordenamiento
     * @param other Dispositivo a comparar
     * @return Negativo si es menor, 0 si es igual, positivo si es mayor
     */
    @Override
    public int compareTo(Device other) {
        return Double.compare(this.powerConsumption, other.powerConsumption);
    }

    /**
     * Representación en texto del dispositivo
     * @return String con información básica del dispositivo
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n  ID: ").append(id);
        sb.append("\n  Nombre: ").append(name);
        sb.append("\n  Tipo: ").append(getDeviceType());
        sb.append("\n  Fabricante: ").append(manufacturer);
        sb.append("\n  Consumo eléctrico: ").append(String.format("%.2f W", powerConsumption));
        sb.append("\n  Fecha de instalación: ").append(installationDate);
        sb.append("\n  Estado: ").append(status);
        return sb.toString();
    }

    /**
     * Compara dos dispositivos por igualdad basándose en el ID
     * @param obj Objeto a comparar
     * @return true si los IDs son iguales, false en caso contrario
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Device device = (Device) obj;
        return id.equals(device.id);
    }

    /**
     * Genera código hash basado en el ID
     * @return Hash del dispositivo
     */
    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
