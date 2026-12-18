---
tags:
  - probabilidad_estadistica
  - tipo/concepto
  - materia/probabilidad
  - unidad/5
date: 2026-08-12
status: activo
tipo: concepto
aliases:
  - "Estimación Puntual"
  - "Propiedades de Estimadores"
---

# Estimación Puntual

> [!info] Fuentes
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=265|Walpole p.265-275]] — Secciones 9.1-9.3: Inferencia estadística y métodos de estimación
> - [[90-Recursos-Generales/Walpole-Referencias|Referencias Walpole]]
> - Clase IUA: Propiedades de los buenos estimadores.pdf

---

## Conceptos

> [!definition] Estimador
> Función del estadístico que se utiliza para estimar un parámetro poblacional.
> $$\hat{\theta} = g(X_1, X_2, ..., X_n)$$
>
> **Ejemplo:** X̄ es un estimador de μ.

> [!definition] Estimación
> Valor numérico del estimador para una muestra concreta.
>
> **Ejemplo:** Si X̄ = 372.5, esa es la estimación puntual de μ.

> [!definition] Parámetro vs Estimador
> - **Parámetro (θ):** valor fijo pero desconocido de la población (μ, σ², p)
> - **Estimador (θ̂):** función de la muestra que intenta "adivinar" θ
> - **Estimación:** el valor concreto que obtenés al aplicar el estimador

---

## Propiedades de Buenos Estimadores

| Propiedad | Definición | Fórmula | ¿Qué significa? |
|-----------|------------|---------|------------------|
| **Insesgadez** | El valor esperado es el parámetro | $E(\hat{\theta}) = \theta$ | En promedio, acierta |
| **Consistencia** | Converge al parámetro | $\lim_{n\to\infty} V(\hat{\theta}) = 0$ | Con más datos, se mejora |
| **Eficiencia** | Menor varianza entre insesgados | $V(\hat{\theta}_1) < V(\hat{\theta}_2)$ | Es el más preciso |
| **Suficiencia** | Usa toda la información muestral | (ver teoría de suficiencia) | No desperdicia datos |

> [!important] ¿Por qué importan?
> - **Insesgadez:** Si el estimador tiene sesgo, siempre va a sobreestimar o subestimar en promedio
> - **Consistencia:** Con pocos datos puede ser impreciso, pero con muchos converge
> - **Eficiencia:** De todos los insesgados, elegí el de menor varianza

---

## Ejemplo: Comparación de Estimadores (Clase IUA)

> [!example] Tres estimadores para μ
> Datos: X₁, X₂, X₃ iid con media μ
>
> **Estimador 1:** $\hat{\mu}_1 = \frac{1}{3}X_1 + \frac{1}{3}X_2 + \frac{1}{3}X_3$
> - E(μ̂₁) = μ ✓ (insesgado)
> - V(μ̂₁) = σ²/3
>
> **Estimador 2:** $\hat{\mu}_2 = \frac{1}{9}X_1 + \frac{3}{9}X_2 + \frac{5}{9}X_3$
> - E(μ̂₂) = μ ✓ (insesgado)
> - V(μ̂₂) = (1/81 + 9/81 + 25/81)σ² = 35σ²/81
>
> **Estimador 3:** $\hat{\mu}_3 = \frac{6}{10}X_1 + \frac{4}{10}X_3$
> - E(μ̂₃) = μ ✓ (insesgado)
> - V(μ̂₃) = (36/100 + 16/100)σ² = 52σ²/100
>
> **Conclusión:** μ̂₁ es el más eficiente (menor varianza).
>
> **¿Por qué?** Porque le da el **mismo peso** a cada observación. Es el promedio simple.

---

## Estimadores Comunes

| Parámetro | Estimador insesgado | ¿Por qué es insesgado? |
|-----------|---------------------|------------------------|
| μ | $\bar{X} = \frac{1}{n}\sum X_i$ | E(X̄) = μ (siempre) |
| σ² | $S^2 = \frac{1}{n-1}\sum(X_i-\bar{X})^2$ | E(S²) = σ² (con n-1) |
| p | $\hat{P} = \frac{X}{n}$ | E(P̂) = p |

> [!warning] Varianza muestral
> **No** uses $S^2 = \frac{1}{n}\sum(X_i-\bar{X})^2$ (dividido por n). Esa tiene sesgo. Usá siempre **n-1** en el denominador.

---

## Ejemplo Resuelto

> [!example] Estimar la media
> Una muestra de 25 observaciones da X̄ = 372.5 y s = 15.
>
> **Estimación puntual de μ:** μ̂ = X̄ = **372.5**
>
> **¿Es insesgado?** Sí, porque E(X̄) = μ siempre.
>
> **¿Es consistente?** Sí, porque V(X̄) = σ²/n → 0 cuando n→∞.

---

## Enlaces Relacionados

- [[05-Estimacion/02-Intervalos-de-Confianza]] - Intervalos de confianza
- [[04-Distribuciones-Muestrales/01-Estadisticos]] - Estadísticos
- [[00-MOC-Probabilidad-y-Estadistica]] - Volver al MOC