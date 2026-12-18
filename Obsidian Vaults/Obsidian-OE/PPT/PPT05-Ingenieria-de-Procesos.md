---
aliases:
  - Ingeniería de Procesos
  - Ing de Procesos
  - Procesos
  - Fabricación
  - Calidad
  - ISO
  - TQM
tags:
  - organizacion-empresarial
  - ppt5
  - parcial
date: 2026-09-15
status: active
type: ppt
subject: Organización Empresarial
presentacion: 5
---

# PPT05: Ingeniería de Procesos (Unidad III)

> [!info] Contenido de la Presentación 5
> Diseño, control, planificación y calidad de procesos productivos.

---

## Bloque 1: El Proceso en la Empresa

### Ingeniería de Procesos: Definición

> [!quote] Definición
> Diseña, especifica y mejora la secuencia de operaciones, métodos y recursos necesarios para transformar insumos en productos o servicios. Realiza el análisis del proceso productivo para hacerlo lo más eficiente posible.

### 5 Funciones de la Ingeniería de Procesos

| # | Función | Descripción |
|---|---------|-------------|
| 1 | **Diseño** | Definir la secuencia óptima de operaciones |
| 2 | **Mejora** | Optimizar procesos existentes |
| 3 | **Control** | Monitorear y ajustar variables |
| 4 | **Planificación** | Definir capacidad, recursos y tiempos |
| 5 | **Documentación** | Registrar procedimientos y especificaciones |

---

### Rol Estratégico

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

### Ubicación en la Estructura

```mermaid
flowchart TD
    DI["<b>Dir. Industrial</b>"] --> IP["<b>Ing. de Producto</b>"]
    IP --> IPR["<b>Ing. de Procesos</b>"]
    IPR --> PR["<b>Producción</b>"]
    PR --> CA["<b>Calidad</b>"]
    CA --> MA["<b>Mantenimiento</b>"]

    style DI fill:#fef3c7,stroke:#b45309,color:#1c1917
    style IP fill:#ede9fe,stroke:#7c3aed,color:#1c1917
    style IPR fill:#d1fae5,stroke:#059669,color:#1c1917
    style PR fill:#e0f2fe,stroke:#0369a1,color:#1c1917
    style CA fill:#e0f2fe,stroke:#0369a1,color:#1c1917
    style MA fill:#e0f2fe,stroke:#0369a1,color:#1c1917
```

---

### Área Transversal

> [!tip] Trabajo interdepartamental
> La ingeniería de procesos trabaja de forma transversal con:
> - **Diseño:** Recibe especificaciones de producto
> - **Mejora:** Optimiza procesos existentes
> - **Control:** Implementa sistemas de monitoreo
> - **Planificación:** Define capacidad y recursos

---

### Proceso de Fabricación: Alternativas y Selección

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

### Ciclo de Vida del Proceso

```mermaid
flowchart LR
    D["<b>Diseño</b><br/>Definición del<br/>proceso óptimo"] --> P["<b>Piloto</b><br/>Prueba en<br/>escala reducida"]
    P --> I["<b>Implementación</b><br/>Puesta en marcha<br/>producción real"]
    I --> R["<b>Revisión</b><br/>Análisis de<br/>resultados"]
    R --> M["<b>Mejora Continua</b><br/>Optimización<br/>constante"]
    M --> D

    style D fill:#d1fae5,stroke:#059669,color:#1c1917
    style P fill:#d1fae5,stroke:#059669,color:#1c1917
    style I fill:#d1fae5,stroke:#059669,color:#1c1917
    style R fill:#d1fae5,stroke:#059669,color:#1c1917
    style M fill:#d1fae5,stroke:#059669,color:#1c1917
```

---

## Bloque 2: Diseño y Control del Proceso

### Definición del Proceso

> [!info] Capacitación y usuarios
> Definir el proceso implica documentar cada paso, capacitar al personal y establecer responsabilidades claras.

### Variables de Proceso

| Variable | Descripción |
|----------|-------------|
| **Repetitividad** | Capacidad de producir resultados consistentes |
| **Trazabilidad** | Capacidad de rastrear cada paso del proceso |

