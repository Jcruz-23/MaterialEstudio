---
concepto_clave: "Núcleo e Imagen de una TL"
tipo: "concepto"
dependencias:
  - "[[Transformación Lineal]]"
  - "[[Espacio Vectorial]]"
aplicaciones:
  - "[[Rango y Nulidad]]"
referencia_bibliografica_especifica: "Anton 4.3, pp. 235-248"
dificultad: "media"
estado: "pendiente"
tags:
  - "algebra/transformaciones_lineales"
---

# Núcleo e Imagen de una Transformación Lineal

## Definiciones

**Núcleo (kernel):** $\ker(T) = \{\mathbf{v} \in \mathbb{R}^n \mid T(\mathbf{v}) = \mathbf{0}\}$

**Imagen (recorrido):** $\text{Im}(T) = \{\mathbf{w} \in \mathbb{R}^m \mid \exists \mathbf{v} \in \mathbb{R}^n \text{ con } T(\mathbf{v}) = \mathbf{w}\}$

## Teorema de la Dimensión para TL

$$\dim(\ker(T)) + \dim(\text{Im}(T)) = n$$

## Inyectividad y Suryectividad

- $T$ es **inyectiva** (uno a uno) $\iff$ $\ker(T) = \{\mathbf{0}\}$
- $T$ es **suryectiva** (sobre) $\iff$ $\text{Im}(T) = \mathbb{R}^m$

## Matriz Estándar

Si $T(\mathbf{x}) = A\mathbf{x}$ entonces:
- $\ker(T) = \text{espacio nulo de } A$
- $\text{Im}(T) = \text{espacio columna de } A$

## 📖 Ver en el libro

- [[Recursos/Introduccion al algebra lineal - Anton.pdf|Anton 4.3, p. 235]]
