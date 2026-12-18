---
concepto_clave: "Proyección Ortogonal sobre un Subespacio"
tipo: "concepto"
dependencias:
  - "[[Bases Ortogonales y Ortonormales]]"
  - "[[Espacio Euclideano n-dimensional]]"
aplicaciones:
  - "[[Proceso de Gram-Schmidt]]"
referencia_bibliografica_especifica: "Anton 6.3, pp. 374-378"
dificultad: "media"
estado: "pendiente"
tags:
  - "algebra/proyeccion/ortogonal"
---

# Proyección Ortogonal sobre un Subespacio

## Teorema de Proyección

Si $W$ es un subespacio con base ortogonal $\{\mathbf{v}_1, \dots, \mathbf{v}_k\}$, la proyección ortogonal de $\mathbf{u}$ sobre $W$ es:

$$\text{proy}_W(\mathbf{u}) = \frac{\langle\mathbf{u}, \mathbf{v}_1\rangle}{\langle\mathbf{v}_1, \mathbf{v}_1\rangle} \mathbf{v}_1 + \cdots + \frac{\langle\mathbf{u}, \mathbf{v}_k\rangle}{\langle\mathbf{v}_k, \mathbf{v}_k\rangle} \mathbf{v}_k$$

## Componente Ortogonal

$\mathbf{u}_\perp = \mathbf{u} - \text{proy}_W(\mathbf{u})$ es ortogonal a $W$.

## Propiedad

De todas las aproximaciones de $\mathbf{u}$ por vectores en $W$, la proyección ortogonal da la distancia mínima.

## 📖 Ver en el libro

- [[Recursos/Introduccion al algebra lineal - Anton.pdf|Anton 6.3, p. 374]]
- [[Recursos/BASES ORTOGONALES Y ORTONORMALES-PROCESO DE GRAM-SCHMIDT.pdf|Guía: proyección ortogonal]]
