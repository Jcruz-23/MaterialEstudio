---
concepto_clave: "Serie de Taylor de e^x"
tipo: "caso_uso"
dependencias:
  - "[[Series de Taylor]]"
  - "[[Derivada]]"
  - "[[Criterio de la Razón]]"
aplicaciones:
  - "[[Aproximación de e^x cerca de 0]]"
  - "[[Cálculo de e con alta precisión]]"
referencia_bibliografica_especifica: "Stewart 11.10, pp. 756-770"
dificultad: "facil"
estado: "pendiente"
tags:
  - "series/taylor/ejemplos"
---

# Ej: Serie de Taylor de $e^x$

## Problema

Encontrar la serie de Maclaurin de $f(x) = e^x$ y su radio de convergencia.

## Solución

Derivadas: $f^{(n)}(x) = e^x$ → $f^{(n)}(0) = 1$ para toda $n$.

$$e^x = \sum_{n=0}^\infty \frac{1}{n!} x^n = 1 + x + \frac{x^2}{2!} + \frac{x^3}{3!} + \dots$$

**Radio de convergencia** con [[Criterio de la Razón]]:

$$L = \lim_{n\to\infty} \left|\frac{x^{n+1}/(n+1)!}{x^n/n!}\right| = \lim_{n\to\infty} \frac{|x|}{n+1} = 0 < 1$$

Converge para **todo** $x \in \mathbb{R}$.

## Aplicación

Aproximar $e^{0.5}$ usando los primeros 5 términos:

$$e^{0.5} \approx 1 + 0.5 + \frac{0.25}{2} + \frac{0.125}{6} + \frac{0.0625}{24} \approx 1.64844$$

Valor real: $e^{0.5} \approx 1.64872$ (error $< 0.0003$)

## 📖 Ver en el libro

- [[Recursos/Stewart_Ch11.pdf#page=64\|Stewart 11.10, p. 756]] — Series de Taylor

## Conexiones

- **Procedimiento usado:** [[Series de Taylor]]
- **Criterio usado:** [[Criterio de la Razón]]
- **Serie similar:** [[Sen(x) series de Maclaurin]]
