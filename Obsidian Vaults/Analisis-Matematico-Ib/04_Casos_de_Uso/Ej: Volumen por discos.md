---
concepto_clave: "Cálculo de volumen por discos"
tipo: "caso_uso"
dependencias:
  - "[[Integral Definida]]"
  - "[[Área de secciones transversales]]"
aplicaciones:
  - "[[Volumen de sólidos de revolución]]"
referencia_bibliografica_especifica: "Stewart 6.2, pp. 424-431"
dificultad: "media"
estado: "pendiente"
tags:
  - "calculo/aplicaciones/volumen"
---

# Ej: Volumen por discos

## Problema

Calcular el volumen del sólido obtenido al rotar la región bajo $y = \sqrt{x}$ en $[0, 4]$ alrededor del eje $x$.

## Solución

**Método de discos:** $V = \pi \int_a^b [R(x)]^2\,dx$

Radio: $R(x) = \sqrt{x}$

$$V = \pi \int_0^4 (\sqrt{x})^2 dx = \pi \int_0^4 x\,dx = \pi \left[\frac{x^2}{2}\right]_0^4 = \pi \cdot \frac{16}{2} = 8\pi$$

## Procedimiento Usado

1. Identificar el método (discos vs arandelas vs cáscaras) → [[Cálculo de volúmenes por secciones]]
2. Plantear la integral definida → [[Integral Definida]]
3. Evaluar usando TFC → [[Teorema Fundamental del Cálculo]]

## 📖 Ver en el libro

- [[Recursos/Stewart_Ch6.pdf#page=7\|Stewart 6.2, p. 428]] — Volúmenes por discos

## Conexiones

- [[Ej: Longitud de arco]] — otra aplicación de integral definida
- [[Integral Definida]] — concepto base
