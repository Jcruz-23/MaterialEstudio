---
aliases:
  - Ingeniería de Producto
  - Ing. de Producto
  - CVP
  - Ciclo de Vida del Producto
  - QFD
  - Diseño de Productos
tags:
  - organizacion-empresarial
  - producto
  - parcial
date: 2026-09-15
status: active
type: note
subject: Organización Empresarial
clase: 31/08
---

# Ingeniería de Producto

> [!quote] Definición
> Traducción del mercado en especificaciones técnicas que aseguran calidad.

---

## Dos Miradas del Producto

> [!info] Convergencia necesaria
> Un producto tiene dos miradas que deben converger para ser exitoso.

| Mirada del Mercado | Mirada de la Ingeniería |
|---------------------|-------------------------|
| Resuelve una necesidad | Cumple funciones definidas |
| Aporta valor | Debe poder especificarse y verificarse |
| Compete por prestaciones, precio y experiencia | Debe fabricarse consistentemente |
| Debe resultar **deseable** | Debe sostener su desempeño en el tiempo |

---

## Tipos de Producto

| Tipo | Descripción |
|------|-------------|
| **Incremental** | Mejoras progresivas en productos existentes |
| **Radical** | Innovaciones que rompen con lo anterior |

> [!tip] Distinguir
> **Producto vs Proceso:** Innovaciones de producto (qué se ofrece) vs innovaciones de proceso (cómo se produce).

---

## Proceso de Desarrollo de Productos

```mermaid
flowchart LR
    G["<b>Generación</b><br/>Ideas innovadoras"] --> T["<b>Tamizado</b><br/>Filtrar ideas viables"]
    T --> D["<b>Desarrollo</b><br/>Prototipos y<br/>diseño conceptual"]
    D --> L["<b>Lanzamiento</b><br/>Introducción al mercado"]

    style G fill:#ede9fe,stroke:#7c3aed,color:#1c1917
    style T fill:#ede9fe,stroke:#7c3aed,color:#1c1917
    style D fill:#ede9fe,stroke:#7c3aed,color:#1c1917
    style L fill:#ede9fe,stroke:#7c3aed,color:#1c1917
```

1. **Generación:** Ideas innovadoras para nuevos productos
2. **Tamizado:** Filtrar ideas viables para desarrollo
3. **Desarrollo:** Creación de prototipos y diseño conceptual
4. **Lanzamiento:** Introducción del producto al mercado

---

## Ciclo de Vida del Producto (CVP)

| Fase | Características | Rol de Ing. de Producto |
|------|-----------------|-------------------------|
| **Introducción** | Altas inversiones, precios altos, poca competencia | Resolver fallas, aprender del uso real |
| **Crecimiento** | Suben ventas, aparecen competidores, se optimizan costos | Estabilizar diseño y especificaciones |
| **Madurez** | Mercado saturado, foco en diferenciación y eficiencia | Reducir costos, mejorar confiabilidad |
| **Declive** | Caen ventas, se evalúa retiro o reposicionamiento | Rediseñar, sustituir o gestionar el retiro |

### Administración del CVP

> [!info] Gestión activa
> Gestionar activamente el CVP permite extender rentabilidad y adaptarse al mercado.

- **Innovación continua:** Incorporar nuevas funcionalidades o tecnologías para mantener el producto vigente
- **Mejoras incrementales:** Optimizar calidad, reducir costos o mejorar la experiencia de uso
- **Reposicionamiento:** Apuntar a nuevos segmentos o mercados para revitalizar la demanda
- **Retiro planificado:** Cuando el producto ya no es rentable, planificar su salida de forma ordenada

---

## Obsolescencia

| Tipo | Descripción |
|------|-------------|
| **Tecnológica** | Una nueva tecnología superior reemplaza a la anterior, provocando que los productos existentes pierdan relevancia |
| **Programada** | Diseñar productos con vida útil limitada de manera deliberada, forzando reemplazos más frecuentes |
| **Percibida** | Aunque un producto siga funcionando, se ve desactualizado en comparación con nuevas tendencias |

---

## Proceso de Diseño de Productos

> [!warning] Concepto fundamental
> Diseñar **NO** es inspiración, es un **proceso** estructurado que reduce el riesgo y asegura que el producto final responda a necesidades reales del mercado.

### Método Iterativo

