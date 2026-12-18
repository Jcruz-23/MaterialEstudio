---
tags:
  - probabilidad_estadistica
  - tipo/concepto
  - materia/probabilidad
  - unidad/4
date: 2026-08-12
status: activo
tipo: concepto
aliases:
  - "Teorema Central del Límite"
  - "TLC"
---

# Teorema Central del Límite

> [!info] Fuentes
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=233|Walpole p.245-255]] — Secciones 8.3-8.4: Teorema central del límite
> - [[90-Recursos-Generales/Walpole-Referencias|Referencias Walpole]]

---

## Enunciado

> [!theorem] TLC
> Si $X_1, X_2, ..., X_n$ son iid con media μ y varianza σ², entonces para **n grande**:
> $$Z = \frac{\bar{X} - \mu}{\sigma/\sqrt{n}} \approx N(0, 1)$$
>
> **¿Qué dice?** Sin importar la distribución original, la **media muestral** se aproxima a una Normal para n suficientemente grande.

---

## Importancia

> [!note] Aplicación fundamental
> Permite hacer inferencia sobre la media **sin conocer** la distribución poblacional.
>
> **Ejemplo:** No sabés si las alturas de una población son Normales, pero si tomás muestras de n=36, la media de esas muestras será aproximadamente Normal. Esto te permite construir intervalos de confianza y hacer pruebas de hipótesis.

---

## Condición de Aplicación

**Regla práctica:** n ≥ 30

| Población | n mínimo recomendado | Razón |
|-----------|---------------------|-------|
| Normal | Cualquier n | X̄ es Normal exacta |
| Simétrica, unimodal | n ≥ 15 | Converge rápido |
| Asimétrica | n ≥ 30 | Converge más lento |
| Muy asimétrica | n ≥ 50 | Puede necesitar más |

> [!tip] ¿Cómo saber si n es suficiente?
> Si la distribución original es "más Normal" (simétrica, unimodal), n puede ser menor. Si es muy asimétrica o tiene outliers, necesitás n más grande.

---

## Ejemplo Resuelto

> [!example] Peso de paquetes
> μ = 500g, σ = 50g, n = 36
>
> ¿P(X̄ > 510)?
>
> **Paso 1:** Identificar distribución de X̄
> X̄ ~ N(μ, σ²/n) = N(500, 2500/36) = N(500, 69.44)
>
> **Paso 2:** Estandarizar
> Z = (510 - 500)/(50/√36) = 10/8.33 = 1.2
>
> **Paso 3:** Buscar en tabla Z
> P(Z > 1.2) = 1 - 0.8849 = **0.1151** (11.51%)
>
> **Interpretación:** El 11.51% de las muestras de 36 paquetes tendrán un promedio mayor a 510g.

---

## Aproximación a Binomial (Walpole Ej. 5.54)

> [!example] Aproximación
> X ~ Bin(100, 0.5), ¿P(45 ≤ X ≤ 55)?
>
> **Paso 1:** Verificar condiciones
> np = 50 ≥ 5 ✓, nq = 50 ≥ 5 ✓
>
> **Paso 2:** Parámetros de la Normal
> μ = np = 50, σ = √(npq) = √25 = 5
>
> **Paso 3:** Corrección por continuidad
> P(44.5 ≤ X ≤ 55.5)
>
> **Paso 4:** Estandarizar
> Z₁ = (44.5-50)/5 = -1.1
> Z₂ = (55.5-50)/5 = 1.1
>
> **Paso 5:** Calcular
> P(-1.1 ≤ Z ≤ 1.1) = Φ(1.1) - Φ(-1.1) = 0.8643 - 0.1357 = **0.7286** (72.86%)

---

## Resumen

```
Población (cualquier forma)
        │
        │ n ≥ 30
        ▼
   X̄ ≈ N(μ, σ²/n)
        │
        │ estandarizar
        ▼
   Z ≈ N(0, 1)
```

**¿Qué significa en la práctica?**
1. Tomás una muestra de n≥30
2. Calculás X̄
3. Sabés que X̄ se distribuye aproximadamente Normal
4. Usás la tabla Z para calcular probabilidades

---

## Enlaces Relacionados

- [[04-Distribuciones-Muestrales/02-Distribucion-del-Promedio]] - Distribución de X̄
- [[04-Distribuciones-Muestrales/04-Distribuciones-Exactas]] - Distribuciones exactas
- [[00-MOC-Probabilidad-y-Estadistica]] - Volver al MOC