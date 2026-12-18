---
concepto_clave: "Espacio Euclideano n-dimensional"
tipo: "concepto"
dependencias:
  - ""
aplicaciones:
  - "[[Transformación Lineal]]"
  - "[[Operadores Geométricos en R2 y R3]]"
referencia_bibliografica_especifica: "Anton 4.1, pp. 199-209"
dificultad: "facil"
estado: "pendiente"
tags:
  - "algebra/espacios/euclideano"
---

# Espacio Euclideano n-dimensional

## Definición

$\mathbb{R}^n = \{ (x_1, x_2, \dots, x_n) \mid x_i \in \mathbb{R} \}$

## Producto Interno Euclideano

$\langle \mathbf{u}, \mathbf{v} \rangle = \mathbf{u} \cdot \mathbf{v} = \sum_{i=1}^n u_i v_i$

## Norma

$\|\mathbf{u}\| = \sqrt{\langle \mathbf{u}, \mathbf{u} \rangle} = \sqrt{\sum u_i^2}$

## Distancia

$d(\mathbf{u}, \mathbf{v}) = \|\mathbf{u} - \mathbf{v}\|$

## Ortogonalidad

$\mathbf{u} \perp \mathbf{v} \iff \langle \mathbf{u}, \mathbf{v} \rangle = 0$

## Propiedades

- Desigualdad de Cauchy-Schwarz: $|\langle \mathbf{u}, \mathbf{v} \rangle| \le \|\mathbf{u}\| \|\mathbf{v}\|$
- Desigualdad triangular: $\|\mathbf{u} + \mathbf{v}\| \le \|\mathbf{u}\| + \|\mathbf{v}\|$

## 📖 Ver en el libro

- [[Recursos/Introduccion al algebra lineal - Anton.pdf|Anton 4.1, p. 199]]
