---
tags:
  - probabilidad_estadistica
  - tipo/concepto
  - materia/probabilidad
  - unidad/1
date: 2026-08-12
status: activo
tipo: concepto
aliases:
  - "Población y Muestra"
  - "Unidad 1"
---

# Población y Muestra

> [!info] Fuentes
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=1|Walpole p.1-34 Cap.1 Introducción]] — Cap. 1: Introducción a la estadística
> - [[90-Recursos-Generales/Walpole-Referencias|Referencias Walpole]]
> - Clase IUA: IUA-_PYE-CLASE_1-2_-U1.pdf

---

## Definiciones

### Población
> [!definition] Población
> Conjunto de todos los elementos sobre los cuales se desea recolectar información. Cada elemento es una **unidad de análisis**.

**Características:**
- Se define por la **variable** a estudiar
- Tiene un **comportamiento probabilístico**

### Muestra
> [!definition] Muestra
> Subconjunto de la población seleccionada para el estudio.

**Propiedades de una buena muestra:**
- **Homogénea:** elementos similares en la variable de interés
- **Representativa:** refleja las características de la población
- **Independiente:** selección de un elemento no afecta la selección de otro

---

## Tipos de Datos

| Escala | Tipo | Ejemplo |
|--------|------|---------|
| **Numérica** | Cuantitativa | Edad, peso, temperatura |
| **Categórica** | Cualitativa | Color, género, categoría |

### Variables Cuantitativas
- **Discretas:** valores enteros (0, 1, 2, ...)
- **Continuas:** cualquier valor en un rango (reales)
	
### Variables Cualitativas
- Categorías no numéricas
- Se codifican como números para análisis

---

## Ejemplo: Situación Problema

> [!example] Empresa "La Logística SA"
> Estudio de conformidad de clientes con 40 entregas:
> - Llegada tarde
> - Fluidez
> - Modales
> - Otros
> - Humedad

**Resultado:** Se identificaron reclamos por categorías para análisis descriptivo.

---

## Inferencia Estadística

```
Población → Muestra → Estadísticos → Inferencia
    μ, σ²        x̄, s²        (estimadores)     (conclusión)
```

> [!note] Relación con Probabilidad
> La inferencia se basa en la **teoría de probabilidad** para hacer afirmaciones sobre la población a partir de la muestra.

---

## Fórmulas Clave

| Concepto | Fórmula |
|----------|---------|
| Media muestral | $\bar{x} = \frac{1}{n}\sum_{i=1}^{n} x_i$ |
| Varianza muestral | $s^2 = \frac{1}{n-1}\sum_{i=1}^{n} (x_i - \bar{x})^2$ |

---

## Enlaces Relacionados

- [[01-Estadistica-Descriptiva/02-Tablas-de-Frecuencias]] - Organización de datos
- [[01-Estadistica-Descriptiva/04-Medidas-Resumen]] - Medidas de tendencia y dispersión
- [[00-MOC-Probabilidad-y-Estadistica]] - Volver al MOC