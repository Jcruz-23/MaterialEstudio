---
tags:
  - probabilidad_estadistica
  - tipo/concepto
  - materia/probabilidad
  - unidad/2
date: 2026-08-12
status: activo
tipo: concepto
aliases:
  - "Esperanza Matemática"
  - "Varianza"
  - "Valor Esperado"
---

# Esperanza y Varianza

> [!info] Fuentes
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=111|Walpole p.111-118]] — Sección 4.1: Media de una variable aleatoria
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=119|Walpole p.118-128]] — Sección 4.2: Varianza y covarianza
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=135|Walpole p.135-142]] — Sección 4.4: Teorema de Chebyshev
> - [[90-Recursos-Generales/Walpole-Referencias|Referencias Walpole]]

---

## Esperanza Matemática (Media)

La esperanza es el **valor promedio** que esperaríamos obtener si repitiéramos el experimento infinitas veces.

### Para variables discretas
$$E(X) = \mu = \sum_{i} x_i \cdot P(X = x_i)$$

**Ejemplo:** Dado justo
E(X) = 1(1/6) + 2(1/6) + 3(1/6) + 4(1/6) + 5(1/6) + 6(1/6) = 21/6 = **3.5**

> [!note] ¿3.5 si el dado solo da enteros?
> Sí. La esperanza es un valor **teórico promedio**. No tiene que ser un valor que pueda salir. Es lo que promediarías en infinitos lanzamientos.

### Para variables continuas
$$E(X) = \mu = \int_{-\infty}^{\infty} x \cdot f(x) \, dx$$

---

## Varianza

La varianza mide **cuánto se "esparcen"** los valores de X alrededor de la media.

$$V(X) = \sigma^2 = E[(X - \mu)^2] = E(X^2) - [E(X)]^2$$

### ¿Por qué se usa E(X²) - [E(X)]²?
Es la fórmula de cálculo, más práctica que la definición. Se deriva de expandir E[(X-μ)²].

### Desvío Estándar
$$\sigma = \sqrt{V(X)}$$

**¿Por qué el desvío?** Tiene las **mismas unidades** que X, lo que lo hace más fácil de interpretar. Si X está en kilogramos, σ también. V(X) estaría en kg², que no es intuitive.

**Ejemplo:** Si σ = 2 kg, significa que los valores típicos se desvían ~2 kg de la media.

---

## Propiedades

Con $a,b \in \mathbb{R}$ constantes, $X,Y$ variables aleatorias:

| Propiedad | Esperanza | Varianza |
|-----------|-----------|----------|
| Constante | $E(a) = a$ | $V(a) = 0$ |
| Linealidad | $E(aX + b) = aE(X) + b$ | $V(aX + b) = a^2 V(X)$ |
| Suma | $E(X + Y) = E(X) + E(Y)$ | $V(X + Y) = V(X) + V(Y)$ **solo si X, Y independientes** |

> [!important] Condición de independencia
> $V(X+Y) = V(X) + V(Y)$ es válida **únicamente** cuando $X$ e $Y$ son independientes. En general: $V(X+Y) = V(X) + V(Y) + 2Cov(X,Y)$.

**Por qué se usan:** estas propiedades permiten calcular esperanza/varianza de combinaciones lineales de variables sin tener que recalcular todo desde cero.

### ¿Por qué E(aX+b) = aE(X)+b?

Porque la esperanza es **lineal**: E(X+Y) = E(X)+E(Y) siempre (no necesita independencia). Esto es una propiedad muy poderosa.

### ¿Por qué V(aX+b) = a²V(X)?

Porque la varianza mide **dispersión**. Si multiplicás todos los valores por a, la dispersión se multiplica por a². El +b no afecta porque es un corrimiento uniforme.

---

## Covarianza

$$Cov(X,Y) = E[(X-\mu_X)(Y-\mu_Y)] = E(XY) - E(X)E(Y)$$

**¿Qué mide?** Cómo **varían juntas** X e Y.

| Covarianza | Significado |
|------------|-------------|
| **Cov > 0** | Relación directa: cuando uno sube, el otro tiende a subir |
| **Cov < 0** | Relación inversa: cuando uno sube, el otro tiende a bajar |
| **Cov = 0** | Sin relación lineal |

**Limitación:** El valor de la covarianza depende de las unidades. No se puede comparar directamente entre pares de variables diferentes.

### Coeficiente de Correlación de Pearson

Para resolver la limitación de la covarianza:

$$\rho_{XY} = \frac{Cov(X,Y)}{\sigma_X \cdot \sigma_Y}, \quad -1 \leq \rho \leq 1$$

| Valor | Interpretación |
|-------|----------------|
| $\rho = 1$ | Correlación positiva perfecta (puntos en línea ascendente) |
| $0 < \rho < 1$ | Correlación positiva |
| $\rho = 0$ | Sin correlación lineal |
| $-1 < \rho < 0$ | Correlación negativa |
| $\rho = -1$ | Correlación negativa perfecta (puntos en línea descendente) |

> [!warning] Correlación ≠ Causalidad
> Dos variables pueden estar correlacionadas sin que una cause la otra. Ejemplo: el número de heladerías y los ahogamientos están correlacionados (ambos suben en verano), pero una no causa la otra.

---

## Ejemplo

> [!example] Dado justo
> X = resultado del dado
>
> E(X) = 1(1/6) + 2(1/6) + ... + 6(1/6) = 21/6 = **3.5**
>
> E(X²) = 1²(1/6) + 2²(1/6) + ... + 6²(1/6) = 91/6
>
> V(X) = 91/6 - (3.5)² = 91/6 - 12.25 = **2.917**
>
> σ = √2.917 = **1.708**

**Interpretación:** El valor promedio de un dado es 3.5, y los resultados típicos se desvían ~1.7 puntos de la media.

---

## Ejemplo 2

> [!example] Dos dados
> X = suma de dos dados
>
> **E(X):**
> E(X₁+X₂) = E(X₁) + E(X₂) = 3.5 + 3.5 = **7**
>
> **V(X):**
> Como los dados son independientes:
> V(X₁+X₂) = V(X₁) + V(X₂) = 2.917 + 2.917 = **5.833**
>
> σ = √5.833 = **2.415**

---

## Teorema de Chebyshev (Walpole 4.4)

**¿Para qué sirve?** Para DAR una cota mínima de probabilidad **sin conocer** la distribución de X. Solo necesitás μ y σ.

$$P(|X - \mu| < k\sigma) \geq 1 - \frac{1}{k^2}$$

| k | Mínimo % dentro de kσ | Máximo % fuera |
|---|----------------------|----------------|
| 2 | 75% | 25% |
| 3 | 88.9% | 11.1% |
| 4 | 93.75% | 6.25% |

**Ejemplo:** Si μ=50 y σ=5, al menos el 75% de los datos están entre 40 y 60 (50 ± 2·5).

> [!tip] ¿Cuándo se usa?
> Cuando **no sabés** qué distribución tiene X. Si sabés que es Normal, la regla empírica (68-95-99.7) es mucho más precisa. Chebyshev es un "último recurso" que funciona para **cualquier** distribución.

---

## Enlaces Relacionados

- [[02-Probabilidad-y-Variables-Aleatorias/07-Variables-Aleatorias]] - Variables aleatorias
- [[04-Distribuciones-Muestrales/01-Estadisticos]] - Estadísticos
- [[00-MOC-Probabilidad-y-Estadistica]] - Volver al MOC