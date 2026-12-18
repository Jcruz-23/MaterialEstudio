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
  - "Distribución Normal"
  - "Campana de Gauss"
  - "Normal Estándar"
---

# Distribución Normal

> [!info] Fuentes
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=172|Walpole p.171-182]] — Secciones 6.2-6.4: Distribución normal y áreas bajo la curva
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=176|Walpole p.182-188]] — Sección 6.5: Aproximación normal a la binomial
> - [[90-Recursos-Generales/Walpole-Referencias|Referencias Walpole]]
> - Clase IUA: IUA PROPIEDADES DE LA NORMAL-Aproximaciones.pptx.pdf

---

## Definición

> [!definition] Normal
> $$X \sim N(\mu, \sigma^2)$$
>
> Es la distribución más importante en estadística. Aparece naturalmente en muchos fenómenos y es la base de la inferencia estadística.

![[ZCapturas/Pasted image 20260908112201.png]]

### Fórmula
$$f(x) = \frac{1}{\sigma\sqrt{2\pi}} e^{-\frac{(x-\mu)^2}{2\sigma^2}}, \quad -\infty < x < \infty$$

**¿Por qué es tan importante?**
1. Muchos fenómenos naturales son aproximadamente normales (altura, peso, errores de medición)
2. El TLC dice que las medias muestrales son normales
3. Es la base de casi todas las pruebas e intervalos de confianza

---

## Propiedades

1. **Simétrica** alrededor de μ → la media, mediana y moda coinciden
2. **Media = Mediana = Moda = μ**
3. **Área total = 1** (como toda distribución de densidad)
4. **Asintótica** al eje X (se acerca pero nunca toca)
5. Determinada完全mente por μ y σ

| Parámetro | Efecto |
|-----------|--------|
| μ | Ubicación: mueve la campana a la derecha o izquierda |
| σ | Forma: campana angosta (σ chica) o ancha (σ grande) |

---

## Normal Estándar

> [!definition] Estandarización
> Toda Normal se puede convertir a la **Normal estándar** Z ~ N(0,1):
> $$Z = \frac{X - \mu}{\sigma} \sim N(0, 1)$$
>
> **¿Para qué?** Para usar la **tabla Z** y calcular probabilidades sin necesitar una tabla distinta para cada μ y σ.

### Tabla Z
Permite calcular probabilidades usando la distribución estándar.

**Cómo usarla:**
1. Calcular Z = (x - μ) / σ
2. Buscar Z en la tabla (la fila da los dos primeros decimales, la columna el tercero)
3. La tabla da Φ(z) = P(Z ≤ z)

**Trucos:**
- Φ(-z) = 1 - Φ(z) (por simetría)
- P(Z > z) = 1 - Φ(z)
- P(a < Z < b) = Φ(b) - Φ(a)

---

## Regla Empírica Tchebychef (68-95-99.7)

```
         34.1%  34.1%
       ┌──────┬──────┐
       │      │      │
  13.6%│      │      │13.6%
┌──────┤      │      ├──────┐
│      │      │      │      │
│ 2.1% │      │      │      │ 2.1%
├──────┼──────┼──────┼──────┤
μ-3σ  μ-2σ    μ    μ+2σ  μ+3σ
```

| Rango | Porcentaje | Uso práctico |
|-------|------------|--------------|
| μ ± 1σ | 68.27% | Valores "típicos" |
| μ ± 2σ | 95.45% | Valores "inusuales" |
| μ ± 3σ | 99.73% | Valores "raros" (outliers) |

**esta regla solo funciona con el modelo "Normal".**

**¿Cuándo usarla?** Para hacer estimaciones rápidas. Ej: si μ=100, σ=15, el 95% de los datos está entre 70 y 130.

---

## Ejemplo Resuelto

> [!example] Alturas de mujeres
> X ~ N(165, 36), σ=6 cm
> ¿P(X > 175)?
>
> Z = (175 - 165)/6 = 1.67
>
> P(Z > 1.67) = 1 - Φ(1.67) = 1 - 0.9525 = **0.0475**
>
> Solo el 4.75% de las mujeres miden más de 175 cm.

---

## Ejemplo Resuelto 2

> [!example] Peso de paquetes
> X ~ N(500, 2500), σ=50g
>
> **a) ¿P(X > 560)?**
> Z = (560-500)/50 = 1.2
> P(Z > 1.2) = 1 - 0.8849 = **0.1151**
>
> **b) ¿P(480 < X < 530)?**
> Z₁ = (480-500)/50 = -0.4
> Z₂ = (530-500)/50 = 0.6
> P(-0.4 < Z < 0.6) = Φ(0.6) - Φ(-0.4) = 0.7257 - 0.3446 = **0.3811**
>
> **c) ¿Qué peso define el 10% más pesado?**
> Necesitamos x tal que P(X > x) = 0.10, es decir P(Z > z) = 0.10
> z = 1.28 (de la tabla Z inversa)
> x = μ + zσ = 500 + 1.28(50) = **564 gramos**

---

## Importancia

> [!note] Teorema Central del Límite
> La Normal aparece como límite de muchas distribuciones y en muestras grandes.
>
> Esto significa que aunque los datos individuales no sean normales, las **medias muestrales** sí lo son (para n grande).

---

## Resumen Visual

```mermaid
graph TD
    N["Normal N(μ, σ²)"] --> Z["Estandarizar: Z = (X-μ)/σ"]
    Z --> T["Tabla Z → Φ(z) = P(Z ≤ z)"]
    T --> P["Calcular probabilidades"]
    N --> RE["Regla 68-95-99.7"]
    RE --> R["Estimaciones rápidas"]
```

---

## Enlaces Relacionados

- [[03-Modelos-de-Probabilidad/05-Aproximaciones-a-la-Normal]] - Aproximaciones
- [[04-Distribuciones-Muestrales/03-Teorema-Central-del-Limite]] - TLC
- [[00-MOC-Probabilidad-y-Estadistica]] - Volver al MOC