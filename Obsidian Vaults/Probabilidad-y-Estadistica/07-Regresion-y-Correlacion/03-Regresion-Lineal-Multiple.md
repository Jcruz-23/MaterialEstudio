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
  - "Regresión Lineal Múltiple"
  - "R² Ajustado"
---

# Regresión Lineal Múltiple

> [!info] Fuentes
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=443|Walpole p.443-460]] — Secciones 12.1-12.5: Modelo, estimación e inferencia
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=482|Walpole p.490-506]] — Sección 12.10: Residuales
> - [[90-Recursos-Generales/Walpole-Referencias|Referencias Walpole]]
> - Clase IUA: RMùltiple+ correlaciòn.pdf

---

## Modelo

> [!definition] Modelo Múltiple
> $$Y = \beta_0 + \beta_1 X_1 + \beta_2 X_2 + ... + \beta_k X_k + \varepsilon$$

---

## Coeficiente de Determinación

### R²
$$R^2 = 1 - \frac{SSE}{SST}$$

> [!warning] Problema
> R² **siempre** aumenta al agregar variables, aunque no sean significativas.

### R² Ajustado
$$R^2_{adj} = 1 - \frac{SSE/(n-k-1)}{SST/(n-1)}$$

> [!note] Ventaja
> Penaliza por agregar variables que no mejoran el modelo.

---

## Selección de Variables

| Criterio | Descripción |
|----------|-------------|
| **R² ajustado** | Maximizar |
| **Mallows Cp** | cp ≈ k+1 |
| **AIC/BIC** | Minimizar |

---

## Ejemplo

> [!example] Dos predictores
> Y = β₀ + β₁X₁ + β₂X₂ + ε
>
> Si R² = 0.85 y R²adj = 0.82:
> Las variables explican el 82% de la variabilidad (ajustado).

---

## Supuestos (mismos que RLS)

1. Linealidad
2. Independencia de errores
3. Homocedasticidad
4. Normalidad de errores
5. **No multicolinealidad** (nuevo)

---

## Enlaces Relacionados

- [[07-Regresion-y-Correlacion/02-Regresion-Lineal-Simple]] - RLS
- [[07-Regresion-y-Correlacion/01-Correlacion]] - Correlación
- [[00-MOC-Probabilidad-y-Estadistica]] - Volver al MOC