---
concepto_clave: "Secciones Cónicas"
tipo: "concepto"
dependencias:
  - "[[Forma Cuadrática]]"
  - "[[Diagonalización Ortogonal]]"
  - "[[Matriz Ortogonal]]"
aplicaciones:
  - ""
referencia_bibliografica_especifica: "Anton 9.6, pp. 567-573"
dificultad: "dificil"
estado: "pendiente"
tags:
  - "algebra/conicas"
---

# Secciones Cónicas

## Ecuación General

$$ax^2 + 2bxy + cy^2 + dx + ey + f = 0$$

## Forma Matricial

$$\mathbf{x}^T A \mathbf{x} + K\mathbf{x} + f = 0$$

donde $A = \begin{pmatrix} a & b \\ b & c \end{pmatrix}$.

## Eliminación del Término Cruzado

1. Diagonalizar $A$ ortogonalmente: $Q^T A Q = \text{diag}(\lambda_1, \lambda_2)$
2. Sustituir $\mathbf{x} = Q\mathbf{x}'$
3. La nueva ecuación: $\lambda_1 x'^2 + \lambda_2 y'^2 + \text{términos lineales} + f = 0$

## Clasificación por Autovalores

- $\lambda_1, \lambda_2 > 0$: elipse
- $\lambda_1 \lambda_2 < 0$: hipérbola
- $\lambda_1 \lambda_2 = 0$: parábola

## 📖 Ver en el libro

- [[Recursos/Introduccion al algebra lineal - Anton.pdf|Anton 9.6, p. 567]]
- [[Recursos/DIAGONALIZACIÓN DE FORMAS CUADRÁTICAS-GRÁFICAS DE SECCIONES CÓNICAS ROTADAS.pdf|Guía: cónicas rotadas]]
- [[Recursos/Secciones Cónicas-Completo.pdf|Secciones cónicas - completo]]
