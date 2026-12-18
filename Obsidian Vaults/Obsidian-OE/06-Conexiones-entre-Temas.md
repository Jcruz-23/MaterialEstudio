---
aliases:
  - Conexiones entre Temas
  - Mapa de Conexiones
  - Relaciones OE
tags:
  - organizacion-empresarial
  - conexiones
  - parcial
date: 2026-09-15
status: active
type: note
---

# Mapa de Conexiones entre las 6 Presentaciones

> [!info] Panorama completo
> Las 6 presentaciones de Organización Empresarial están interconectadas. Entender estas relaciones es clave para el parcial.

---

## El Circuito Completo

```mermaid
flowchart TD
    P1["<b>PPT1</b><br/>Empresa Industrial<br/>y su Gestión"]
    MKT["<b>Marketing</b><br/>Crear, comunicar<br/>y compartir valor"]
    P2["<b>PPT2</b><br/>Planeamiento<br/>Estratégico"]
    P3["<b>PPT3</b><br/>Administración<br/>de Operaciones"]
    P4["<b>PPT4</b><br/>Ingeniería<br/>de Producto"]
    P5["<b>PPT5</b><br/>Ingeniería<br/>de Procesos"]

    P1 -->|"Define la empresa<br/>y su estructura"| MKT
    MKT -->|"Identifica<br/>necesidades"| P2
    P2 -->|"Establece<br/>estrategia"| P3
    P3 -->|"Coordina<br/>operaciones"| P4
    P4 -->|"Diseña<br/>productos"| P5
    P5 -->|"Define cómo<br/>se fabrica"| P3
    P3 -.->|"Feedback:<br/>capacidades y<br/>restricciones"| P1

    style P1 fill:#fef3c7,stroke:#b45309,color:#1c1917
    style MKT fill:#fee2e2,stroke:#dc2626,color:#1c1917
    style P2 fill:#ede9fe,stroke:#7c3aed,color:#1c1917
    style P3 fill:#e0f2fe,stroke:#0369a1,color:#1c1917
    style P4 fill:#ede9fe,stroke:#7c3aed,color:#1c1917
    style P5 fill:#d1fae5,stroke:#059669,color:#1c1917
```

---

## Relaciones Detalladas

### PPT1 (Empresa) → Marketing

> [!tip] Relación estructura → valor
> La estructura organizacional y las áreas funcionales (especialmente Marketing) definen **cómo se crea valor** para el mercado.

- PPT1 aporta: estructura, áreas funcionales, proceso administrativo
- Marketing aporta: identificación de necesidades, segmentación, propuesta de valor
- **Punto de conexión:** Marketing es un área de administración que conecta la empresa con el mercado

### Marketing → PPT2 (Planeamiento Estratégico)

> [!tip] Relación necesidades → estrategia
> Marketing identifica las **necesidades del mercado** que el planeamiento estratégico traduce en objetivos y direcciones.

- Marketing aporta: segmentos de mercado, necesidades, deseos, demanda
- PPT2 aporta: misión, visión, valores, análisis externo
- **Punto de conexión:** Las necesidades identificadas por Marketing alimentan el diagnóstico estratégico

### PPT2 (Planeamiento) → PPT3 (Operaciones)

> [!tip] Relación estrategia → ejecución
> El planeamiento estratégico establece la dirección; las operaciones son la **ejecución** de esa estrategia en la producción diaria.

- PPT2 aporta: misión, visión, valores, análisis externo
- PPT3 aporta: capacidades productivas, costos, tiempos de entrega
- **Punto de conexión:** La estrategia competitiva define cómo competen las operaciones

### PPT3 (Operaciones) → PPT4 (Producto)

> [!tip] Relación capacidad → diseño
> Las operaciones definen las **capacidades productivas** que limitan o habilitan lo que el diseño de producto puede proponer.

- PPT3 aporta: sistemas de producción, modos de producción, decisiones de estructura
- PPT4 aporta: diseño, funcionalidades, especificaciones
- **Punto de conexión:** El ciclo de vida del producto determina la configuración operativa

### PPT4 (Producto) → PPT5 (Procesos)

> [!tip] Relación qué → cómo
> Ingeniería de Producto define **qué** se fabrica (especificaciones, materiales, funciones). Ingeniería de Procesos define **cómo** se fabrica (secuencia de operaciones, métodos, recursos).

