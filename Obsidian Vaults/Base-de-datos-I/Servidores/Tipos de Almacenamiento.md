---
tags: [base-de-datos, servidores, almacenamiento, discos]
type: note
status: active
date: 2026-08-11
dependencies: [Componentes del Servidor]
---

# Tipos de Almacenamiento

> [!note] Discos de almacenamiento
> Comparativa entre los diferentes tipos de discos disponibles para servidores.

## Comparativa

| Tipo | Tecnología | Capacidad | Velocidad | Costo |
|------|------------|-----------|-----------|-------|
| HDD | Mecánico | 16TB | Lento | Barato |
| SSD | Electrónico | 8TB | Rápido | Medio |
| M2 (NVMe) | Electrónico | 2TB | Muy rápido | Caro |

## Detalles por Tipo

### Disco HDD (Hard Disk Drive)
> [!example] Disco Mecánico
> - **Capacidad**: Hasta 16TB
> - **Velocidad**: Lento (5400-7200 RPM)
> - **Costo**: Barato por GB
> - **Uso**: Almacenamiento masivo, backups

- Platos magnéticos giratorios
- Cabezales de lectura/escritura
- Mechanical failure possible

### Disco SSD (Solid State Drive)
> [!tip] Estado sólido
> - **Capacidad**: Hasta 8TB
> - **Velocidad**: Rápido (500MB/s - 3500MB/s)
> - **Costo**: Precio medio
> - **Uso**: Sistema operativo, aplicaciones frecuentes

- Sin partes móviles
- Mayor resistencia a golpes
- Menor consumo de energía

### Disco M2 (NVMe)
> [!warning] Máximo rendimiento
> - **Capacidad**: Hasta 2TB
> - **Velocidad**: Muy rápido (hasta 7000MB/s)
> - **Costo**: Caro
> - **Uso**: Bases de datos, aplicaciones de alta demanda

- Interfaz NVMe (Non-Volatile Memory Express)
- Conexión directa al bus PCIe
- Latencia mínima

## Recomendaciones de Uso

> [!note] Estrategia de almacenamiento
> 1. **Sistema operativo**: SSD o M2
> 2. **Aplicaciones críticas**: M2 (NVMe)
> 3. **Bases de datos**: M2 o SSD
> 4. **Almacenamiento masivo**: HDD
> 5. **Backups**: HDD

---

> [!tip] Volver
> [[Servidores - MOC|← Volver al MOC]]
