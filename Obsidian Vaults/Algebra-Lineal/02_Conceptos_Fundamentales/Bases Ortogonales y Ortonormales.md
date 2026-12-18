---
concepto_clave: "Bases Ortogonales y Ortonormales"
tipo: "concepto"
dependencias:
  - "[[Base y Dimensión]]"
  - "[[Espacio Euclideano n-dimensional]]"
aplicaciones:
  - "[[Proceso de Gram-Schmidt]]"
  - "[[Proyección Ortogonal sobre un Subespacio]]"
referencia_bibliografica_especifica: "Anton 6.3, pp. 369-378"
dificultad: "media"
estado: "pendiente"
tags:
  - "algebra/bases/ortogonales"
---

# Bases Ortogonales y Ortonormales

## Definiciones

**Conjunto ortogonal:** $\langle \mathbf{u}_i, \mathbf{u}_j \rangle = 0$ para $i \neq j$

**Conjunto ortonormal:** ortogonal y $\|\mathbf{u}_i\| = 1$ para todo $i$

## Teorema

Todo conjunto ortogonal de vectores no nulos es L.I.

## Coordenadas en Base Ortogonal

Si $\mathcal{B} = \{\mathbf{v}_1, \dots, \mathbf{v}_n\}$ es base ortogonal:

$$\mathbf{u} = \frac{\langle\mathbf{u}, \mathbf{v}_1\rangle}{\langle\mathbf{v}_1, \mathbf{v}_1\rangle} \mathbf{v}_1 + \cdots + \frac{\langle\mathbf{u}, \mathbf{v}_n\rangle}{\langle\mathbf{v}_n, \mathbf{v}_n\rangle} \mathbf{v}_n$$

Si es ortonormal, $\langle\mathbf{v}_i, \mathbf{v}_i\rangle = 1$, simplificando a $\mathbf{u} = \sum \langle\mathbf{u}, \mathbf{v}_i\rangle \mathbf{v}_i$.

## 📖 Ver en el libro

- [[Recursos/Introduccion al algebra lineal - Anton.pdf|Anton 6.3, p. 369]]
- [[Recursos/BASES ORTOGONALES Y ORTONORMALES-PROCESO DE GRAM-SCHMIDT.pdf|Guía: bases ortogonales]]
