---
concepto_clave: "Subespacio Vectorial"
tipo: "concepto"
dependencias:
  - "[[Espacio Vectorial]]"
aplicaciones:
  - "[[Combinación Lineal y Espacio Generado]]"
  - "[[Espacio Fila, Columna y Nulo]]"
referencia_bibliografica_especifica: "Anton 5.2, pp. 265-274"
dificultad: "media"
estado: "pendiente"
tags:
  - "algebra/espacios_vectoriales/subespacios"
---

# Subespacio Vectorial

## Definición

$W \subseteq V$ es subespacio si:
1. $\mathbf{0} \in W$
2. Cerradura bajo suma: $\mathbf{u}, \mathbf{v} \in W \implies \mathbf{u} + \mathbf{v} \in W$
3. Cerradura bajo escalar: $\mathbf{u} \in W, c \in \mathbb{R} \implies c\mathbf{u} \in W$

## Ejemplos Importantes

- Rectas por el origen en $\mathbb{R}^2$ y $\mathbb{R}^3$
- Planos por el origen en $\mathbb{R}^3$
- Espacio solución de $A\mathbf{x} = \mathbf{0}$ (espacio nulo)
- $\{\mathbf{0}\}$ y $V$ mismo (subespacios triviales)

## Caracterización (Teorema 5.2.1)

$W$ es subespacio $\iff$ $c\mathbf{u} + \mathbf{v} \in W$ para todo $\mathbf{u}, \mathbf{v} \in W$, $c \in \mathbb{R}$.

## 📖 Ver en el libro

- [[Recursos/Introduccion al algebra lineal - Anton.pdf|Anton 5.2, p. 265]]
