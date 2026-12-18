---
concepto_clave: "Fracciones Parciales"
tipo: "procedimiento"
dependencias:
  - "[[Integración de funciones racionales]]"
  - "[[Factorización de polinomios]]"
  - "[[Raíces de polinomios]]"
aplicaciones:
  - "[[EDOs lineales no homogéneas]]"
  - "[[Transformada de Laplace]]"
  - "[[Sistemas de control]]"
referencia_bibliografica_especifica: "Stewart 7.4, pp. 478-485"
dificultad: "media"
estado: "pendiente"
tags:
  - "calculo/integrales/tecnicas/fracciones-parciales"
---

# Fracciones Parciales

## Algoritmo

1. **Verificar grado:** Si $\deg(P) \geq \deg(Q)$, dividir primero
2. **Factorizar $Q(x)$** en factores lineales y/o cuadráticos irreducibles
3. **Escribir la descomposición** según el tipo de factores:

| Factor en $Q(x)$ | Término en la descomposición |
|------------------|------------------------------|
| $(ax + b)$ | $\frac{A}{ax + b}$ |
| $(ax + b)^k$ | $\frac{A_1}{ax+b} + \frac{A_2}{(ax+b)^2} + \dots$ |
| $(ax^2 + bx + c)$ | $\frac{Ax + B}{ax^2 + bx + c}$ |
| $(ax^2 + bx + c)^k$ | $\frac{A_1x+B_1}{ax^2+bx+c} + \dots$ |

4. **Resolver** para las constantes $A, B, \dots$
5. **Integrar** cada término por separado

## Fundamento Teórico

Se basa en la [[Factorización de polinomios]] y en que toda función racional propia se puede descomponer en suma de fracciones simples (álgebra lineal).

## Dependencias

- [[Factorización de polinomios]] — necesario para el paso 2
- [[Sistemas de ecuaciones lineales]] — necesario para el paso 4
- [[Integral de 1/(ax+b)]] — integración de términos simples

## 📖 Ver en el libro

- [[Recursos/Stewart_Ch7.pdf#page=21\|Stewart 7.4, p. 480]] — Fracciones parciales

## Conexiones

- **Aplicación en EDOs:** [[Método de Coeficientes Indeterminados]]
- **Técnica relacionada:** [[Sustitución Trigonométrica]] (otra forma de racionalizar)
