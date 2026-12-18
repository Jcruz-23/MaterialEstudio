---
concepto_clave: "Teorema Fundamental del Cálculo"
tipo: "concepto"
dependencias:
  - "[[Integral Definida]]"
  - "[[Derivada]]"
aplicaciones:
  - "[[Integración por Partes]]"
  - "[[Regla de Leibniz]]"
  - "[[EDOs - Solución general]]"
referencia_bibliografica_especifica: "Stewart 5.3-5.4, pp. 380-395"
dificultad: "alta"
estado: "pendiente"
tags:
  - "calculo/fundamentos/teorema"
---

# Teorema Fundamental del Cálculo

## Parte 1 (Derivación de integrales)

Si $f$ es continua en $[a, b]$, entonces la función $g(x) = \int_a^x f(t)\,dt$ es derivable y:

$$g'(x) = f(x)$$

## Parte 2 (Evaluación de integrales)

Si $f$ es continua en $[a, b]$, entonces:

$$\int_a^b f(x)\,dx = F(b) - F(a)$$

donde $F$ es cualquier primitiva de $f$ ($F' = f$).

## Importancia

Conecta el cálculo diferencial con el integral. Sin esto, evaluar integrales definidas requeriría calcular límites de sumas de Riemann cada vez.

## Dependencias

- [[Integral Definida]] — necesaria para entender el enunciado
- [[Derivada]] — necesaria para la Parte 1

## Aplicaciones

- [[Integración por Partes]] (derivación de la fórmula)
- [[EDO - Conceptos Básicos]] (solución de EDOs mediante integración)

## 📖 Ver en el libro

- [[Recursos/Stewart_Ch5.pdf#page=27\|Stewart 5.3, p. 380]] — TFC Parte 1
- [[Recursos/Stewart_Ch5.pdf#page=38\|Stewart 5.4, p. 388]] — TFC Parte 2
- [[Recursos/Sugerencias de estudio-AMIb-Teorema Fundamental del Cálculo.pdf\|Guía de estudio: TFC]]

## Ejemplo Rápido

$$\int_1^3 x^2\,dx = \left[\frac{x^3}{3}\right]_1^3 = \frac{27}{3} - \frac{1}{3} = \frac{26}{3}$$
