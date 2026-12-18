---
aliases:
  - Administración de Operaciones
  - Admin de Operaciones
  - Operaciones
  - Trade-off
  - Estrategia de Operaciones
tags:
  - organizacion-empresarial
  - operaciones
  - parcial
date: 2026-09-15
status: active
type: note
subject: Organización Empresarial
clase: 24/08
---

# Administración de Operaciones

> [!quote] Definición
> Transformar insumos en bienes y servicios, diseñando y controlando procesos productivos. Es el **corazón de la organización** porque convierte insumos en bienes y servicios.
>
> *Gómez Gómez & Brito Aguilar (2020)*

> [!info] Importancia
> Es clave para la **estrategia competitiva**. Las decisiones en operaciones impactan directamente con el éxito empresarial.

---

## Enfoque de Sistemas

```mermaid
flowchart LR
    PR["<b>Proveedores</b><br/>Insumos y recursos"] --> T["<b>Proceso de<br/>Transformación</b><br/>Caja negra operativa"]
    T --> CL["<b>Clientes</b><br/>Bienes y servicios"]
    CL -.->|"Monitoreo continuo<br/>de requisitos y<br/>satisfacción"| PR

    style PR fill:#e0f2fe,stroke:#0369a1,color:#1c1917
    style T fill:#e0f2fe,stroke:#0369a1,color:#1c1917
    style CL fill:#e0f2fe,stroke:#0369a1,color:#1c1917
```

| Componente | Descripción |
|------------|-------------|
| **Proveedores** | Insumos (materiales, información) y recursos (humanos, capital, energía) |
| **Proceso de transformación** | La caja negra operativa donde ocurre la **adición de valor** |
| **Clientes** | Resultados: bienes físicos y servicios tangibles |

---

## Manufactura vs Servicios

| Dimensión | Manufactura | Servicios |
|-----------|-------------|-----------|
| **Tangibilidad** | Bienes físicos, almacenables | Intangibles |
| **Simultaneidad** | Producción y consumo separados | Se producen y consumen simultáneamente |
| **Participación** | Menor interacción del cliente | Cliente participa activamente |
| **Foco** | Eficiencia productiva, control de calidad, inventarios | Experiencia del cliente, disponibilidad, personalización |

> [!tip] Modelo híbrido
> Muchas organizaciones operan en **modelos híbridos** (manufactura + servicio postventa), lo que complejiza el diseño operativo.

---

## Tipos de Sistemas de Producción

| Tipo | Característica |
|------|----------------|
| **Proyecto** | Producción única y no repetitiva |
| **Lotes** | Distintos productos por tandas |
| **Línea** | Producción en masa de productos estandarizados |
| **Continuo** | Proceso ininterrumpido de commodities |

---

## Tipologías de Sistemas de Producción

| Tipología | Volumen | Variedad | Características |
|-----------|---------|----------|-----------------|
| **Taller (Job Shop)** | Bajo | Alta | Maquinaria de propósito general, personal altamente capacitado |
| **Lotes (Batch)** | Intermedio | Controlada | Producción por tandas para demanda presente y futura |
| **Línea de ensamblaje** | Alto | Baja | Trabajo dividido en tareas rutinarias, alta automatización |
| **Producción continua** | Muy alto | Mínima | 24/7, transformaciones físicas ininterrumpidas |

---

## Modos de Producción

| Modo | Descripción |
|------|-------------|
| **Make to Stock (MTS)** | Producir contra pronósticos de demanda. Busca anticiparse a las necesidades del mercado para mantener inventarios disponibles |
| **Make to Order (MTO)** | Producir únicamente bajo pedido firmes. Reduce el riesgo de exceso de inventario |

---

## Estrategia Competitiva

Las 4 dimensiones competitivas:

| Dimensión | Objetivo |
|-----------|----------|
| **Costo** | Producir al menor costo posible |
| **Tiempo** | Entrega rápida y cumplimiento |
| **Calidad** | Productos/servicios superiores que justifiquen precio |
| **Flexibilidad** | Adaptarse a volúmenes, variedades y cambios de demanda |

> [!warning] Trade-off entre Prioridades
> Priorizar el **costo** puede sacrificar **flexibilidad**. Enfocarse en **flexibilidad** puede aumentar los costos unitarios. Hay que decidir en qué dimensiones competir y cuáles sacrificar.

