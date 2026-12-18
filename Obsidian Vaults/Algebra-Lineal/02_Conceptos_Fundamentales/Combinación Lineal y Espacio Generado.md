---
concepto_clave: "Combinación Lineal y Espacio Generado"
tipo: "concepto"
dependencias:
  - "[[Espacio Vectorial]]"
  - "[[Subespacio Vectorial]]"
aplicaciones:
  - "[[Base y Dimensión]]"
referencia_bibliografica_especifica: "Anton 5.2, pp. 270-274"
dificultad: "media"
estado: "pendiente"
tags:
  - "algebra/espacios_vectoriales/combinaciones"
---

# Combinación Lineal y Espacio Generado

## Combinación Lineal

$\mathbf{v} = c_1\mathbf{v}_1 + c_2\mathbf{v}_2 + \cdots + c_k\mathbf{v}_k$ con $c_i \in \mathbb{R}$

## Espacio Generado (Span)

$\text{gen}\{\mathbf{v}_1, \dots, \mathbf{v}_k\} = \{ \sum c_i \mathbf{v}_i \mid c_i \in \mathbb{R} \}$

Es el subespacio más pequeño que contiene a los vectores.

## Dependencia e Independencia Lineal

$\{\mathbf{v}_1, \dots, \mathbf{v}_k\}$ es **L.I.** si:
$c_1\mathbf{v}_1 + \cdots + c_k\mathbf{v}_k = \mathbf{0} \implies c_1 = \cdots = c_k = 0$

Si existe solución no trivial, son **L.D.**

## Interpretación Geométrica

- 2 vectores L.I. en $\mathbb{R}^3$ generan un plano
- 1 vector no nulo genera una recta
- 3 vectores L.I. en $\mathbb{R}^3$ generan todo $\mathbb{R}^3$

## 📖 Ver en el libro

- [[Recursos/Introduccion al algebra lineal - Anton.pdf|Anton 5.2, p. 270]]
- [[Recursos/Sugerencias de estudio-AL-Espacios y subespacios vectoriales-Comb.Lin-Esp.Generado.pdf|Guía: combinaciones lineales]]
