---
concepto_clave: "Autovalores y Autovectores"
tipo: "concepto"
dependencias:
  - "[[Transformación Lineal]]"
  - "[[Base y Dimensión]]"
aplicaciones:
  - "[[Diagonalización de Matrices]]"
  - "[[Formas Cuadráticas]]"
referencia_bibliografica_especifica: "Anton 7.1, pp. 415-423"
dificultad: "media"
estado: "pendiente"
tags:
  - "algebra/autovalores"
---

# Autovalores y Autovectores

## Definición

$\lambda$ es autovalor de $A$ (n×n) si existe $\mathbf{v} \neq \mathbf{0}$ tal que:

$$A\mathbf{v} = \lambda\mathbf{v}$$

$\mathbf{v}$ es autovector asociado a $\lambda$.

## Ecuación Característica

$$\det(A - \lambda I) = 0$$

## Autoespacio

$$E_\lambda = \{\mathbf{v} \in \mathbb{R}^n \mid (A - \lambda I)\mathbf{v} = \mathbf{0}\}$$

Es el espacio nulo de $A - \lambda I$.

## Interpretación Geométrica

$T(\mathbf{v}) = A\mathbf{v}$ solo _escala_ a $\mathbf{v}$ por $\lambda$ sin cambiar su dirección.

## Conexiones

- **Procedimiento:** [[Diagonalización de Matrices]]
- **Aplicación geométrica:** [[Secciones Cónicas]]
- **Libro:** Anton 7.1

## 📖 Ver en el libro

- [[Recursos/Introduccion al algebra lineal - Anton.pdf|Anton 7.1, p. 415]] — Definición
- [[Recursos/AUTOVALORES Y AUTOVECTORES DE UNA MATRIZ.pdf|Guía: Autovalores y Autovectores]]
