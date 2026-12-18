---
tags:
  - probabilidad_estadistica
  - tipo/concepto
  - materia/probabilidad
  - unidad/7
date: 2026-08-12
status: activo
tipo: concepto
aliases:
  - "Correlación"
  - "Coeficiente de Correlación"
---

# Correlación

> [!info] Fuentes
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=430|Walpole p.420-430]] — Sección 11.12: Correlación
> - [[90-Recursos-Generales/Walpole-Referencias|Referencias Walpole]]
> - Clase IUA: Correlaciòn y Reg lineal simple.pdf

---

## Covarianza

> [!definition] Covarianza
> La covarianza es una medida estadística que indica cómo varían conjuntamente dos variables cuantitativas, es decir, si tienden a aumentar o disminuir juntas.
### Parámetro poblacional
$$\sigma_{XY} = \frac{[(X-\mu_X)(Y-\mu_Y)]}{n}$$

### Estadístico muestral
$$S_{XY} = \frac{\sum(X_i-\bar{X})(Y_i-\bar{Y})}{n-1}$$  O

$$S_{XY} = \frac{1}{n-1}[\sum X_i Y_i -n\bar{X} \bar{Y}]$$
### Interpretación
| Valor          | Significado                                    |
| -------------- | ---------------------------------------------- |
| $$S_{XY} > 0$$ | Relación directa                               |
| $$S_{XY} < 0$$ | Relación inversa                               |
| $$S_{XY} = 0$$ | Sin relación lineal (X e Y son independientes) |

---

## Coeficiente de Correlación

> [!definition] Correlación
> Medida **relativa** de asociación lineal (sin dimensión).

### Parámetro poblacional
$$\rho = \frac{\sigma_{XY}}{\sigma_X \sigma_Y}$$

### Estadístico muestral
$$r = \frac{S_{XY}}{S_X S_Y}$$
Las dos tienen un rango de variacion de [-1,1]
### Interpretación
| Valor  | Asociación                                       |
| ------ | ------------------------------------------------ |
| r ≈ 1  | Lineal directa perfecta                          |
| r ≈ -1 | Lineal inversa perfecta                          |
| r ≈ 0  | Sin asociación lineal (X e Y son independientes) |


---
#### **Objetivo:**
Encontrar la recta que mejor represente la relación lineal existente entre los mismos.

---
## Ejemplo (Clase IUA)

> [!example] r = 0.98
> Asociación lineal directa muy fuerte.
> El 96% de la variabilidad de Y se explica por X (r² = 0.96).

---

## Advertencia

> [!warning] Correlación ≠ Causalidad
> Una alta correlación no implica que X cause Y.

---

## Enlaces Relacionados

- [[07-Regresion-y-Correlacion/02-Regresion-Lineal-Simple]] - Regresión lineal
- [[07-Regresion-y-Correlacion/03-Regresion-Lineal-Multiple]] - Regresión múltiple
- [[00-MOC-Probabilidad-y-Estadistica]] - Volver al MOC