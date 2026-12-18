---
concepto_clave: "Integral Definida"
tipo: "concepto"
dependencias:
  - "[[Sumas de Riemann]]"
  - "[[Límite de sumas]]"
aplicaciones:
  - "[[Cálculo de áreas]]"
  - "[[Teorema Fundamental del Cálculo]]"
  - "[[Valor promedio de una función]]"
referencia_bibliografica_especifica: "Stewart 5.2, pp. 364-375"
dificultad: "media"
estado: "pendiente"
tags:
  - "calculo/integrales/definicion"
---
	
# Integral Definida

## Definición

Si $f$ es continua en $[a, b]$, la integral definida de $f$
 
 
 de $a$ a $b$ es:

$$\int_a^b f(x)\,dx = \lim_{n \to \infty} \sum_{i=1}^n f(x_i^*)\,\Delta x$$

donde $\Delta x = \frac{b-a}{n}$ y $x_i^*$ es un punto muestra en el i-ésimo subintervalo.

## Interpretación Geométrica

Área neta bajo la curva $y = f(x)$ desde $x = a$ hasta $x = b$.

## Propiedades Clave

1. **Linealidad:** $\int_a^b [f(x) + g(x)]\,dx = \int_a^b f(x)\,dx + \int_a^b g(x)\,dx$
2. **Inversión de límites:** $\int_b^a f(x)\,dx = -\int_a^b f(x)\,dx$
3. **Aditividad:** $\int_a^b f(x)\,dx + \int_b^c f(x)\,dx = \int_a^c f(x)\,dx$

## Dependencias

- [[Sumas de Riemann]] — para entender su construcción

## Aplicaciones en Procedimientos

- Base del [[Teorema Fundamental del Cálculo]]
- Se usa en [[Integración por Partes]] (límites de evaluación)
- Esencial en [[Cálculo de volúmenes por secciones]]

## 📖 Ver en el libro

- [[Recursos/Stewart_Ch5.pdf#page=13\|Stewart 5.2, p. 372]] — Definición de integral definida
- [[Recursos/Sugerencias de estudio-AMIb-Integral definida.pdf\|Guía de estudio: Integral definida]]
- [[Recursos/SUMAS.pdf\|Sumas - notación sigma]]

## Conexiones

- **Siguiente:** [[Integral Impropia]]
- **Procedimiento relacionado:** [[Sustitución en integral definida]]

![[../Recursos/Pasted image 20260701122331.png|697]]