- PPT4 aporta: especificaciones técnicas, materiales, tolerancias
- PPT5 aporta: viabilidad de fabricación, selección de proceso, eficiencia
- **Punto de conflicto:** Diseño ideal vs. factibilidad de fabricación
- **Solución:** Ingeniería concurrente (colaboración paralela desde el inicio)

### PPT5 (Procesos) → PPT3 (Operaciones)

> [!tip] Relación diseño → ejecución
> Ingeniería de Procesos **diseña** la secuencia óptima de operaciones. Administración de Operaciones **coordina** la ejecución diaria usando esas especificaciones.

- PPT5 aporta: diseño del proceso, factores de selección, mejora continua
- PPT3 aporta: capacidad, localización, inventarios, calidad, mantenimiento
- **Punto de conflicto:** Eficiencia óptima vs. restricciones de capacidad y costo

---

## Tabla Resumen de Relaciones

| Desde → Hacia | Qué aporta | Qué recibe |
|----------------|------------|------------|
| **PPT1 → Marketing** | Estructura organizacional, áreas funcionales | Canal para crear valor |
| **Marketing → PPT2** | Necesidades del mercado, segmentos | Dirección estratégica |
| **PPT2 → PPT3** | Misión, visión, análisis externo | Capacidades productivas |
| **PPT3 → PPT4** | Sistemas de producción, modos de producción | Limitaciones/habilitaciones de diseño |
| **PPT4 → PPT5** | Especificaciones técnicas, materiales | Proceso de fabricación óptimo |
| **PPT5 → PPT3** | Diseño del proceso, selección de proceso | Ejecución y control diario |

---

## Ejemplo Integrador: IKEA

> [!example] Coherencia estratégica completa

| Presentación | Aplicación en IKEA |
|--------------|-------------------|
| **PPT1** | Empresa industrial con estructura eficiente |
| **Marketing** | Segmenta mercado: familias jóvenes, presupuestos ajustados |
| **PPT2** | Estrategia de liderazgo en costos |
| **PPT3** | Producción en masa, líneas estandarizadas |
| **PPT4** | Diseño para ensamblaje, materiales económicos, empaque plano |
| **PPT5** | Procesos optimizados, bajo desperdicio |

---

## Ejemplo Integrador: Apple

> [!example] Coherencia estratégica completa

| Presentación | Aplicación en Apple |
|--------------|-------------------|
| **PPT1** | Empresa innovadora, estructura flexible |
| **Marketing** | Segmenta mercado: usuarios premium, diseño y calidad |
| **PPT2** | Estrategia de diferenciación |
| **PPT3** | Producción flexible, alta calidad |
| **PPT4** | Diseño premium, innovación radical |
| **PPT5** | Procesos de alta precisión, control estricto |

---

## Preguntas para Repasar Conexiones

> [!todo] Autoevaluación
> 1. Si el mercado demanda personalización (Marketing), ¿cómo afecta esto a las decisiones de Procesos (PPT5) y Operaciones (PPT3)?
> 2. ¿Por qué la ingeniería concurrente es importante para evitar conflictos entre Producto (PPT4) y Procesos (PPT5)?
> 3. Si Operaciones (PPT3) tiene capacidad limitada, ¿cómo afecta la promesa de Marketing?
> 4. ¿Cómo se relaciona el trade-off competitivo (PPT3) con las decisiones de los 6 temas?
> 5. ¿Qué pasaría si Producto (PPT4) diseña algo que Procesos (PPT5) no puede fabricar eficientemente?
> 6. ¿Cómo se aplica el proceso administrativo (PPT1) en la gestión de un proyecto de nuevo producto (PPT4)?
> 7. ¿Qué relación existe entre el FODA (PPT1) y el análisis PESTEL/Porter (PPT2)?
> 8. ¿Cómo impacta la obsolescencia (PPT4) en las decisiones de capacidad (PPT3)?
> 9. ¿De qué manera la calidad total (PPT5) afecta los costos de no calidad (PPT3)?
> 10. ¿Cómo se integra el ciclo de vida del producto (PPT4) con el ciclo de vida del proceso (PPT5)?
> 11. ¿Cómo conecta Marketing las necesidades del mercado con la estrategia de la empresa?
> 12. ¿Qué pasaría si Marketing promete algo que Operaciones no puede cumplir?
