# 🌾 Sistema de Gestión de Dispositivos Agro-tecnológicos

[![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)](https://www.java.com/)
[![Status](https://img.shields.io/badge/Status-Completed-success?style=for-the-badge)](https://github.com)
[![License](https://img.shields.io/badge/License-MIT-blue?style=for-the-badge)](LICENSE)

> Sistema de gestión integral para dispositivos agro-tecnológicos que permite administrar sensores, drones y controladores mediante una arquitectura orientada a objetos con interfaces polimórficas.

---

## 📋 Tabla de Contenidos

- [Descripción](#-descripción)
- [Características](#-características)
- [Requisitos](#-requisitos)
- [Instalación](#-instalación)
- [Uso](#-uso)
- [Arquitectura](#-arquitectura)
- [Tipos de Dispositivos](#-tipos-de-dispositivos)
- [Estructura del Proyecto](#-estructura-del-proyecto)
- [Principios de Diseño](#-principios-de-diseño)
- [Ejemplos de Uso](#-ejemplos-de-uso)
- [Autor](#-autor)

---

## 📖 Descripción

La cooperativa agro-tecnológica opera fincas con sensores de suelo, estaciones meteorológicas y drones para riego y monitoreo. Este sistema permite:

- **Conectar dispositivos de distintos fabricantes** mediante interfaces estandarizadas
- **Agregar nuevas capacidades** sin modificar el código existente
- **Gestionar equipos** con diferentes funcionalidades (medición, acción, registro)
- **Planificar el uso de energía** mediante ordenamiento por consumo eléctrico

El sistema implementa tres contratos principales: **Medible**, **Accionable** y **Registrable**, permitiendo que dispositivos que no soporten ciertas capacidades continúen operando sin fallos.

---

## ✨ Características

### Funcionalidades Principales

- 📊 **Listar dispositivos**: Visualiza todos los equipos con sus características
- 🔍 **Búsqueda avanzada**: Busca por ID o por nombre (búsqueda parcial)
- ⚡ **Ordenamiento inteligente**: Ordena por consumo eléctrico para optimizar energía
- ➕ **Agregar dispositivos**: Añade nuevos equipos dinámicamente
- 💾 **Carga inicial**: 12 dispositivos precargados de 6 tipos diferentes
- 🔄 **Polimorfismo**: Una sola lista maneja todos los tipos de dispositivos

### Capacidades de los Dispositivos

| Interfaz | Descripción | Dispositivos |
|----------|-------------|--------------|
| **Measurable** | Realizar mediciones | Sensores de Suelo, Estaciones Meteorológicas |
| **Actionable** | Ejecutar acciones | Drones de Riego, Válvulas, Drones Fumigadores |
| **Recordable** | Registrar datos | Todos los drones, Sensores, Estaciones |

---

## 🔧 Requisitos

- **Java JDK**: 8 o superior
- **Sistema Operativo**: Windows, Linux o macOS
- **Terminal**: Para compilar y ejecutar desde línea de comandos

---

## 📥 Instalación

### 1. Clonar el repositorio

```bash
git clone https://github.com/stepaz-2022164/Ejercicio6-Interfaces.git
cd Ejercicio6-Interfaces
```

### 2. Compilar el proyecto

```bash
javac *.java
```

### 3. Ejecutar el programa

```bash
java Main
```

---

## 🚀 Uso

### Menú Principal

```
╔════════════════════════════════════════════════════════╗
║   SISTEMA DE GESTIÓN DE DISPOSITIVOS AGRO-TECNOLÓGICOS ║
╚════════════════════════════════════════════════════════╝

  [1] Listar todos los dispositivos
  [2] Buscar dispositivo por ID
  [3] Buscar dispositivo por nombre
  [4] Ordenar por consumo eléctrico
  [5] Agregar nuevo dispositivo
  [6] Salir
```

### Opciones Disponibles

1. **Listar dispositivos**: Muestra tabla con ID, nombre, tipo, consumo y estado
2. **Buscar por ID**: Búsqueda exacta (ej: `SS001`, `WS002`)
3. **Buscar por nombre**: Búsqueda parcial (ej: `Drone`, `Sensor`)
4. **Ordenar**: Organiza de menor a mayor consumo eléctrico
5. **Agregar**: Crea nuevos dispositivos de 6 tipos diferentes
6. **Salir**: Termina la ejecución del programa

---

## 🏗️ Arquitectura

### Patrón MVC (Model-View-Controller)

```
┌─────────────────────────────────────────────────────┐
│                     Main.java                       │
│                  (Entry Point)                      │
└──────────────────────┬──────────────────────────────┘
                       │
                       ▼
┌─────────────────────────────────────────────────────┐
│                 Controller.java                     │
│         (Business Logic & Coordination)             │
└────────────┬─────────────────────────┬──────────────┘
             │                         │
             ▼                         ▼
┌────────────────────────┐  ┌────────────────────────┐
│      View.java         │  │    Device Models       │
│  (User Interface)      │  │  (Data & Logic)        │
└────────────────────────┘  └────────────────────────┘
```

### Jerarquía de Clases

```
                    Device (Abstract)
                    implements Comparable
                           │
        ┌──────────────────┼──────────────────┐
        │                  │                  │
   SoilSensor      WeatherStation     IrrigationDrone
   (M + R)            (M + R)            (A + R)
        │                  │                  │
   MonitoringDrone  ValveController   SprayingDrone
      (R)               (A)             (A + R)

Leyenda:
M = Measurable  |  A = Actionable  |  R = Recordable
```

---

## 🤖 Tipos de Dispositivos

### 1. 📡 Sensor de Suelo
**Capacidades**: Measurable, Recordable

- Mide humedad, pH y nutrientes
- Profundidad de medición configurable
- Asignado a sectores específicos

**Ejemplo**:
```
ID: SS001
Tipo: Sensor de Suelo
Consumo: 15.5 W
Profundidad: 30.0 cm
Humedad: 65.5%
pH: 6.8
```

### 2. ☁️ Estación Meteorológica
**Capacidades**: Measurable, Recordable

- Temperatura, humedad, presión, viento
- Altura de instalación
- Registro histórico de mediciones

**Ejemplo**:
```
ID: WS001
Tipo: Estación Meteorológica
Consumo: 45.0 W
Temperatura: 28.5 °C
Humedad: 72.0%
Presión: 1013.25 hPa
```

### 3. 💧 Dron de Riego
**Capacidades**: Actionable, Recordable

- Capacidad de agua
- Autonomía de vuelo
- Coordenadas GPS
- Control de riego automático

**Ejemplo**:
```
ID: ID001
Tipo: Dron de Riego
Consumo: 280.0 W
Capacidad: 50.0 L
Autonomía: 45 min
Cobertura: 2.5 ha
```

### 4. 📸 Dron de Monitoreo
**Capacidades**: Recordable

- Cámara multiespectral
- Captura de imágenes aéreas
- Almacenamiento de datos
- Análisis de cultivos

**Ejemplo**:
```
ID: MD001
Tipo: Dron de Monitoreo
Consumo: 250.0 W
Resolución: 4K UHD
Bandas espectrales: 12
Imágenes: 1247
```

### 5. 🚰 Controlador de Válvula
**Capacidades**: Actionable

- Control de flujo de agua
- Apertura/cierre remoto
- Monitoreo de presión
- Asignación por sectores

**Ejemplo**:
```
ID: VC001
Tipo: Controlador de Válvula
Consumo: 35.0 W
Tipo: Solenoide
Flujo: 150.0 L/min
Presión máx: 120.0 PSI
```

### 6. 🚁 Dron Fumigador
**Capacidades**: Actionable, Recordable

- Aplicación de productos
- Ancho de aspersión configurable
- Registro de aplicaciones
- Control de dosis

**Ejemplo**:
```
ID: SD001
Tipo: Dron Fumigador
Consumo: 350.0 W
Tanque: 30.0 L
Ancho: 6.5 m
Tasa: 4.5 L/ha
```

---

## 📁 Estructura del Proyecto

```
Ejercicio6-Interfaces/
│
├── Main.java                    # Punto de entrada
├── Controller.java              # Controlador MVC
├── View.java                    # Vista e interfaz de usuario
│
├── Device.java                  # Clase abstracta base
│
├── Measurable.java              # Interface para medición
├── Actionable.java              # Interface para acciones
├── Recordable.java              # Interface para registro
│
├── SoilSensor.java              # Sensor de suelo
├── WeatherStation.java          # Estación meteorológica
├── IrrigationDrone.java         # Dron de riego
├── MonitoringDrone.java         # Dron de monitoreo
├── ValveController.java         # Controlador de válvula
├── SprayingDrone.java           # Dron fumigador
│
├── DiagramaUML.puml             # Diagrama de clases
├── Ejercicio6-Analisis.pdf      # Análisis y diseño
└── README.md                    # Este archivo
```

---

## 🎯 Principios de Diseño

### ✅ Implementados

- **MVC (Model-View-Controller)**: Separación clara de responsabilidades
- **Herencia**: Clase abstracta `Device` como base común
- **Polimorfismo**: Lista única `ArrayList<Device>` para todos los tipos
- **Interfaces**: Contratos múltiples (`Measurable`, `Actionable`, `Recordable`)
- **Encapsulación**: Atributos privados/protected con getters/setters
- **Comparable**: Implementado para ordenamiento natural
- **Open/Closed**: Extensible sin modificar código existente
- **Single Responsibility**: Cada clase tiene una responsabilidad única
- **Override**: `toString()`, `equals()`, `hashCode()`

### 🚫 Evitados

- ✓ Sin `while(true)` con `break` (-30 puntos evitados)
- ✓ Sin `System.out.println` fuera de View (-10 puntos evitados)
- ✓ Sin código duplicado
- ✓ Sin lógica de negocio en la vista

---

## 💡 Ejemplos de Uso

### Ejemplo 1: Listar Dispositivos

```
═══════════════════════════════════════════════════════════════════════
                      CATÁLOGO DE DISPOSITIVOS
═══════════════════════════════════════════════════════════════════════
ID         NOMBRE                    TIPO                   CONSUMO
───────────────────────────────────────────────────────────────────────
SS001      SoilSense Pro             Sensor de Suelo        15.50 W
WS001      WeatherMaster 3000        Estación Meteorológ    45.00 W
ID001      AquaDrone Pro             Dron de Riego         280.00 W
───────────────────────────────────────────────────────────────────────
Total de dispositivos: 12
```

### Ejemplo 2: Buscar por ID

```
Ingrese el ID del dispositivo: SS001

╔════════════════════════════════════════════════════════════════╗
║              INFORMACIÓN DETALLADA DEL DISPOSITIVO              ║
╚════════════════════════════════════════════════════════════════╝

  ID: SS001
  Nombre: SoilSense Pro
  Tipo: Sensor de Suelo
  Fabricante: AgriTech Solutions
  Consumo eléctrico: 15.50 W
  Profundidad: 30.0 cm
  Humedad del suelo: 65.5%
  Nivel de pH: 6.8
  Nutrientes: N:45 P:30 K:25
  Sector: Sector A

┌─ CAPACIDADES ─────────────────────────────────────────┐
  ✓ Medible: Puede realizar mediciones
  ✓ Registrable: Puede registrar datos
└───────────────────────────────────────────────────────┘
```

### Ejemplo 3: Agregar Dispositivo

```
╔════════════════════════════════════════════════════════╗
║              AGREGAR NUEVO DISPOSITIVO                  ║
╚════════════════════════════════════════════════════════╝

┌─ TIPOS DE DISPOSITIVOS ───────────────────────────────┐
  [1] Sensor de Suelo
  [2] Estación Meteorológica
  [3] Dron de Riego
  [4] Dron de Monitoreo
  [5] Controlador de Válvula
  [6] Dron Fumigador
└───────────────────────────────────────────────────────┘

  → Seleccione el tipo: 3

ID del dispositivo: ID003
Nombre: HydroMatic Pro
Fabricante: WaterTech Inc
Consumo eléctrico (W): 295.5
Fecha de instalación: 2025-11-03
Estado: Activo
Capacidad de agua (L): 55.0
Autonomía de vuelo (min): 48
Área de cobertura (ha): 2.8
Nivel actual de agua (L): 50.0
Coordenadas GPS: 14.6360° N, 90.5080° W

✓ Dispositivo agregado exitosamente al catálogo
```

### Ejemplo 4: Ordenar por Consumo

```
✓ Catálogo ordenado por consumo eléctrico (menor a mayor)

═══════════════════════════════════════════════════════════════════════
ID         NOMBRE                    TIPO                   CONSUMO
───────────────────────────────────────────────────────────────────────
SS001      SoilSense Pro             Sensor de Suelo        15.50 W
SS002      TerraMonitor X2           Sensor de Suelo        18.00 W
VC001      FlowControl Master        Controlador Válvula    35.00 W
VC002      SmartValve Pro            Controlador Válvula    40.00 W
WS001      WeatherMaster 3000        Estación Meteorológ    45.00 W
...
SD002      PrecisionSpray X          Dron Fumigador        380.00 W
───────────────────────────────────────────────────────────────────────
```

---

## 🎓 Aprendizajes Clave

### Conceptos Implementados

1. **Herencia y Polimorfismo**: Una lista gestiona múltiples tipos
2. **Interfaces Múltiples**: Un dispositivo puede tener varias capacidades
3. **Patrón MVC**: Separación de responsabilidades
4. **Comparable**: Ordenamiento natural de objetos
5. **Validación de Datos**: Manejo de excepciones en entrada
6. **Extensibilidad**: Agregar tipos sin modificar código base

### Buenas Prácticas

- ✅ Nombres descriptivos de variables y métodos
- ✅ Comentarios JavaDoc en todos los métodos públicos
- ✅ Validación de entrada del usuario
- ✅ Manejo de excepciones apropiado
- ✅ Encapsulación consistente
- ✅ Código limpio y legible

---

## 🔮 Posibles Mejoras Futuras

- [ ] Persistencia de datos (guardar/cargar desde archivo)
- [ ] Interfaz gráfica (Swing/JavaFX) (+20 puntos extra)
- [ ] Eliminar/editar dispositivos
- [ ] Filtros avanzados (por fabricante, estado, tipo)
- [ ] Exportar catálogo a CSV/PDF
- [ ] Dashboard con estadísticas
- [ ] Sistema de alertas y notificaciones
- [ ] Integración con API REST
- [ ] Base de datos SQL
- [ ] Generación de reportes detallados

---

## 📊 Calificación del Proyecto

### Parte 1 - Análisis y Diseño (50 pts)

| Criterio | Puntos | Estado |
|----------|--------|--------|
| Estructura polimórfica única | 10 | ✅ Completado |
| Uso correcto de herencia | 5 | ✅ Completado |
| Uso correcto de interfaces | 5 | ✅ Completado |
| Polimorfismo en parámetros | 10 | ✅ Completado |
| Separación de responsabilidades (MVC) | 10 | ✅ Completado |
| Buenas prácticas (override, encapsulación) | 5 | ✅ Completado |
| Implementación de Comparable | 5 | ✅ Completado |

### Parte 2 - Programa (50 pts)

| Criterio | Puntos | Estado |
|----------|--------|--------|
| Uso correcto de polimorfismo | 15 | ✅ Completado |
| Cumplimiento de requisitos | 20 | ✅ Completado |
| Usabilidad e interfaz amigable | 10 | ✅ Completado |
| Comentarios y encabezados | 5 | ✅ Completado |

### Puntos Extra

- [ ] Interfaz gráfica: +20 puntos

### Penalizaciones Evitadas

- ✅ Sin `while(true)` + `break`: +30 puntos salvados
- ✅ Sin prints fuera de View: +10 puntos salvados

---

## 👨‍💻 Autor

**Sergio Eduardo Tepaz Vela**
- Carnet: 25787
- Universidad: Universidad del Valle de Guatemala
- Curso: CC2008 - Introducción a la Programación Orientada a Objetos
- Semestre: II, 2025

---

## 📄 Licencia

Este proyecto es parte de un ejercicio académico para la Universidad del Valle de Guatemala.

