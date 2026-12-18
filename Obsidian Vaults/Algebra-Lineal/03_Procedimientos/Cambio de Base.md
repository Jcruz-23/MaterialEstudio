---
concepto_clave: "Cambio de Base"
tipo: "procedimiento"
dependencias:
  - "[[Base y Dimensión]]"
  - "[[Matriz Ortogonal]]"
aplicaciones:
  - "[[Secciones Cónicas]]"
  - "[[Operadores Geométricos en R2 y R3]]"
referencia_bibliografica_especifica: "Anton 6.5, pp. 397-408"
dificultad: "media"
estado: "pendiente"
tags:
  - "algebra/bases/cambio_base"
---

# Cambio de Base

## Definición

Dadas dos bases $\mathcal{B} = \{\mathbf{v}_1, \dots, \mathbf{v}_n\}$ y $\mathcal{B}' = \{\mathbf{u}_1, \dots, \mathbf{u}_n\}$ de $\mathbb{R}^n$, la **matriz de transición** $P_{\mathcal{B} \to \mathcal{B}'}$ satisface:

$$[\mathbf{x}]_{\mathcal{B}'} = P_{\mathcal{B} \to \mathcal{B}'} [\mathbf{x}]_{\mathcal{B}}$$

## Construcción

$P_{\mathcal{B} \to \mathcal{B}'} = \begin{pmatrix} [\mathbf{v}_1]_{\mathcal{B}'} & [\mathbf{v}_2]_{\mathcal{B}'} & \cdots & [\mathbf{v}_n]_{\mathcal{B}'} \end{pmatrix}$

## Cambio de Base Ortogonal

Si ambas bases son ortonormales, $P$ es ortogonal ($P^{-1} = P^T$). Esto corresponde a una rotación de ejes.

## 📖 Ver en el libro

- [[Recursos/Introduccion al algebra lineal - Anton.pdf|Anton 6.5, p. 397]]
- [[Recursos/MATRICES ORTOGONALES-EL PROBLEMA DEL CAMBIO DE BASE.pdf|Guía: Matrices ortogonales y cambio de base]]