> [!example] Ejemplos de coherencia estratégica
> - **IKEA:** Liderazgo en costos y volumen
> - **Apple:** Diferenciación a través de calidad y diseño

---

## Arquitectura Estratégica (3 Dimensiones)

Para alinear la operación, se deben sincronizar tres dimensiones:

```mermaid
flowchart TD
    M["<b>Mercado Meta</b><br/>Público al que<br/>se dirige la manufactura/servicio"]
    R["<b>Recursos Disponibles</b><br/>Materia prima,<br/>capital humano"]
    S["<b>Sistema de<br/>Producción</b><br/>Estructura productiva"]

    M --- R
    R --- S
    M --- S

    style M fill:#e0f2fe,stroke:#0369a1,color:#1c1917
    style R fill:#e0f2fe,stroke:#0369a1,color:#1c1917
    style S fill:#e0f2fe,stroke:#0369a1,color:#1c1917
```

---

## Análisis del Micro-ambiente

> [!info] Punto de partida estratégico

### Análisis Externo
- Competidores actuales y potenciales
- Proveedores y cadena de suministro
- Clientes y segmentos de mercado
- Regulaciones y entorno legal
- Tecnologías emergentes

### Análisis Interno
- Capacidades productivas y tecnológicas
- Recursos humanos y competencias
- Procesos y sistemas de información
- Infraestructura y activos físicos
- Cultura organizacional

### Síntesis Estratégica
- Fortalezas y debilidades internas
- Oportunidades y amenazas externas
- Ventajas competitivas sostenibles
- Brechas de capacidad a cerrar
- Posicionamiento diferencial

---

## Ciclo de Vida del Producto y Operaciones

| Fase | Característica Operativa |
|------|--------------------------|
| **Introducción** | Bajo volumen y alta flexibilidad |
| **Crecimiento** | Aumento de volumen y estandarización |
| **Madurez** | Alto volumen y máxima eficiencia |
| **Declive** | Reducción de capacidad y desinversión |

> [!tip] Conexión con [[03-Ingenieria-de-Producto|Ing. de Producto]]
> Cada fase del ciclo de vida exige una configuración operativa diferente. En introducción se prioriza flexibilidad; en madurez, eficiencia y costo. La transición entre fases requiere planificación anticipada de capacidad y procesos.

---

## Decisiones Estratégicas

### Decisiones de Estructura (largo plazo, alta inversión)

| Decisión | Descripción |
|----------|-------------|
| **Capacidad** | Tamaño, expansión y ubicación de instalaciones productivas |
| **Localización** | Selección geográfica basada en costos, proximidad a mercados y proveedores |
| **Tecnología de proceso** | Elección entre producción por proyecto, lote, en masa o continua |
| **Distribución en planta** | Disposición física de equipos, personas y flujos de materiales |

### Decisiones de Soporte (corto plazo, reversibles)

| Decisión | Herramientas |
|----------|-------------|
| **Calidad** | Sistemas de control, normas ISO, Six Sigma, gestión de no conformidades |
| **Inventarios** | Políticas de stock, JIT (Just in Time), MRP (Material Requirements Planning) |
| **Mantenimiento** | Estrategias correctivas, preventivas y productivas para activos críticos |
| **Recursos Humanos** | Capacitación, diseño de puestos, incentivos y gestión del conocimiento |

---

## Operaciones en la Nueva Economía

> [!info] Transformación digital
> La transformación digital redefine los paradigmas operativos tradicionales, introduciendo nuevas capacidades y desafíos competitivos.

---

## Conexiones con Otros Temas

> [!tip] Relaciones clave
> - Operaciones coordina todo el circuito de [[01-Marketing|Marketing]] → [[03-Ingenieria-de-Producto|Producto]] → [[04-Ingenieria-de-Procesos|Procesos]]
> - Las decisiones operativas deben ser **coherentes** con la estrategia de marketing y las capacidades de ingeniería
> - La estrategia de operaciones apoya la ventaja competitiva a través de decisiones coherentes y de largo plazo

---

## Fuente

- Clase 24/08: [[../Notas/clase 24-08]]
- Referencia HTML: `reference/002-administracion-operaciones.html` (backup en `_html-backups/`)
