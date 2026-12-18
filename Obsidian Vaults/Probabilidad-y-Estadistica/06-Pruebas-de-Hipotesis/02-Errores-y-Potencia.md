---
tags:
  - probabilidad_estadistica
  - tipo/concepto
  - materia/probabilidad
  - unidad/6
date: 2026-08-12
status: activo
tipo: concepto
aliases:
  - "Errores Tipo I y II"
  - "Potencia"
  - "Curva OC"
---

# Errores y Potencia

> [!info] Fuentes
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=321|Walpole p.330-340]] — Secciones 10.1-10.3: Errores tipo I y II, potencia
> - [[90-Recursos-Generales/Walpole-Referencias|Referencias Walpole]]
> - Clase IUA: Funciòn de potencia y curva OC.pdf

---

## Error Tipo I (α)

> [!definition] Error Tipo I
> Rechazar H₀ cuando es **verdadera**.
> $$\alpha = P(\text{rechazar } H_0 | H_0 \text{ es verdadera})$$

---

## Error Tipo II (β)

> [!definition] Error Tipo II
> No rechazar H₀ cuando es **falsa**.
> $$\beta = P(\text{no rechazar } H_0 | H_0 \text{ es falsa})$$

---

## Potencia

> [!definition] Potencia
> Probabilidad de rechazar H₀ cuando es falsa.
> $$\text{Potencia} = 1 - \beta$$

---

## Curva OC (Operating Characteristic)

Gráfico de **β** (probabilidad de no rechazar H₀) versus el valor real del parámetro.

```
β
1.0 ┤●●●●●●●○○○○○○○○○○○
    │          ○○○○○○○○○
    │               ○○○○○
    │                    ○○○
0.0 ┤                       ○○○○○○○
    └────────────────────────────────→ μ
        μ₀    μ₁    μ₂    μ₃
```

---

## Relación α y β

> [!note] Compromiso
> Para n fija: si disminuyes α, aumentas β (y viceversa).

**Solución:** Aumentar **n** para reducir ambos.

---

## Enlaces Relacionados

- [[06-Pruebas-de-Hipotesis/01-Conceptos-y-Procedimiento]] - Conceptos
- [[06-Pruebas-de-Hipotesis/03-Prueba-de-Media]] - Prueba de media
- [[00-MOC-Probabilidad-y-Estadistica]] - Volver al MOC