---

### Control de Procesos

```mermaid
flowchart LR
    E["<b>Entrada</b><br/>Insumos,<br/>recursos"] --> P["<b>Proceso</b><br/>Transformación"] --> S["<b>Salida</b><br/>Producto<br/>terminado"] --> C["<b>Control</b><br/>Verificación<br/>de calidad"]

    style E fill:#d1fae5,stroke:#059669,color:#1c1917
    style P fill:#d1fae5,stroke:#059669,color:#1c1917
    style S fill:#d1fae5,stroke:#059669,color:#1c1917
    style C fill:#d1fae5,stroke:#059669,color:#1c1917
```

---

### Tipos de Procesos

| Tipo | Descripción | Ejemplo |
|------|-------------|---------|
| **Por proceso** | Organizado por funciones o habilidades | Taller mecánico |
| **Por producto** | Organizado por líneas de producto | Línea de ensamblaje automotriz |
| **Intermitente** | Producción por lotes, flexible | Taller metalmecánico |
| **Continuo** | Proceso ininterrumpido, alto volumen | Petrolera, acería |

---

## Bloque 3: Planificación y Documentación

### Planificación del Proceso

| Actividad | Descripción |
|-----------|-------------|
| **Estudio del trabajo** | Análisis de métodos, tiempos y movimientos |
| **Capacidad** | Determinar volumen máximo de producción |
| **Medición** | Establecer estándares de tiempo |
| **Balance de línea** | Distribuir trabajo equitativamente entre estaciones |

---

### Documentación de Procesos

| # | Tipo de Documento | Descripción |
|---|-------------------|-------------|
| 1 | **Diagrama de flujo** | Representación visual de la secuencia de operaciones |
| 2 | **Instrucciones de trabajo** | Pasos detallados para cada operación |
| 3 | **Diagrama de araña** | Análisis de movimientos en un puesto |
| 4 | **Diagrama de hombre-máquina** | Interacción entre operador y equipo |
| 5 | **Hojas de proceso** | Especificaciones técnicas de cada paso |
| 6 | **Manuales de calidad** | Procedimientos de control y aseguramiento |

---

### Costos

| Tipo de Costo | Descripción |
|---------------|-------------|
| **Costos fijos** | No varían con el volumen (alquiler, seguros) |
| **Costos variables** | Varían directamente con el volumen (materia prima, mano de obra) |

> [!warning] Costos especiales
> - **Costos hundidos (sunk costs):** Inversión ya realizada que no se puede recuperar
> - **Costos irrecuperables:** No pueden revertirse
> - **Costos de oportunidad:** Beneficio perdido al no elegir la mejor alternativa

---

## Bloque 4: Calidad y Escala

### Evolución del Concepto de Calidad

| Período | Enfoque |
|---------|---------|
| **1920-1950** | Inspección y control de calidad |
| **1950-1980** | Aseguramiento de la calidad |
| **1980-2000** | Gestión de la calidad total (TQM) |
| **2000+** | Excelencia y gestión por procesos |

---

### Costos de Calidad y de No Calidad

| Tipo | Descripción |
|------|-------------|
| **Costos de calidad** | Prevención + evaluación |
| **Costos de no calidad** | Fallas internas + fallas externas |

> [!warning] Impacto financiero
> Los costos de no calidad pueden representar hasta el 20-30% de los ingresos de una empresa.

---

### Aportes de Expertos

| Experto | Aporte principal |
|---------|------------------|
| **Deming** | Mejora continua, ciclo PDCA, calidad como responsabilidad de la dirección |
| **Juran** | Trilogía de la calidad (planeación, control, mejora) |
| **Crosby** | "La calidad es gratis", cero defectos |
| **Ishikawa** | Diagrama de causa-efecto, calidad en todas las áreas |

---

### Calidad Total y Excelencia (TQM)

> [!info] TQM - Total Quality Management
> Filosofía de gestión que involucra a toda la organización en la mejora continua de procesos y productos.

