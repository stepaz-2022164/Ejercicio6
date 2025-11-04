package controller;

import model.device.Device;
import model.devices.*;
import view.View;

import java.util.ArrayList;
import java.util.Collections;

/**
 * Clase Controller
 * Controla la lógica del negocio y coordina entre Vista y Modelo
 * Implementa el patrón MVC
 *
 * @author Sergio Eduardo Tepaz Vela - 25787
 * @version 1.0
 * @since 2025-11-03
 */
public class Controller {
    private ArrayList<Device> devices;
    private View view;

    /**
     * Constructor de Controller
     * Inicializa la lista de dispositivos y la vista
     * Ejecuta la carga inicial de dispositivos
     */
    public Controller() {
        this.devices = new ArrayList<>();
        this.view = new View();
        initializeDevices();
    }

    /**
     * Inicializa el catálogo con al menos 10 dispositivos de diferentes tipos
     * Carga inicial del sistema con datos predefinidos
     */
    private void initializeDevices() {
        // Sensores de Suelo (2)
        devices.add(new SoilSensor(
                "SS001", "SoilSense Pro", "AgriTech Solutions",
                15.5, "2024-01-15", "Activo",
                30.0, 65.5, 6.8, "N:45 P:30 K:25", "Sector A"
        ));

        devices.add(new SoilSensor(
                "SS002", "TerraMonitor X2", "FarmSense Inc",
                18.0, "2024-02-20", "Activo",
                45.0, 58.2, 7.2, "N:52 P:35 K:30", "Sector B"
        ));

        // Estaciones Meteorológicas (2)
        devices.add(new WeatherStation(
                "WS001", "WeatherMaster 3000", "MeteoSystems",
                45.0, "2023-11-10", "Activo",
                12.5, 28.5, 72.0, 1013.25, 15.5, "2025-11-03 08:30:00"
        ));

        devices.add(new WeatherStation(
                "WS002", "ClimaSensor Elite", "AgriClimate Corp",
                52.0, "2024-03-05", "Activo",
                15.0, 26.8, 68.5, 1012.80, 12.3, "2025-11-03 08:25:00"
        ));

        // Drones de Riego (2)
        devices.add(new IrrigationDrone(
                "ID001", "AquaDrone Pro", "SkyFarm Technologies",
                280.0, "2024-05-12", "Activo",
                50.0, 45, 2.5, 45.0, "14.6349° N, 90.5069° W"
        ));

        devices.add(new IrrigationDrone(
                "ID002", "HydroFlyer X", "DroneFarm Solutions",
                320.0, "2024-06-18", "Mantenimiento",
                60.0, 50, 3.0, 30.0, "14.6355° N, 90.5075° W"
        ));

        // Drones de Monitoreo (2)
        devices.add(new MonitoringDrone(
                "MD001", "VisionPro 4K", "AerialAgri Tech",
                250.0, "2024-04-22", "Activo",
                "4K UHD", 12, 40, 256, 1247
        ));

        devices.add(new MonitoringDrone(
                "MD002", "SpectraView Elite", "FarmVision Inc",
                290.0, "2024-07-10", "Activo",
                "6K", 18, 55, 512, 2156
        ));

        // Controladores de Válvulas (2)
        devices.add(new ValveController(
                "VC001", "FlowControl Master", "IrrigaTech",
                35.0, "2023-12-08", "Activo",
                "Solenoide", 150.0, 120.0, false, "Sector A"
        ));

        devices.add(new ValveController(
                "VC002", "SmartValve Pro", "HydroControl Systems",
                40.0, "2024-01-25", "Activo",
                "Eléctrica", 200.0, 150.0, true, "Sector C"
        ));

        // Drones Fumigadores (2)
        devices.add(new SprayingDrone(
                "SD001", "SprayMaster 5000", "AgroAir Solutions",
                350.0, "2024-08-14", "Activo",
                30.0, 6.5, 35, 25.0, 4.5
        ));

        devices.add(new SprayingDrone(
                "SD002", "PrecisionSpray X", "CropCare Drones",
                380.0, "2024-09-20", "Activo",
                40.0, 8.0, 42, 35.0, 5.0
        ));
    }

