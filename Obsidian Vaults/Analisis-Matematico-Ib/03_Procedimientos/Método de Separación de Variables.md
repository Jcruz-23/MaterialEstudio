---
concepto_clave: "Método de Separación de Variables"
tipo: "procedimiento"
dependencias:
  - "[[EDO - Conceptos Básicos]]"
  - "[[Integral Indefinida]]"
  - "[[Integración por sustitución]]"
aplicaciones:
  - "[[Crecimiento poblacional]]"
  - "[[Decaimiento radiactivo]]"
  - "[[Ley de enfriamiento]]"
referencia_bibliografica_especifica: "Stewart 9.3, pp. 606-614"
dificultad: "facil"
estado: "pendiente"
tags:
  - "edo/metodos/separable"
---

# Método de Separación de Variables

## Algoritmo

Para EDOs de la forma $\frac{dy}{dx} = g(x)h(y)$:

1. Separar variables: $\frac{dy}{h(y)} = g(x)\,dx$
2. Integrar ambos lados: $\int \frac{dy}{h(y)} = \int g(x)\,dx$
3. Despejar $y$ si es posible
4. Aplicar condición inicial (si es PVI)

## Fundamento Teórico

Se basa en que si $dy/dx = g(x)h(y)$, entonces la EDO es **separable**. La justificación usa la regla de la cadena al revés.

## Ejemplo Rápido

$$\frac{dy}{dx} = xy$$
Separando: $\frac{dy}{y} = x\,dx$
Integrando: $\ln|y| = \frac{x^2}{2} + C$
Despejando: $y = Ce^{x^2/2}$

## Dependencias

- [[EDO - Conceptos Básicos]] — orden, solución, PVI
- [[Integral Indefinida]] — todo el método se reduce a integrar

## 📖 Ver en el libro

- [[Recursos/Stewart_Ch9.pdf#page=21\|Stewart 9.3, p. 606]] — Separación de variables
- [[Recursos/ECUACIONES DIFERENCIALES.pdf\|Guía: Ecuaciones Diferenciales]]

## Conexiones

- **Aplicación clásica:** [[Crecimiento y Decaimiento Exponencial]]
- **Caso de uso:** [[Ej: EDO separable con PVI]]
- **Procedimiento relacionado:** [[Método del Factor Integrante]] (para EDOs lineales no separables)
