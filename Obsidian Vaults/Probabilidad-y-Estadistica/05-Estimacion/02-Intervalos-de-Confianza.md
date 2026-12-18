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
  - "Intervalos de Confianza"
  - "IC"
---

# Intervalos de Confianza

> [!info] Fuentes
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=269|Walpole p.275-290]] — Sección 9.4: Una muestra: estimación de la media
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=285|Walpole p.295-305]] — Sección 9.8: Dos muestras: diferencia entre medias
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=296|Walpole p.305-310]] — Sección 9.10: Estimación de una proporción
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=303|Walpole p.310-318]] — Sección 9.12: Estimación de la varianza
> - [[90-Recursos-Generales/Walpole-Referencias|Referencias Walpole]]

---

## Concepto

> [!definition] Intervalo de Confianza
> Rango de valores que contiene al parámetro con una probabilidad dada (1-α).
>
> $$\text{Estimador} \pm \text{Margen de error}$$
> 
> **¿Qué significa "95% de confianza"?** Si repitiéramos el muestreo muchas veces, el 95% de los intervalos construidos contendrían al parámetro real.
> 
> **MIENTRAS MAS AMPLITUD TENGA UN INTERVALO DE CONFIANZA -> MENOS PRECISIÓN**


---

## IC para la Media

### σ conocida (Normal o n grande)
$$\bar{x} \pm z_{\alpha/2} \cdot \frac{\sigma}{\sqrt{n}}$$

**¿Cuándo usarla?** Cuando conocés σ O cuando n ≥ 30 (por el TLC),

### σ desconocida (n < 30, Normal)
$$\bar{x} \pm t_{\alpha/2, n-1} \cdot \frac{s}{\sqrt{n}}$$

**¿Cuándo usarla?** Cuando **no conocés** σ y n < 30. Usás t de Student en lugar de Z.

> [!tip] ¿Por qué t en vez de Z?
> Porque con σ desconocida usás S como estimación, y eso agrega incertidumbre. La distribución t tiene colas más pesadas para compensar.

---

## IC para la Proporción

$$\hat{p} \pm z_{\alpha/2} \cdot \sqrt{\frac{\hat{p}(1-\hat{p})}{n}}$$

**Condiciones:** n·p̂ ≥ 5 y n·(1-p̂) ≥ 5

---

## IC para la Varianza

$$\frac{(n-1)s^2}{\chi^2_{\alpha/2}} \leq \sigma^2 \leq \frac{(n-1)s^2}{\chi^2_{1-\alpha/2}}$$

**¿Por qué es asimétrico?** Porque la distribución χ² no es simétrica.

---

## Tamaño de Muestra

Para estimar μ con error máximo E:
$$n = \left(\frac{z_{\alpha/2} \cdot \sigma}{E}\right)^2$$

**¿Para qué sirve?** Para saber cuántas observaciones necesitás **antes** de hacer el muestreo.

---


## Ejemplo Resuelto

> [!example] IC para media
> x̄ = 372.5, σ = 15, n = 25, α = 0.05
>
> **Paso 1:** Identificar el caso (σ conocida, n < 30 → usar Z)
>
> **Paso 2:** Buscar z₀.₀₂₅ = 1.96
>
> **Paso 3:** Calcular margen de error
> E = z·σ/√n = 1.96·15/√25 = 1.96·3 = 5.88
>
> **Paso 4:** Construir IC
> IC = 372.5 ± 5.88
> **IC = (366.62, 378.38)**
>
> **Interpretación:** Con 95% de confianza, la media poblacional está entre 366.62 y 378.38.

---

## Ejemplo Resuelto 2

> [!example] IC con σ desconocida
> x̄ = 50, s = 8, n = 16, α = 0.05
>
> **Paso 1:** σ desconocida, n < 30 → usar t de Student
>
> **Paso 2:** gl = n-1 = 15, t₀.₀₂₅,₁₅ = 2.131
>
> **Paso 3:** E = 2.131·8/√16 = 2.131·2 = 4.262
>
> **Paso 4:** IC = 50 ± 4.262 = **(45.74, 54.26)**

---

## Ejemplo Resuelto 3

> [!example] IC para proporción
> En una encuesta de 200 personas, 120 prefieren el producto A.
> p̂ = 120/200 = 0.60, α = 0.05
>
> **Paso 1:** Verificar condiciones: 200·0.6 = 120 ≥ 5 ✓, 200·0.4 = 80 ≥ 5 ✓
>
> **Paso 2:** E = 1.96·√(0.6·0.4/200) = 1.96·√0.0012 = 1.96·0.0346 = 0.0679
>
> **Paso 3:** IC = 0.60 ± 0.068 = **(0.532, 0.668)**

---

## Resumen: ¿Qué IC usar?

```mermaid
graph TD
    P["¿Qué parámetro estimás?"] --> M{"Media (μ)?"}
    M -->|"σ conocida o n≥30"| Z["IC = x̄ ± z·σ/√n"]
    M -->|"σ desconocida y n<30"| T["IC = x̄ ± t·s/√n"]
    P --> PR{"Proporción (p)?"}
    PR -->|"n grande"| PP["IC = p̂ ± z·√(p̂q̂/n)"]
    P --> V{"Varianza (σ²)?"}
    V --> CV["IC con χ²"]
```

grafico editado: 

```mermaid
graph TD

    A["INTERVALOS DE CONFIANZA<br/>¿Qué parámetro quiero estimar?"]

    A --> M{"MEDIA poblacional μ"}
    A --> P{"PROPORCIÓN poblacional p"}
    A --> V{"VARIANZA poblacional σ²<br/>o desvío σ"}

    %% =========================
    %% MEDIA
    %% =========================

    M --> MS{"¿σ poblacional es conocida?"}

    MS -->|"Sí"| MZ["Usar Z<br/><br/>IC(μ) = x̄ ± z(α/2) · σ/√n"]

    MS -->|"No"| MT["Usar t de Student<br/><br/>IC(μ) = x̄ ± t(α/2,n−1) · s/√n<br/><br/>gl = n − 1"]

    %% =========================
    %% PROPORCIÓN
    %% =========================

    P --> PC{"¿Se puede usar<br/>aproximación normal?"}

    PC -->|"Sí: np̂ ≥ 5 y n(1−p̂) ≥ 5"| PN["Usar Z<br/><br/>q̂ = 1 − p̂<br/><br/>IC(p) = p̂ ± z(α/2) · √(p̂q̂/n)"]

    PC -->|"No"| PE["Usar intervalo binomial exacto<br/><br/>No usar aproximación normal"]

    %% =========================
    %% VARIANZA
    %% =========================

    V --> VC["Usar χ²<br/><br/>gl = n − 1"]

    VC --> VI["IC(σ²) =<br/>[(n−1)s² / χ²(1−α/2) ;<br/>(n−1)s² / χ²(α/2)]"]

    VI --> VD["Si piden σ:<br/><br/>IC(σ) =<br/>[√Límite inferior ; √Límite superior]"]

    %% =========================
    %% NIVEL DE CONFIANZA
    %% =========================

    A --> C["Nivel de confianza"]

    C --> C90["90%<br/>α = 0.10<br/>α/2 = 0.05<br/>z = 1.645"]

    C --> C95["95%<br/>α = 0.05<br/>α/2 = 0.025<br/>z = 1.96"]

    C --> C99["99%<br/>α = 0.01<br/>α/2 = 0.005<br/>z = 2.576"]
```
