---
tags:
  - probabilidad_estadistica
  - tipo/concepto
  - materia/probabilidad
  - unidad/3
date: 2026-08-12
status: activo
tipo: concepto
aliases:
  - "Distribución Exponencial"
  - "Tiempo entre eventos"
---

# Distribución Exponencial

> [!info] Fuentes
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=194|Walpole p.194-200]] — Sección 6.6: Distribución gamma y exponencial
> - [[90-Recursos-Generales/Walpole-Referencias|Referencias Walpole]]

---

## Definición

> [!definition] Exponencial
> Modela el **tiempo entre ocurrencias** en un proceso de Poisson.
> $$X \sim Exp(\lambda)$$
>
> **¿Cuándo usarla?** Cuando medís el tiempo o distancia entre eventos consecutivos: tiempo entre llegadas, tiempo de vida de un componente, distancia entre defectos.

X: tiempo o espacio entre éxito y éxito.

### Fórmula
$$f(x) = \lambda e^{-\lambda x}, \quad x \geq 0$$

### F.d.a.

Para una variable aleatoria $X$, la f.d.a. (usualmente denotada como $F(x)$) calcula la probabilidad de que la variable tome un valor menor o igual a un número determinado $x$:
$$F(x) = P[X \le x]$$
$$F(x) = 1 - e^{-\lambda x}$$

**¿Para qué sirve la f.d.a.?**
- $P(X \leq a) = F(a) = 1 - e^{-\lambda a}$
- $P(X > a) = 1 - F(a) = e^{-\lambda a}$
- $P(a < X \leq b) = F(b) - F(a)$


---

## Esperanza y Varianza

| Parámetro | Fórmula | Ejemplo (λ=2) |
|-----------|---------|---------------|
| **Media** | $E(X) = \frac{1}{\lambda}$ | 1/2 = 0.5 |
| **Varianza** | $V(X) = \frac{1}{\lambda^2}$ | 1/4 = 0.25 |

**¿Por qué 1/λ?** Si λ es la tasa de eventos por unidad de tiempo, 1/λ es el tiempo promedio entre eventos.

---

## Relación con Poisson

**Distribución de Poisson**

$x$: número de éxitos en un continuo de tiempo o espacio

Parámetro: $\lambda$

$$P(X = x) = \frac{\lambda^x e^{-\lambda}}{x!}$$

**Distribución Exponencial**

$x$: tiempo o espacio entre éxito y éxito

$$f(x) = \lambda e^{-\lambda x}, \quad x \ge 0$$

Parámetro: $\lambda$

$$E(X) = \frac{1}{\lambda} \quad \text{y} \quad V(X) = \frac{1}{\lambda^2}$$



> [!note] Conexión
> Si los eventos ocurren a razón de **λ por unidad de tiempo**, el tiempo entre eventos es $Exp(\lambda)$.
>
> **Ejemplo:** Si llegan 4 clientes por hora (λ=4 Poisson), el tiempo entre llegadas es Exponencial(4), con media 1/4 = 15 minutos.

---

## Propiedad de Falta de Memoria

$$P(X > s + t | X > s) = P(X > t)$$

El tiempo restante no depende de cuánto ha transcurrido.

**¿Qué significa?** Si ya esperaste 10 minutos y el evento no pasó, la probabilidad de esperar otros 5 más es la misma que si recién empezás a esperar.

**Ejemplo:** Si una bombilla Exponencial ya duró 1000 horas, la probabilidad de que dure 500 más es la misma que una bombilla nueva.

> [!warning] Solo para Exponencial
> Esta propiedad es **única** de la Exponencial. Otras distribuciones no la cumplen.

---

## Ejemplo Resuelto

> [!example] Tiempo de espera
> Llegadas promedio: 4 por hora (λ=4).
> ¿P(esperar más de 30 min = 0.5 h)?
>
> P(X > 0.5) = e⁻⁴·⁰·⁵ = e⁻² = **0.1353** (13.53%)

---

## Ejemplo Resuelto 2

> [!example] Vida de un componente
> La vida útil de un componente es Exponencial(λ=0.001) horas.
>
> **a) ¿Cuál es la vida media?**
> E(X) = 1/0.001 = **1000 horas**
>
> **b) ¿P(vive más de 1500 horas)?**
> P(X > 1500) = e⁻⁰·⁰⁰¹·¹⁵⁰⁰ = e⁻¹·⁵ = **0.2231** (22.31%)
>
> **c) ¿P(vive entre 500 y 1000 horas)?**
> P(500 < X < 1000) = F(1000) - F(500) = (1-e⁻¹) - (1-e⁻⁰·⁵)
> = e⁻⁰·⁵ - e⁻¹ = 0.6065 - 0.3679 = **0.2386** (23.86%)

---

## Ejemplo Resuelto 3

> [!example] Tiempo entre llamadas
> En un call center llegan 6 llamadas por minuto (λ=6 Poisson).
>
> **a) Tiempo promedio entre llamadas:**
> E(X) = 1/6 min = **10 segundos**
>
> **b) ¿P(menos de 5 segundos entre llamadas)?**
> 5 segundos = 5/60 = 0.0833 minutos
> P(X < 0.0833) = 1 - e⁻⁶·⁰·⁰⁸³³ = 1 - e⁻⁰·⁵ = 1 - 0.6065 = **0.3935**

---

## Resumen Exponencial

```mermaid
graph LR
    P["Proceso de Poisson<br/>λ eventos por tiempo"] --> E["Exponencial(λ)<br/>Tiempo entre eventos"]
    E --> M["Media = 1/λ"]
    E --> V["Varianza = 1/λ²"]
    E --> FM["Falta de memoria:<br/>P(X>s+t|X>s) = P(X>t)"]
```

---

## Enlaces Relacionados

- [[03-Modelos-de-Probabilidad/02-Poisson]] - Distribución Poisson
- [[03-Modelos-de-Probabilidad/04-Normal]] - Distribución normal
- [[00-MOC-Probabilidad-y-Estadistica]] - Volver al MOC