    /**
     * Lista todos los dispositivos del catálogo con sus características
     */
    public void listAllDevices() {
        view.displayDeviceList(devices);
    }

    /**
     * Busca un dispositivo por su ID
     * @param id Identificador único del dispositivo
     * @return Device encontrado o null si no existe
     */
    public Device searchDeviceById(String id) {
        for (Device device : devices) {
            if (device.getId().equalsIgnoreCase(id)) {
                return device;
            }
        }
        return null;
    }

    /**
     * Busca dispositivos por nombre (búsqueda parcial)
     * @param name Nombre o parte del nombre a buscar
     * @return Lista de dispositivos que coinciden con el criterio
     */
    public ArrayList<Device> searchDeviceByName(String name) {
        ArrayList<Device> results = new ArrayList<>();
        for (Device device : devices) {
            if (device.getName().toLowerCase().contains(name.toLowerCase())) {
                results.add(device);
            }
        }
        return results;
    }

    /**
     * Ordena el catálogo de dispositivos por consumo eléctrico
     * Utiliza la implementación de Comparable en Device
     */
    public void sortByPowerConsumption() {
        Collections.sort(devices);
        view.displayMessage("\n✓ Catálogo ordenado por consumo eléctrico (menor a mayor)");
    }

    /**
     * Agrega un nuevo dispositivo al catálogo
     * Permite al usuario seleccionar el tipo y capturar los datos
     */
    public void addNewDevice() {
        view.displayMessage("\n╔════════════════════════════════════════════════════════╗");
        view.displayMessage("║              AGREGAR NUEVO DISPOSITIVO                  ║");
        view.displayMessage("╚════════════════════════════════════════════════════════╝");

        int deviceType = view.getDeviceTypeMenu();

        // Datos comunes para todos los dispositivos
        String id = view.getStringInput("\nID del dispositivo: ");

        // Validar que el ID no exista
        if (searchDeviceById(id) != null) {
            view.displayError("Ya existe un dispositivo con ese ID");
            return;
        }

        String name = view.getStringInput("Nombre: ");
        String manufacturer = view.getStringInput("Fabricante: ");
        double powerConsumption = view.getDoubleInput("Consumo eléctrico (W): ");
        String installationDate = view.getStringInput("Fecha de instalación (YYYY-MM-DD): ");
        String status = view.getStringInput("Estado (Activo/Mantenimiento/Inactivo): ");

        Device newDevice = null;

        switch (deviceType) {
            case 1: // Sensor de Suelo
                double depth = view.getDoubleInput("Profundidad (cm): ");
                double soilMoisture = view.getDoubleInput("Humedad del suelo (%): ");
                double phLevel = view.getDoubleInput("Nivel de pH: ");
                String nutrients = view.getStringInput("Nutrientes (formato N:X P:Y K:Z): ");
                String sector = view.getStringInput("Sector: ");

                newDevice = new SoilSensor(id, name, manufacturer, powerConsumption,
                        installationDate, status, depth, soilMoisture, phLevel, nutrients, sector);
                break;

            case 2: // Estación Meteorológica
                double height = view.getDoubleInput("Altura de instalación (m): ");
                double temperature = view.getDoubleInput("Temperatura (°C): ");
                double humidity = view.getDoubleInput("Humedad (%): ");
                double pressure = view.getDoubleInput("Presión (hPa): ");
                double windSpeed = view.getDoubleInput("Velocidad del viento (km/h): ");
                String lastMeasurement = view.getStringInput("Última medición (timestamp): ");

                newDevice = new WeatherStation(id, name, manufacturer, powerConsumption,
                        installationDate, status, height, temperature, humidity, pressure,
                        windSpeed, lastMeasurement);
                break;

            case 3: // Dron de Riego
                double waterCapacity = view.getDoubleInput("Capacidad de agua (L): ");
                int flightAutonomy = view.getIntInput("Autonomía de vuelo (min): ");
                double coverageArea = view.getDoubleInput("Área de cobertura (ha): ");
                double currentWaterLevel = view.getDoubleInput("Nivel actual de agua (L): ");
                String gpsCoordinates = view.getStringInput("Coordenadas GPS: ");

                newDevice = new IrrigationDrone(id, name, manufacturer, powerConsumption,
                        installationDate, status, waterCapacity, flightAutonomy, coverageArea,
                        currentWaterLevel, gpsCoordinates);
                break;

            case 4: // Dron de Monitoreo
                String cameraResolution = view.getStringInput("Resolución de cámara: ");
                int spectralBands = view.getIntInput("Bandas espectrales: ");
                int monitoringAutonomy = view.getIntInput("Autonomía de vuelo (min): ");
                int storageCapacity = view.getIntInput("Capacidad de almacenamiento (GB): ");
                int lastImageCount = view.getIntInput("Cantidad de imágenes capturadas: ");

                newDevice = new MonitoringDrone(id, name, manufacturer, powerConsumption,
                        installationDate, status, cameraResolution, spectralBands,
                        monitoringAutonomy, storageCapacity, lastImageCount);
                break;

            case 5: // Controlador de Válvula
                String valveType = view.getStringInput("Tipo de válvula: ");
                double flowRate = view.getDoubleInput("Tasa de flujo (L/min): ");
                double maxPressure = view.getDoubleInput("Presión máxima (PSI): ");
                String isOpenStr = view.getStringInput("¿Está abierta? (si/no): ");
                boolean isOpen = isOpenStr.equalsIgnoreCase("si") || isOpenStr.equalsIgnoreCase("s");
                String sectorAssigned = view.getStringInput("Sector asignado: ");

                newDevice = new ValveController(id, name, manufacturer, powerConsumption,
                        installationDate, status, valveType, flowRate, maxPressure, isOpen,
                        sectorAssigned);
                break;

            case 6: // Dron Fumigador
                double tankCapacity = view.getDoubleInput("Capacidad del tanque (L): ");
                double sprayWidth = view.getDoubleInput("Ancho de aplicación (m): ");
                int sprayingAutonomy = view.getIntInput("Autonomía de vuelo (min): ");
                double currentLoad = view.getDoubleInput("Carga actual (L): ");
                double applicationRate = view.getDoubleInput("Tasa de aplicación (L/ha): ");

                newDevice = new SprayingDrone(id, name, manufacturer, powerConsumption,
                        installationDate, status, tankCapacity, sprayWidth, sprayingAutonomy,
                        currentLoad, applicationRate);
                break;

            default:
                view.displayError("Tipo de dispositivo no válido");
                return;
        }

        if (newDevice != null) {
            devices.add(newDevice);
            view.displayMessage("\n✓ Dispositivo agregado exitosamente al catálogo");
            view.displayDevice(newDevice);
        }
    }

