---
concepto_clave: "Matriz Ortogonal"
tipo: "concepto"
dependencias:
  - "[[Bases Ortogonales y Ortonormales]]"
aplicaciones:
  - "[[Diagonalización Ortogonal]]"
  - "[[Cambio de Base]]"
  - "[[Secciones Cónicas]]"
referencia_bibliografica_especifica: "Anton 6.5, pp. 397-408"
dificultad: "media"
estado: "pendiente"
tags:
  - "algebra/matrices/ortogonales"
---

# Matriz Ortogonal

## Definición

$P \in \mathbb{R}^{n \times n}$ es ortogonal si $P^T P = I$, es decir, $P^{-1} = P^T$.

## Propiedades Equivalentes

- Las columnas (y filas) de $P$ forman una base ortonormal de $\mathbb{R}^n$
- $P$ preserva el producto interno: $\langle P\mathbf{u}, P\mathbf{v} \rangle = \langle \mathbf{u}, \mathbf{v} \rangle$
- $P$ preserva la norma: $\|P\mathbf{u}\| = \|\mathbf{u}\|$
- $\det(P) = \pm 1$

## Interpretación Geométrica

Si $\det(P) = 1$: rotación
Si $\det(P) = -1$: reflexión

## 📖 Ver en el libro

- [[Recursos/Introduccion al algebra lineal - Anton.pdf|Anton 6.5, p. 397]]
- [[Recursos/MATRICES ORTOGONALES-EL PROBLEMA DEL CAMBIO DE BASE.pdf|Guía: matrices ortogonales]]
