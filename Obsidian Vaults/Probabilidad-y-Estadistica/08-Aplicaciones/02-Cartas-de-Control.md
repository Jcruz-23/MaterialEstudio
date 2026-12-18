---
tags:
  - probabilidad_estadistica
  - tipo/concepto
  - materia/probabilidad
  - unidad/8
date: 2026-08-12
status: activo
tipo: concepto
aliases:
  - "Cartas de Control"
  - "X̄ y R"
---

# Cartas de Control

> [!info] Fuentes
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=695|Walpole p.695-700]] — Sección 17.4: Gráficas de control para variables
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=700|Walpole p.700-705]] — Sección 17.5: Gráficas de control para atributos
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=705|Walpole p.705-708]] — Sección 17.6: CUSUM
> - [[90-Recursos-Generales/Walpole-Referencias|Referencias Walpole]]
> - Clase IUA: Unidad-4-Control_de_Calidad(3).pdf

---

## Carta X̄ (Media)

### Límites de Control

$$LC_s = \bar{\bar{X}} + A_2 \bar{R}$$
$$LC_i = \bar{\bar{X}} - A_2 \bar{R}$$

### Valores de A₂

| n | A₂ |
|---|-----|
| 2 | 1.880 |
| 3 | 1.023 |
| 4 | 0.729 |
| 5 | 0.577 |

---

## Carta R (Rango)

### Límites de Control

$$LC_s = D_4 \bar{R}$$
$$LC_i = D_3 \bar{R}$$

### Valores de D₃ y D₄

| n | D₃ | D₄ |
|---|-----|-----|
| 2 | 0 | 3.267 |
| 3 | 0 | 2.574 |
| 4 | 0 | 2.282 |
| 5 | 0 | 2.114 |

---

## Ejemplo

> [!example] 5 muestras de n=4
>
> | Muestra | X̄ | R |
> |---------|---|---|
> | 1 | 10.2 | 0.5 |
> | 2 | 9.8 | 0.4 |
> | 3 | 10.0 | 0.6 |
> | 4 | 10.1 | 0.3 |
> | 5 | 9.9 | 0.5 |
>
> X̄̄ = 10.0, R̄ = 0.46
>
> LC X̄ = 10.0 ± 0.577(0.46) = 10.0 ± 0.265
> **LC = (9.735, 10.265)**

---

## CUSUM

> [!note] CUSUM
> Acumula las desviaciones de la media objetivo. Más sensible a cambios pequeños.

---

## Enlaces Relacionados

- [[08-Aplicaciones/01-Control-de-Calidad]] - Control de calidad
- [[06-Pruebas-de-Hipotesis/01-Conceptos-y-Procedimiento]] - Conceptos
- [[00-MOC-Probabilidad-y-Estadistica]] - Volver al MOC