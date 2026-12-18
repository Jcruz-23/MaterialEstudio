---
tags: [base-de-datos, servidores, virtualizacion, hypervisor]
type: note
status: active
date: 2026-08-11
dependencies: [Componentes del Servidor]
---

# Virtualización y Hypervisores

> [!note] Virtualización de servidores
> Tecnología que permite ejecutar múltiples máquinas virtuales en un único servidor físico.

## Diagrama de Virtualización

```mermaid
graph TD
    A[Servidor Físico] --> B[Hypervisor]
    B --> C[VM 1 - Servidor Web]
    B --> D[VM 2 - Base de Datos]
    B --> E[VM 3 - Aplicación]
    B --> F[VM 4 - Desarrollo]
```

## ¿Qué es un Hypervisor?

> [!info] Definición
> Software que permite la creación y gestión de máquinas virtuales. Actúa como capa de abstracción entre el hardware físico y los sistemas operativos virtuales.

## Tipos de Hypervisores

### Tipo 1 (Bare-metal)
> [!example] Hypervisores de tipo 1
> Se instalan directamente sobre el hardware, sin sistema operativo intermedio.
> - **VMware ESXi/vSphere**
> - **Microsoft Hyper-V**
> - **Xen**
> - **KVM** (en Linux)

### Tipo 2 (Hosted)
> [!warning] Hypervisores de tipo 2
> Se ejecutan sobre un sistema operativo existente.
> - **VMware Workstation**
> - **VirtualBox**
> - **Parallels**

## Hypervisores Comunes

### Proxmox VE
> [!tip] Open Source
> - Basado en Debian Linux
> - Soporte KVM y LXC
> - Interfaz web de gestión
> - Gratuito (con soporte opcional)

### VMware vSphere/ESXi
> [!info] Líder del mercado
> - Solución empresarial
> - Alta disponibilidad (HA)
> - vMotion (migración en vivo)
> - Licencia comercial

### Xen
> [!example] Hipervisor de código abierto
> - Utilizado por AWS (Amazon Web Services)
> - Soporte paravirtualización
> - Alto rendimiento

## Máquinas Virtuales (VMs)

> [!note] Características
> Cada VM es una instancia aislada que incluye:
> - **Sistema operativo propio**
> - **Recursos asignados** (CPU, RAM, disco)
> - **Configuración de red**
> - **Snapshots** (instantáneas)

### Ventajas de la Virtualización
> [!tip] Beneficios
> 1. **Consolidación**: Múltiples VMs en un solo servidor
> 2. **Aislamiento**: Las VMs no se afectan entre sí
> 3. **Flexibilidad**: Crear/destruir VMs según demanda
> 4. **Recuperación**: Snapshots y copias de seguridad
> 5. **Eficiencia**: Mejor uso del hardware

### NAS/Storage
> [!info] Almacenamiento de red
> - **NAS** (Network Attached Storage): Dispositivo de almacenamiento conectado a la red
> - **Storage compartido**: Discos compartidos entre múltiples VMs
> - **SAN** (Storage Area Network): Red de almacenamiento de alta velocidad

---

> [!tip] Volver
> [[Servidores - MOC|← Volver al MOC]]
