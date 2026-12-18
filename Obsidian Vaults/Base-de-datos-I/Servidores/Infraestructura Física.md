---
tags: [base-de-datos, servidores, infraestructura, fisica]
type: note
status: active
date: 2026-08-11
dependencies: []
---

# Infraestructura Física

> [!note] Componentes del data center
> Elementos físicos que componen la infraestructura de un servidor.

## Diagrama de Conectividad

```mermaid
graph TD
    A[Proveedor de Internet] -->|Fibra Óptica| B[Centro Estrella]
    B --> C[Router]
    C --> D[Switch Producción]
    C --> E[Switch Administración]
    D --> F[Rack Servidores]
    E --> F
    F --> G[Servidores]
    H[UPS] --> F
```

## Componentes

### Centro Estrella
> [!info] Topología de red
> Punto central de conexión donde convergen todos los enlaces de red.

- Punto de distribución principal
- Conecta todos los componentes de la red

### Fibra Óptica
> [!tip] Ventajas de la fibra
> - Alta velocidad de transmisión
> - Inmunidad a interferencias electromagnéticas
> - Mayor distancia que el cable de cobre

- Medio de transmisión de alta velocidad
- Conecta el proveedor de internet al centro de datos

### Proveedor de Internet
- Fuente de conectividad externa
- Proporciona acceso a la red global

### Router
> [!warning] Función del router
> Enruta tráfico entre diferentes redes. Actúa como puerta de enlace entre la red local e internet.

- Enrutamiento de paquetes
- Conexión entre redes
- Control de acceso

### Switches
> [!example] Tipos de switches
> - **Switch de Producción**: Maneja tráfico de aplicaciones y servicios
> - **Switch de Administración**: Maneja tráfico de gestión y monitoreo

- Conexión de dispositivos en la red local (LAN)
- Segmentación de tráfico

### Rack de Servidores
> [!info] Estructura del rack
> Estructura metálica que aloja los servidores de forma organizada y vertical.

- Unidades de rack (U) - medida estándar
- Organización vertical de servidores
- Cableado estructurado

### UPS (Unidad de Potencia Ininterrumpida)
> [!warning] Importancia del UPS
> Proporciona energía de respaldo en caso de corte eléctrico, permitiendo apagado controlado o continuidad operativa.

- Baterías de respaldo
- Protección contra cortes de energía
- Tiempo de respaldo limitado

---

> [!tip] Volver
> [[Servidores - MOC|← Volver al MOC]]