```mermaid
flowchart LR
    P["<b>Prueba</b><br/>Construir versión<br/>y exponer a usuarios"] --> E["<b>Error</b><br/>Detectar fallas,<br/>brechas, fricción"]
    E --> M["<b>Mejora</b><br/>Ajustar aspectos<br/>críticos"]
    M --> P

    style P fill:#ede9fe,stroke:#7c3aed,color:#1c1917
    style E fill:#ede9fe,stroke:#7c3aed,color:#1c1917
    style M fill:#ede9fe,stroke:#7c3aed,color:#1c1917
```

El diseño no sale perfecto a la primera. El método iterativo acepta el **error como parte del proceso de aprendizaje**.

### Diseño con Investigación

- **Testeo con usuarios:** Observar cómo las personas interactúan con el producto revela problemas invisibles para el diseñador
- **Validación:** Confirmar que el diseño responde a una necesidad real y que la solución es técnicamente viable
- **Prototipos:** Versiones de baja fidelidad que permiten testear rápido y barato antes de comprometer recursos

---

## Ingeniería Concurrente

> [!info] Colaboración simultánea
> En lugar de trabajar en silos, diseño, producción y marketing colaboran en **paralelo** desde el inicio del proyecto.

- Se reducen los ciclos de desarrollo al eliminar esperas entre áreas
- Los problemas de fabricación o mercado se detectan **antes**

---

## Análisis de Valor

| Componente | Pregunta clave |
|------------|----------------|
| **Función** | ¿Qué problemas resuelve el producto? ¿Qué necesidad satisface de forma correcta? |
| **Costo** | ¿Cuánto cuesta fabricarlo? ¿Cuánto paga el cliente? ¿Hay formas de reducirlo sin perder función? |
| **Valor percibido** | ¿El cliente siente que lo que recibe justifica el precio? Aquí entra la experiencia y la marca |

---

## Evaluación del Diseño

| Criterio | Pregunta |
|----------|----------|
| **Costo** | ¿Es económicamente viable producirlo a escala? |
| **Calidad** | ¿Cumple los estándares técnicos y de desempeño separados? |
| **Visibilidad técnica** | ¿Se puede fabricar con los recursos y tecnologías disponibles? |
| **Aceptación del mercado** | ¿Los usuarios lo desean, lo entienden y están dispuestos a pagarlo? |

---

## Despliegue de la Función de Calidad (QFD)

> [!tip] QFD
> El QFD (Quality Function Deployment) **traduce la voz del cliente** en características técnicas concretas del producto.

1. **Necesidades del cliente:** Se recopilan mediante entrevistas, encuestas y observación
2. **Características técnicas:** Se traducen esos requerimientos en especificaciones medibles (dimensiones, materiales, rendimiento)

---

## Dimensiones de Calidad

| Dimensión | Descripción |
|-----------|-------------|
| **Desempeño y características** | Cómo un producto cumple con su función principal, incluyendo características que afectan la satisfacción del cliente |
| **Durabilidad y servicio** | Vida útil del producto y asistencia/soporte ofrecido |
| **Confiabilidad y conformidad** | Probabilidad de que funcione correctamente durante su vida útil y que cumpla especificaciones |
| **Estética y calidad percibida** | Diseño visual, presentación y opinión del cliente sobre el valor general |

---

## Control de Calidad

| Tipo de costo | Descripción |
|---------------|-------------|
| **Costos de prevención** | Inversiones en formación y procesos que aseguran la calidad, minimizando riesgos de defectos |
| **Costos de fallas internas** | Defectos encontrados antes del envío |
| **Costos de fallas externas** | Problemas tras la venta |

---

## Funciones de la Ingeniería

| Función | Descripción |
|---------|-------------|
| **Traducción de requerimientos** | Traducir necesidades del mercado en especificaciones técnicas |
| **Diseño y documentación** | Diseñar y documentar cada aspecto del producto |
| **Soporte a producción** | Proporcionar apoyo continuo a los equipos de producción y comercialización |
| **Gestión de cambios** | Asegurar que cualquier cambio sea gestionado adecuadamente, manteniendo coherencia |

---

## Conexiones con Otros Temas

> [!tip] Relaciones clave
> - Ing. de Producto recibe las necesidades de [[01-Marketing|Marketing]] y las traduce en especificaciones que [[04-Ingenieria-de-Procesos|Procesos]] debe poder fabricar
> - El CVP de [[03-Ingenieria-de-Producto|Producto]] determina la configuración operativa en [[02-Administracion-de-Operaciones|Operaciones]]
> - La ingeniería concurrente requiere trabajo simultáneo con todas las áreas

---

## Fuente

- Clase 31/08: [[../Notas/clase 31-08]]
- Referencia HTML: `reference/003-ingenieria-producto.html` (backup en `_html-backups/`)