| Principio | Descripción |
|-----------|-------------|
| **Enfoque al cliente** | Satisfacer necesidades y expectativas |
| **Compromiso de la dirección** | Liderazgo activo en calidad |
| **Participación del personal** | Todos involucrados en la mejora |
| **Enfoque a procesos** | Gestionar por procesos, no por funciones |
| **Mejora continua** | Búsqueda constante de la excelencia |

---

### Sistemas de Gestión de Calidad

| Norma | Alcance |
|-------|---------|
| **ISO 9001** | Sistema de gestión de calidad general |
| **IATF 16949** | Específica para la industria automotriz |
| **ISO 14001** | Gestión ambiental |

---

### Economías de Escala y de Alcance

| Concepto | Descripción |
|----------|-------------|
| **Economías de escala** | Reducción del costo unitario al aumentar el volumen |
| **Economías de alcance** | Eficiencia al producir variedad de productos con los mismos recursos |

> [!tip] Ejemplo
> Una fábrica que produce múltiples variantes del mismo producto aprovecha las economías de alcance.

---

### Caso: MetalNova

> [!example] Ejemplo integrador
> Caso práctico de aplicación de ingeniería de procesos en una empresa manufacturera.

#### Contexto
- **Empresa:** MetalNova, pyme fabricante de componentes metálicos para la industria automotriz
- **Sistema de producción:** Lotes (batch)
- **Situación:** La demanda creció 40% en los últimos 2 años

#### Problemas Identificados

| Problema | Descripción |
|----------|-------------|
| **Retrasos** | Incumplimiento de plazos de entrega |
| **Retrabajos** | Defectos que requieren reproceso |
| **Reclamos** | Clientes insatisfechos por calidad inconsistente |
| **Falta de trazabilidad** | Imposibilidad de rastrear origen de defectos |
| **Tiempos desactualizados** | Estándares de tiempo que no reflejan la realidad |

#### Análisis del Caso

> [!question] Preguntas guía para el análisis
> 1. **¿Qué proceso elegir?** Analizar si el sistema de lotes sigue siendo el más adecuado o si corresponde migrar a otro tipo
> 2. **¿Qué variables controlar?** Identificar las variables críticas de proceso (temperatura, presión, tiempos de ciclo)
> 3. **¿Qué costos son relevantes?** Distinguir costos fijos vs variables, costos de no calidad (rechazos, retrabajos)
> 4. **¿Qué mejoras proponer?** Aplicar herramientas de ingeniería de procesos para resolver los problemas

#### Herramientas Aplicables

| Herramienta | Aplicación en MetalNova |
|-------------|-------------------------|
| **Diagrama de flujo** | Mapear el proceso actual para identificar cuellos de botella |
| **Estudio del trabajo** | Medir tiempos reales vs estándares |
| **Control estadístico** | Monitorear variables críticas para reducir variabilidad |
| **Mejora continua (Kaizen)** | Implementar mejoras incrementales basadas en datos |

> [!tip] Lección clave
> La ingeniería de procesos no es solo diseñar nuevos procesos, sino **mejorar los existentes** cuando la empresa crece y los problemas aparecen.

---

## Conexiones con Otros Temas

> [!tip] Relaciones clave
> - Ing. de Procesos define **cómo** se fabrica lo que [[PPT04-Ingenieria-de-Producto|Ing. de Producto]] diseña
> - Usa las capacidades de [[PPT03-Administracion-de-Operaciones|Adm. de Operaciones]] y responde a las demandas del mercado
> - Coordina con **producción**, **calidad** y **mantenimiento** de forma interfuncional
> - Los factores de selección del proceso responden a la estrategia competitiva definida en [[PPT02-Planeamiento-Estrategico|Planeamiento Estratégico]]

---

## Notas de Clase

> [!info] Notas originales
> - Clase 07/09: [[../Notas/clase 07-09]] - Ingeniería de Procesos
> - Definición, rol estratégico, factores de selección

---

## Fuente

- Presentación 5: Ingeniería de Procesos (Unidad III)
- Bibliografía: Gómez Gómez & Brito Aguilar (2020). Administración de Operaciones
