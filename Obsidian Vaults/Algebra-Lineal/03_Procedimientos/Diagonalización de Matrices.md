---
concepto_clave: "Diagonalización de Matrices"
tipo: "procedimiento"
dependencias:
  - "[[Autovalores y Autovectores]]"
  - "[[Base y Dimensión]]"
aplicaciones:
  - "[[Diagonalización Ortogonal]]"
  - "[[Formas Cuadráticas]]"
referencia_bibliografica_especifica: "Anton 7.2, pp. 426-435"
dificultad: "media"
estado: "pendiente"
tags:
  - "algebra/diagonalizacion"
---

# Diagonalización de Matrices

## Definición

$A$ es diagonalizable si existe $P$ invertible tal que:

$$P^{-1} A P = D \quad (\text{diagonal})$$

## Procedimiento

1. Hallar $n$ autovalores $\lambda_1, \dots, \lambda_n$ (ecuación característica)
2. Para cada $\lambda_i$, hallar base del autoespacio $E_{\lambda_i}$
3. Si la unión de autoespacios tiene $n$ vectores L.I.:
   - $P = (\mathbf{p}_1 \; \mathbf{p}_2 \; \cdots \; \mathbf{p}_n)$ (autovectores como columnas)
   - $D = \text{diag}(\lambda_1, \lambda_2, \dots, \lambda_n)$

## Condición

$A$ es diagonalizable $\iff$ multiplicidad algebraica = multiplicidad geométrica para cada autovalor.

## 📖 Ver en el libro

- [[Recursos/Introduccion al algebra lineal - Anton.pdf|Anton 7.2, p. 426]]
- [[Recursos/Sugerencias de estudio-AL- Diagonalización-Diagonalización ortogonal.pdf|Guía: Diagonalización]]
