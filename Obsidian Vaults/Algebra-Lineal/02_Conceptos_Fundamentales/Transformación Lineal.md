---
concepto_clave: "Transformación Lineal"
tipo: "concepto"
dependencias:
  - "[[Espacio Euclideano n-dimensional]]"
aplicaciones:
  - "[[Operadores Geométricos en R2 y R3]]"
  - "[[Núcleo e Imagen de una TL]]"
referencia_bibliografica_especifica: "Anton 4.1-4.2, pp. 199-230"
dificultad: "media"
estado: "pendiente"
tags:
  - "algebra/transformaciones_lineales"
---

# Transformación Lineal

## Definición

$T: \mathbb{R}^n \to \mathbb{R}^m$ es lineal si:
- $T(\mathbf{u} + \mathbf{v}) = T(\mathbf{u}) + T(\mathbf{v})$
- $T(c\mathbf{u}) = c\,T(\mathbf{u})$

## Matriz Estándar

$T(\mathbf{x}) = A\mathbf{x}$ donde $A = \begin{pmatrix} T(\mathbf{e}_1) & T(\mathbf{e}_2) & \cdots & T(\mathbf{e}_n) \end{pmatrix}$

## Propiedades Clave

1. $T(\mathbf{0}) = \mathbf{0}$
2. $T(c_1\mathbf{v}_1 + c_2\mathbf{v}_2) = c_1T(\mathbf{v}_1) + c_2T(\mathbf{v}_2)$
3. Composición: $(T_2 \circ T_1)(\mathbf{x}) = T_2(T_1(\mathbf{x}))$ corresponde al producto de matrices

## Conexiones

- **Concepto padre:** [[Espacio Euclideano n-dimensional]]
- **Operadores geométricos:** [[Operadores Geométricos en R2 y R3]]
- **Núcleo e imagen:** [[Núcleo e Imagen de una TL]]

## 📖 Ver en el libro

- [[Recursos/Introduccion al algebra lineal - Anton.pdf|Anton 4.1, p. 199]] — Definición
- [[Recursos/Introduccion al algebra lineal - Anton.pdf|Anton 4.2, p. 213]] — Matriz estándar
