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
  - "Estadísticos"
  - "Muestra Aleatoria"
---

# Estadísticos

> [!info] Fuentes
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=225|Walpole p.225-232]] — Sección 8.1: Muestreo aleatorio
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=227|Walpole p.232-240]] — Sección 8.2: Algunos estadísticos importantes
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=128|Walpole p.128-135]] — Sección 4.3: Medias y varianzas de combinaciones lineales
> - [[90-Recursos-Generales/Walpole-Referencias|Referencias Walpole]]

---

## Muestra Aleatoria

> [!definition] Muestra Aleatoria Simple
> $X_1, X_2, ..., X_n$ son variables aleatorias independientes con la misma distribución (iid).
>
> **¿Por qué iid?** Porque cada observación se obtiene de la misma forma y no depende de las demás. Esto permite usar las propiedades de E y V.

---

## Estadístico

> [!definition] Estadístico
> Función de la muestra **sin parámetros desconocidos**.
> $$T = g(X_1, X_2, ..., X_n)$$
>
> **¿Por qué importa?** Porque el estadístico es el punto de partida para la inferencia: lo calculás de la muestra y lo usás para estimar o probar cosas sobre la población.

---

## Estadísticos Importantes

| Estadístico | Fórmula | Estima | ¿Por qué esa fórmula? |
|-------------|---------|--------|------------------------|
| Media muestral | $\bar{X} = \frac{1}{n}\sum X_i$ | μ | Es el promedio natural |
| Varianza muestral | $S^2 = \frac{1}{n-1}\sum(X_i-\bar{X})^2$ | σ² | Dividimos por n-1 para que sea insesgada |
| Proporción muestral | $\hat{P} = \frac{X}{n}$ | p | Proporción de éxitos |

> [!important] ¿Por qué n-1 en la varianza?
> Si dividimos por n, la varianza muestral **subestima** la poblacional en promedio (sesgo). Dividir por n-1 corrige esto y hace que E(S²) = σ².

---

## Combinaciones Lineales

$$Y = a_1X_1 + a_2X_2 + ... + a_nX_n$$

### Propiedades

| Propiedad | Fórmula | Condición |
|-----------|---------|-----------|
| Media | $E(Y) = \sum a_i E(X_i)$ | Siempre vale |
| Varianza | $V(Y) = \sum a_i^2 V(X_i)$ | Solo si X_i son **independientes** |

**¿Por qué a² en la varianza?** Porque V(aX) = a²V(X). El coeficiente se eleva al cuadrado.

---

## Ejemplo (Walpole Ej. 5.69)

> [!example] Combinación lineal
> Si X₁, X₂, X₃ son iid con media 10 y varianza 4:
>
> Y = 0.2X₁ + 0.3X₂ + 0.5X₃
>
> E(Y) = 0.2(10) + 0.3(10) + 0.5(10) = **10**
>
> V(Y) = (0.2)²(4) + (0.3)²(4) + (0.5)²(4) = 0.04(4) + 0.09(4) + 0.25(4) = 1.56

---

## Ejemplo 2

> [!example] Diferencia de medias
> X₁ ~ N(μ₁, σ₁²) y X₂ ~ N(μ₂, σ₂²), independientes.
> Y = X₁ - X₂
>
> E(Y) = μ₁ - μ₂
> V(Y) = σ₁² + σ₂² (¡no se restan las varianzas!)
>
> **¿Por qué?** Porque V(-X₂) = (-1)²V(X₂) = V(X₂). La resta se convierte en suma de varianzas.

---

## Distribuciones de Muestreo

> [!note] Distribución Muestral
> Distribución del estadístico sobre **todas las posibles muestras** del mismo tamaño n.
>
> **Ejemplo:** Si podés tomar todas las muestras posibles de tamaño n=5 de una población, y calculás X̄ en cada una, la distribución de esos X̄ es la distribución muestral de la media.

---

## Resumen

```mermaid
graph TD
    M["Muestra X₁,...,Xₙ iid"] --> E["Estadísticos"]
    E --> X["X̄ = media muestral → estima μ"]
    E --> S["S² = varianza muestral → estima σ²"]
    E --> P["P̂ = proporción → estima p"]
    X --> DM["Distribución muestral de X̄"]
    DM --> TLC["TLC → X̄ ≈ Normal para n grande"]
```

---

## Enlaces Relacionados

- [[04-Distribuciones-Muestrales/02-Distribucion-del-Promedio]] - Distribución de X̄
- [[04-Distribuciones-Muestrales/03-Teorema-Central-del-Limite]] - TLC
- [[00-MOC-Probabilidad-y-Estadistica]] - Volver al MOC