    /**
     * Muestra el menú principal y gestiona las opciones del usuario
     * Ciclo principal de interacción con el sistema
     */
    public void showMenu() {
        boolean exit = false;

        while (!exit) {
            view.displayMenu();
            int option = view.getOption();

            switch (option) {
                case 1:
                    // Listar todos los dispositivos
                    listAllDevices();
                    break;

                case 2:
                    // Buscar por ID
                    String id = view.getStringInput("Ingrese el ID del dispositivo: ");
                    Device deviceById = searchDeviceById(id);
                    if (deviceById != null) {
                        view.displayDevice(deviceById);
                    } else {
                        view.displayError("No se encontró ningún dispositivo con ID: " + id);
                    }
                    break;

                case 3:
                    // Buscar por nombre
                    String name = view.getStringInput("Ingrese el nombre (o parte del nombre): ");
                    ArrayList<Device> devicesByName = searchDeviceByName(name);
                    if (!devicesByName.isEmpty()) {
                        view.displayDeviceList(devicesByName);
                    } else {
                        view.displayError("No se encontraron dispositivos con ese nombre");
                    }
                    break;

                case 4:
                    // Ordenar por consumo eléctrico
                    sortByPowerConsumption();
                    listAllDevices();
                    break;

                case 5:
                    // Agregar nuevo dispositivo
                    addNewDevice();
                    break;

                case 6:
                    // Salir
                    view.displayMessage("\n¡Gracias por usar el sistema de gestión agro-tecnológica!");
                    exit = true;
                    break;

                default:
                    view.displayError("Opción no válida. Intente nuevamente.");
            }
        }
    }
}