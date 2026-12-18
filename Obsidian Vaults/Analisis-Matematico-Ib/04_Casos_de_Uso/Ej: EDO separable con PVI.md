---
concepto_clave: "EDO separable con valor inicial"
tipo: "caso_uso"
dependencias:
  - "[[Método de Separación de Variables]]"
  - "[[EDO - Conceptos Básicos]]"
  - "[[Integral Indefinida]]"
aplicaciones:
  - "[[Problemas de valor inicial]]"
referencia_bibliografica_especifica: "Stewart 9.3, pp. 606-614"
dificultad: "facil"
estado: "pendiente"
tags:
  - "edo/ejemplos/separable"
---

# Ej: EDO separable con PVI

## Problema

Resolver: $\frac{dy}{dx} = \frac{x}{y}$, con $y(0) = 2$

## Solución

**Paso 1 - Separar:** $y\,dy = x\,dx$

**Paso 2 - Integrar:** $\int y\,dy = \int x\,dx$
$$\frac{y^2}{2} = \frac{x^2}{2} + C$$

**Paso 3 - Despejar:** $y^2 = x^2 + 2C$
$$y = \pm \sqrt{x^2 + K}$$  con $K = 2C$

**Paso 4 - PVI:** $y(0) = 2 \Rightarrow 2 = \sqrt{0 + K} \Rightarrow K = 4$
$$y = \sqrt{x^2 + 4}$$

## Procedimiento Usado

[[Método de Separación de Variables]] paso a paso.

## 📖 Ver en el libro

- [[Recursos/Stewart_Ch9.pdf#page=21\|Stewart 9.3, p. 606]] — Separación de variables

## Conexiones

- **Aplicación real:** [[Crecimiento y Decaimiento Exponencial]]
- **Variación:** [[Método del Factor Integrante]] para EDOs lineales
