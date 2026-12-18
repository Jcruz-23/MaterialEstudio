---
concepto_clave: "Forma Cuadrática"
tipo: "concepto"
dependencias:
  - "[[Diagonalización de Matrices]]"
  - "[[Matriz Ortogonal]]"
aplicaciones:
  - "[[Secciones Cónicas]]"
referencia_bibliografica_especifica: "Anton 9.5, pp. 561-566"
dificultad: "media"
estado: "pendiente"
tags:
  - "algebra/formas_cuadraticas"
---

# Forma Cuadrática

## Definición

Una forma cuadrática en $x_1, \dots, x_n$ es:

$$Q(\mathbf{x}) = \sum_{i=1}^n \sum_{j=1}^n a_{ij}x_i x_j = \mathbf{x}^T A \mathbf{x}$$

donde $A$ es simétrica ($a_{ij} = a_{ji}$).

## Clasificación

$Q$ es **definida positiva** si $\mathbf{x}^T A \mathbf{x} > 0$ para todo $\mathbf{x} \neq \mathbf{0}$ (análogamente para negativa, semidefinida, indefinida)

## Criterio de Menores Principales

$A$ es definida positiva $\iff$ todos sus menores principales son $> 0$.

## Interpretación Geométrica

En 2 variables, $Q(x,y) = c$ representa una cónica centrada (elipse, hipérbola, etc.)

## 📖 Ver en el libro

- [[Recursos/Introduccion al algebra lineal - Anton.pdf|Anton 9.5, p. 561]]
- [[Recursos/DIAGONALIZACIÓN DE FORMAS CUADRÁTICAS-GRÁFICAS DE SECCIONES CÓNICAS ROTADAS.pdf|Guía: Diagonalización de formas cuadráticas]]
