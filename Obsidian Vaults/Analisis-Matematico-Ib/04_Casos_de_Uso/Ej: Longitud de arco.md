---
concepto_clave: "Cálculo de longitud de arco"
tipo: "caso_uso"
dependencias:
  - "[[Integral Definida]]"
  - "[[Derivada]]"
  - "[[Sustitución Trigonométrica]]"
aplicaciones:
  - "[[Longitud de curvas paramétricas]]"
referencia_bibliografica_especifica: "Stewart 6.4, pp. 438-443"
dificultad: "dificil"
estado: "pendiente"
tags:
  - "calculo/aplicaciones/longitud-arco"
---

# Ej: Longitud de arco

## Problema

Calcular la longitud de $y = \ln(\sec x)$ desde $x=0$ hasta $x=\pi/3$.

## Solución

**Fórmula:** $L = \int_a^b \sqrt{1 + (dy/dx)^2}\,dx$

$y' = \frac{1}{\sec x} \cdot \sec x \tan x = \tan x$

$$L = \int_0^{\pi/3} \sqrt{1 + \tan^2 x}\,dx = \int_0^{\pi/3} \sec x\,dx$$

$$= \left[\ln|\sec x + \tan x|\right]_0^{\pi/3}$$

$$= \ln(2 + \sqrt{3}) - \ln(1 + 0) = \ln(2 + \sqrt{3})$$

## Técnicas Utilizadas

- [[Sustitución Trigonométrica]] (identidad $1 + \tan^2 = \sec^2$)
- [[Integral de sec x]] (procedimiento estándar)
- [[Teorema Fundamental del Cálculo]] (evaluación)

## 📖 Ver en el libro

- [[Recursos/Stewart_Ch6.pdf#page=26\|Stewart 6.4, p. 440]] — Longitud de arco

## Conexiones

- **Concepto base:** [[Integral Definida]]
- **Procedimiento:** [[Sustitución Trigonométrica]]
