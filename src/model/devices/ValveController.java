package model.devices;

import model.device.Device;
import model.interfaces.Actionable;

/**
 * Clase ValveController
 * Representa un controlador de válvulas que puede ejecutar acciones
 * Implementa la interfaz Actionable
 *
 * @author Sergio Eduardo Tepaz Vela - 25787
 * @version 1.0
 */
public class ValveController extends Device implements Actionable {
    private String valveType;
    private double flowRate;
    private double maxPressure;
    private boolean isOpen;
    private String sectorAssigned;
    private String currentAction;

    /**
     * Constructor de ValveController
     * @param id Identificador único
     * @param name Nombre del controlador
     * @param manufacturer Fabricante
     * @param powerConsumption Consumo eléctrico
     * @param installationDate Fecha de instalación
     * @param status Estado operativo
     * @param valveType Tipo de válvula
     * @param flowRate Tasa de flujo en L/min
     * @param maxPressure Presión máxima en PSI
     * @param isOpen Estado de la válvula
     * @param sectorAssigned Sector asignado
     */
    public ValveController(String id, String name, String manufacturer, double powerConsumption,
                           String installationDate, String status, String valveType,
                           double flowRate, double maxPressure, boolean isOpen,
                           String sectorAssigned) {
        super(id, name, manufacturer, powerConsumption, installationDate, status);
        this.valveType = valveType;
        this.flowRate = flowRate;
        this.maxPressure = maxPressure;
        this.isOpen = isOpen;
        this.sectorAssigned = sectorAssigned;
        this.currentAction = isOpen ? "Válvula abierta" : "Válvula cerrada";
    }

    @Override
    public String getDeviceType() {
        return "Controlador de Válvula";
    }

    // Implementación de Actionable
    @Override
    public boolean executeAction(String action) {
        if (action.equalsIgnoreCase("abrir")) {
            this.isOpen = true;
            this.currentAction = "Válvula abierta";
            return true;
        } else if (action.equalsIgnoreCase("cerrar")) {
            this.isOpen = false;
            this.currentAction = "Válvula cerrada";
            return true;
        }
        return false;
    }

    @Override
    public boolean stopAction() {
        this.isOpen = false;
        this.currentAction = "Válvula cerrada (detenida)";
        return true;
    }

    @Override
    public String getActionStatus() {
        return currentAction;
    }

    // Métodos específicos
    public boolean isValveOpen() {
        return isOpen;
    }

    public double getFlowRate() {
        return flowRate;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(super.toString());
        sb.append("\n  Tipo de válvula: ").append(valveType);
        sb.append("\n  Tasa de flujo: ").append(String.format("%.1f L/min", flowRate));
        sb.append("\n  Presión máxima: ").append(String.format("%.1f PSI", maxPressure));
        sb.append("\n  Estado: ").append(isOpen ? "Abierta" : "Cerrada");
        sb.append("\n  Sector asignado: ").append(sectorAssigned);
        sb.append("\n  Acción actual: ").append(currentAction);
        return sb.toString();
    }
}
