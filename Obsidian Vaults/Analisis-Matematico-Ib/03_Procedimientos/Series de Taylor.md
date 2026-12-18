---
concepto_clave: "Series de Taylor"
tipo: "procedimiento"
dependencias:
  - "[[Series de Potencias]]"
  - "[[Derivada]]"
  - "[[Convergencia de Series]]"
aplicaciones:
  - "[[Aproximación de funciones]]"
  - "[[Límites (regla de L'Hôpital extendida)]]"
  - "[[EDOs - Soluciones en serie]]"
  - "[[Integrales sin primitiva elemental]]"
referencia_bibliografica_especifica: "Stewart 11.10, pp. 756-770"
dificultad: "media"
estado: "pendiente"
tags:
  - "series/taylor/definicion"
---

# Series de Taylor

## Definición

Serie de potencias que representa una función $f$ alrededor de $x = a$:

$$f(x) = \sum_{n=0}^\infty \frac{f^{(n)}(a)}{n!}(x - a)^n$$

**Caso especial Maclaurin** ($a = 0$):

$$f(x) = \sum_{n=0}^\infty \frac{f^{(n)}(0)}{n!} x^n$$

## Algoritmo

1. Calcular derivadas $f'(x), f''(x), \dots$ en el punto $a$
2. Evaluar $f^{(n)}(a)$ para cada $n$
3. Escribir la serie: $\sum \frac{f^{(n)}(a)}{n!}(x-a)^n$
4. Encontrar el radio de convergencia con [[Criterio de la Razón]]

## Series Comunes

| Función | Serie de Maclaurin | Converge |
|---------|-------------------|----------|
| $e^x$ | $\sum \frac{x^n}{n!}$ | $\mathbb{R}$ |
| $\sin x$ | $\sum (-1)^n \frac{x^{2n+1}}{(2n+1)!}$ | $\mathbb{R}$ |
| $\cos x$ | $\sum (-1)^n \frac{x^{2n}}{(2n)!}$ | $\mathbb{R}$ |
| $\frac{1}{1-x}$ | $\sum x^n$ | $\|x\| < 1$ |
| $\ln(1+x)$ | $\sum (-1)^{n+1} \frac{x^n}{n}$ | $-1 < x \leq 1$ |

## Dependencias

- [[Series de Potencias]] — entender el concepto de representación en serie
- [[Derivada]] — necesaria para calcular los coeficientes
- [[Criterio de la Razón]] — para encontrar el radio de convergencia

## 📖 Ver en el libro

- [[Recursos/Stewart_Ch11.pdf#page=64\|Stewart 11.10, p. 756]] — Series de Taylor y Maclaurin
- [[Recursos/POLINOMIOS DE TAYLOR-REGLA DE L´HOPITAL - CÁLCULO DE LÍMITES.pdf\|Guía: Taylor y L'Hôpital]]

## Conexiones

- **Concepto base:** [[Convergencia de Series]]
- **Aplicación:** [[Ej: Serie de Taylor de e^x]]
- **Técnica relacionada:** [[Series de Binomio]]
