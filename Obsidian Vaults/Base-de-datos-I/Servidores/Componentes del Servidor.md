---
tags: [base-de-datos, servidores, componentes, hardware]
type: note
status: active
date: 2026-08-11
dependencies: []
---

# Componentes del Servidor

> [!note] Hardware de un servidor
> Componentes físicos que conforman un servidor.

## Diagrama de Componentes

```mermaid
graph TD
    A[Servidor] --> B[CPU]
    A --> C[RAM]
    A --> D[Almacenamiento Local]
    A --> E[Red]
```

## Componentes Principales

### CPU (Unidad Central de Proceso)
> [!info] Procesador del servidor
> Ejecuta instrucciones y procesa datos. En servidores se utilizan CPUs de alto rendimiento con múltiples núcleos.

- Procesamiento de datos
- Múltiples núcleos para paralelismo
- Arquitectura x86_64 o ARM

### RAM (Memoria de Acceso Aleatorio)
> [!important] Capacidad de RAM
> **Un servidor nuevo tiene 1/2 Tera (512GB) de RAM**

- Almacenamiento temporal de datos en uso
- Velocidad de acceso muy alta
- Se pierde al apagar el servidor

### Almacenamiento Local
> [!warning] Diferencia con RAM
> El almacenamiento local persiste los datos cuando el servidor se apaga. Ver [[Tipos de Almacenamiento]] para más detalles.

- Discos duros o SSD
- Persistencia de datos
- Capacidad variable

### Red
> [!info] Conectividad del servidor
> Interface de red para comunicación con otros dispositivos y servicios.

- Tarjetas de red (NIC)
- Conexión a la red local (LAN)
- Velocidad: 1Gbps, 10Gbps, o superior

---

> [!tip] Volver
> [[Servidores - MOC|← Volver al MOC]]
