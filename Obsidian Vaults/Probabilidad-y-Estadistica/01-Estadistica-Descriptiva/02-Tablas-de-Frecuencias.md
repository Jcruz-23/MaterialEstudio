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
  - "Tablas de Frecuencia"
  - "Frecuencias"
---
 
# Tablas de Frecuencias

> [!info] Fuentes
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=7|Walpole p.7-10 Sec.1.2 Muestreo]] — Sección 1.2: Procedimientos de muestreo
> - [[90-Recursos-Generales/Walpole-Referencias|Referencias Walpole]]

---

## Definición

> [!definition] Tabla de Frecuencias
> Forma de organizar datos para mostrar la cantidad de veces que aparece cada valor o categoría.

---

## Tipos de Tablas

### 1. Variable Cualitativa
| Categoría | Frecuencia | Frecuencia Relativa |
|-----------|------------|---------------------|
| Llegada tarde | 15 | 0.375 |
| Modales | 12 | 0.300 |
| Fluidez | 5 | 0.125 |
| Otros | 3 | 0.075 |
| Humedad | 2 | 0.050 |
| **Total** | **40** | **1.000** |

### 2. Variable Discreta (Serie Simple)
Para datos sin repeticiones significativas.

### 3. Datos Agrupados (Intervalos)
Para datos continuos o con muchos valores distintos.

| Intervalo | Marca central | Frecuencia |
|-----------|---------------|------------|
| [0, 10) | 5 | 8 |
| [10, 20) | 15 | 12 |
| [20, 30) | 25 | 15 |

---

## Fórmulas

| Símbolo | Significado | Fórmula |
|---------|-------------|---------|
| $f_i$ | Frecuencia absoluta | Conteo de casos |
| $f_r$ | Frecuencia relativa | $f_r = f_i / n$ |
| $F_i$ | Frecuencia absoluta acumulada | Suma acumulada de $f_i$ |
| $F_r$ | Frecuencia relativa acumulada | Suma acumulada de $f_r$ |
| $m_i$ | Marca de clase | $m_i = \frac{L_i + L_{i+1}}{2}$ |

### Serie simple vs. datos agrupados

- Si $n \leq 30$ → **serie simple** (se trabaja con cada valor individual)
- Si $n > 30$ → **datos agrupados** (se organizan en intervalos/clases)

**Cómo armar la tabla:** se arma con las categorías (cualitativas) o valores (cuantitativas discretas) en filas, y se calcula cada columna en orden ($f_i \to f_r \to F_i \to F_r$).

---

## Enlaces Relacionados

- [[01-Estadistica-Descriptiva/01-Tipos-de-Datos]] - Tipos de datos
- [[01-Estadistica-Descriptiva/03-Graficos]] - Representación gráfica
- [[00-MOC-Probabilidad-y-Estadistica]] - Volver al MOC