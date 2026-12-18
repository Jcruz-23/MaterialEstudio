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
  - "Medidas Resumen"
  - "Medidas de Tendencia Central"
  - "Medidas de Dispersión"
---

# Medidas Resumen

> [!info] Fuentes
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=11|Walpole p.10-14]] — Sección 1.3: Medidas de localización
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=14|Walpole p.14-17]] — Sección 1.4: Medidas de variabilidad
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=135|Walpole p.111-142]] — Cap. 4: Esperanza matemática
> - [[90-Recursos-Generales/Walpole-Referencias|Referencias Walpole]]

---

## Medidas de Localización (Tendencia Central)

| Medida      | Fórmula                        | Cuándo usar                        |
| ----------- | ------------------------------ | ---------------------------------- |
| **Media**   | $\bar{x} = \frac{\sum x_i}{n}$ | Datos simétricos, sin atípicos     |
| **Mediana** | Valor central (50%)            | Datos con sesgo o atípicos         |
| **Moda**    | Valor más frecuente            | Variables cualitativas o discretas |

### Ejemplo
```
Datos: 2, 3, 5, 5, 7, 8, 10
Media = 40/7 ≈ 5.71
Mediana = 5
Moda = 5
```

---

## Medidas de Dispersión

| Medida              | Fórmula                                 | Descripción            |
| ------------------- | --------------------------------------- | ---------------------- |
| **Rango**           | $R = x_{max} - x_{min}$                 | Diferencia extrema     |
| **Varianza**        | $s^2 = \frac{\sum(x_i-\bar{x})^2}{n-1}$ | Dispersión promedio    |
| **Desvío estándar** | $s = \sqrt{s^2}$                        | Misma unidad que datos |
| **CV**              | $CV = \frac{s}{\bar{x}} \times 100\%$   | Dispersión relativa    |

### Ejemplo
```
Datos: 2, 3, 5, 5, 7, 8, 10
Rango = 10 - 2 = 8
s² = [(2-5.71)² + ... + (10-5.71)²] / 6 = 7.24
s = 2.69
CV = (2.69/5.71) × 100% = 47.1%
```

---

## Medidas de Forma

### Coeficiente de Asimetría de Pearson

$$As = \frac{3(\bar{x} - Me)}{s}$$

| Valor | Interpretación |
|-------|----------------|
| As ≈ 0 | Simétrica |
| As > 0 | Sesgo derecha |
| As < 0 | Sesgo izquierda |

### Curtosis
Mide el "aplanamiento" de la distribución.

| Tipo | Valor | Colas |
|------|-------|-------|
| Leptocúrtica | K > 3 | Pesadas |
| Mesocúrtica | K = 3 | Normales |
| Platicúrtica | K < 3 | Ligeras |

---

## Cuartiles y Diagrama de Caja

**Por qué se usan:** los cuartiles son medidas de posición (no centrales) que dividen los datos ordenados en 4 partes iguales, cada una con el 25% de las observaciones. Sirven para ver dispersión y detectar asimetría sin depender solo del promedio.

| Cuartil | % acumulado | Significado |
|---------|-------------|-------------|
| $Q_1$ | 25% | 25% de los datos está por debajo |
| $Q_2$ | 50% | Coincide con la mediana |
| $Q_3$ | 75% | 75% de los datos está por debajo |

### Cálculo de cuartiles (pasos)

1. Ordenar los datos de menor a mayor.
2. Marcar $x_{min}$ y $x_{max}$.
3. Calcular $Q_2$: si $n$ es impar, es el valor central; si es par, es el promedio de los dos valores centrales.
4. Calcular $Q_1$ y $Q_3$ de la misma forma pero usando cada mitad de datos que no se usó para $Q_2$.
5. Dibujar una recta numérica que cubra el rango de los datos.
6. Marcar los cuartiles y extender los "brazos" (bigotes) hasta $x_{min}$ y $x_{max}$.

### Diagrama de caja (Box-Plot)

```
x_min ├──[  Q1 | Q2 | Q3  ]──┤ x_max
```

La caja va de $Q_1$ a $Q_3$, con una línea interna en $Q_2$ (la mediana).

### Serie simple vs. datos agrupados

- Si $n \leq 30$ → **serie simple** (se trabajan los datos individuales)
- Si $n > 30$ → **datos agrupados** (se organizan en intervalos/clases)

---

## Teorema de Chebyshev (Walpole Cap. 4.4)

> [!theorem] Chebyshev
> Para **cualquier** distribución con media μ y varianza σ²:
> $$P(|X - \mu| < k\sigma) \geq 1 - \frac{1}{k^2}$$

| k | Mínimo % dentro de kσ |
|---|----------------------|
| 2 | 75% |
| 3 | 88.9% |
| 4 | 93.75% |

---

## Enlaces Relacionados

- [[01-Estadistica-Descriptiva/01-Tipos-de-Datos]] - Tipos de datos
- [[01-Estadistica-Descriptiva/05-Interpretacion-Graficos]] - Interpretación
- [[02-Probabilidad-y-Variables-Aleatorias/08-Esperanza-y-Varianza]] - Esperanza matemática
- [[00-MOC-Probabilidad-y-Estadistica]] - Volver al MOC