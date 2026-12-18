---
concepto_clave: "Diagonalización Ortogonal"
tipo: "procedimiento"
dependencias:
  - "[[Diagonalización de Matrices]]"
  - "[[Matriz Ortogonal]]"
  - "[[Proceso de Gram-Schmidt]]"
aplicaciones:
  - "[[Formas Cuadráticas]]"
  - "[[Secciones Cónicas]]"
referencia_bibliografica_especifica: "Anton 7.3, pp. 437-441"
dificultad: "dificil"
estado: "pendiente"
tags:
  - "algebra/diagonalizacion/ortogonal"
---

# Diagonalización Ortogonal

## Teorema (7.3.1)

Toda matriz simétrica es diagonalizable ortogonalmente. Existe $Q$ ortogonal ($Q^T = Q^{-1}$) tal que:

$$Q^T A Q = D$$

## Procedimiento para Matrices Simétricas

1. Hallar autovalores de $A$ (todos reales)
2. Hallar base para cada autoespacio
3. Aplicar Gram-Schmidt a cada base de autoespacio (si $\dim > 1$)
4. Ortonormalizar cada base
5. $Q = (\mathbf{q}_1 \; \mathbf{q}_2 \; \cdots \; \mathbf{q}_n)$ con los $\mathbf{q}_i$ ortonormales
6. $D = \text{diag}(\lambda_1, \dots, \lambda_n)$

## Propiedad

Autovectores de autovalores distintos en matrices simétricas son ortogonales.

## 📖 Ver en el libro

- [[Recursos/Introduccion al algebra lineal - Anton.pdf|Anton 7.3, p. 437]]
- [[Recursos/Sugerencias de estudio-AL- Diagonalización-Diagonalización ortogonal.pdf|Guía: Diagonalización ortogonal]]
