---
concepto_clave: "Proceso de Gram-Schmidt"
tipo: "procedimiento"
dependencias:
  - "[[Bases Ortogonales y Ortonormales]]"
  - "[[Base y Dimensión]]"
aplicaciones:
  - "[[Proyección Ortogonal sobre un Subespacio]]"
  - "[[Diagonalización Ortogonal]]"
referencia_bibliografica_especifica: "Anton 6.3, pp. 369-378"
dificultad: "media"
estado: "pendiente"
tags:
  - "algebra/bases/gram_schmidt"
---

# Proceso de Gram-Schmidt

## Algoritmo

Dada una base $\{\mathbf{u}_1, \mathbf{u}_2, \dots, \mathbf{u}_n\}$, construir base ortogonal $\{\mathbf{v}_1, \mathbf{v}_2, \dots, \mathbf{v}_n\}$:

1. $\mathbf{v}_1 = \mathbf{u}_1$
2. $\mathbf{v}_2 = \mathbf{u}_2 - \frac{\langle\mathbf{u}_2, \mathbf{v}_1\rangle}{\langle\mathbf{v}_1, \mathbf{v}_1\rangle}\mathbf{v}_1$
3. $\mathbf{v}_3 = \mathbf{u}_3 - \frac{\langle\mathbf{u}_3, \mathbf{v}_1\rangle}{\langle\mathbf{v}_1, \mathbf{v}_1\rangle}\mathbf{v}_1 - \frac{\langle\mathbf{u}_3, \mathbf{v}_2\rangle}{\langle\mathbf{v}_2, \mathbf{v}_2\rangle}\mathbf{v}_2$

Y así sucesivamente.

Ortonormalizar: $\mathbf{q}_i = \frac{\mathbf{v}_i}{\|\mathbf{v}_i\|}$

## Interpretación Geométrica

Cada paso elimina la proyección del nuevo vector sobre los vectores ya ortogonalizados.

## 📖 Ver en el libro

- [[Recursos/Introduccion al algebra lineal - Anton.pdf|Anton 6.3, p. 369]]
- [[Recursos/BASES ORTOGONALES Y ORTONORMALES-PROCESO DE GRAM-SCHMIDT.pdf|Guía: Bases ortogonales y Gram-Schmidt]]
