---
aliases:
  - Ingeniería de Procesos
  - Ing. de Procesos
  - Procesos
  - Fabricación
tags:
  - organizacion-empresarial
  - procesos
  - parcial
date: 2026-09-15
status: active
type: note
subject: Organización Empresarial
clase: 07/09
---

# Ingeniería de Procesos

> [!quote] Definición
> Diseña, especifica y mejora la secuencia de operaciones, métodos y recursos necesarios para transformar insumos en productos o servicios. Realiza el análisis del proceso productivo para hacerlo lo más eficiente posible.

---

## Rol Estratégico

> [!info] Rol interfuncional
> La ingeniería de procesos tiene un **rol estratégico** de alinear la operación diaria con la capacidad, la respuesta de valor y los objetivos de la organización.

- **Monitorea** toda la cadena de valor para asegurarse que el producto tenga la mejor calidad
- **Trabaja de forma interfuncional:** recibe especificaciones de producto, coordina con producción la puesta en marcha, articula con calidad los controles y con mantenimiento la disponibilidad de equipos

```mermaid
flowchart TD
    IP["<b>Ing. de Procesos</b><br/>Diseña y mejora<br/>operaciones"]
    Prod["<b>Producción</b><br/>Puesta en marcha"]
    Cal["<b>Calidad</b><br/>Controles"]
    Mant["<b>Mantenimiento</b><br/>Disponibilidad<br/>de equipos"]
    PD["<b>Ing. de Producto</b><br/>Especificaciones"]

    PD --> IP
    IP --> Prod
    IP --> Cal
    IP --> Mant

    style IP fill:#d1fae5,stroke:#059669,color:#1c1917
    style Prod fill:#d1fae5,stroke:#059669,color:#1c1917
    style Cal fill:#d1fae5,stroke:#059669,color:#1c1917
    style Mant fill:#d1fae5,stroke:#059669,color:#1c1917
    style PD fill:#ede9fe,stroke:#7c3aed,color:#1c1917
```

---

## 6 Factores de Selección del Proceso de Fabricación

> [!warning] Decisión crítica
> La selección del proceso de fabricación impacta directamente en costos, calidad y capacidad competitiva.

| # | Factor | Pregunta clave |
|---|--------|----------------|
| 1 | **Volumen de producción** | ¿Se fabrican pocas unidades variadas o grandes lotes estandarizados? |
| 2 | **Flexibilidad requerida** | ¿Qué tan adaptable debe ser el proceso a cambios de producto o demanda? |
| 3 | **Inversión disponible** | ¿Cuál es el costo de equipos, instalaciones y capacitación? |
| 4 | **Calidad exigida** | ¿Qué tolerancias, confiabilidad y repetitividad se necesitan? |
| 5 | **Disponibilidad tecnológica** | ¿Existe y está madura la tecnología en el mercado? |
| 6 | **Impacto en costos** | ¿Cuál es la relación entre costo fijo de la alternativa y costo variable por unidad? |

> [!tip] Regla práctica
> Mientras más **nicho** sea el producto, más **flexible** debe ser el proceso.

---

## Proceso de Fabricación: Alternativas

La selección del proceso de fabricación depende de la interacción entre los 6 factores anteriores. Las principales alternativas se alinean con los [[02-Administracion-de-Operaciones|tipos de sistemas de producción]]:

| Alternativa | Volumen | Variedad | Flexibilidad |
|-------------|---------|----------|--------------|
| **Taller (Job Shop)** | Bajo | Alta | Alta |
| **Lotes (Batch)** | Intermedio | Controlada | Media |
| **Línea de ensamblaje** | Alto | Baja | Baja |
| **Producción continua** | Muy alto | Mínima | Mínima |

---

## Conexiones con Otros Temas

> [!tip] Relaciones clave
> - Ing. de Procesos define **cómo** se fabrica lo que [[03-Ingenieria-de-Producto|Ing. de Producto]] diseña
> - Usa las capacidades de [[02-Administracion-de-Operaciones|Adm. de Operaciones]] y responde a las demandas de [[01-Marketing|Marketing]]
> - Coordina con **producción**, **calidad** y **mantenimiento** de forma interfuncional
> - Los factores de selección del proceso responden a la estrategia competitiva definida en [[02-Administracion-de-Operaciones|Operaciones]]

---

## Fuente

- Clase 07/09: [[../Notas/clase 07-09]]
- Referencia HTML: `reference/004-ingenieria-procesos.html` (backup en `_html-backups/`)
