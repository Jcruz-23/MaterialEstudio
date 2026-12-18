---
concepto_clave: "Base y Dimensión"
tipo: "concepto"
dependencias:
  - "[[Combinación Lineal y Espacio Generado]]"
  - "[[Espacio Vectorial]]"
aplicaciones:
  - "[[Rango y Nulidad]]"
  - "[[Cambio de Base]]"
referencia_bibliografica_especifica: "Anton 5.4, pp. 287-303"
dificultad: "media"
estado: "pendiente"
tags:
  - "algebra/bases/dimension"
---

# Base y Dimensión

## Definiciones

**Base:** Conjunto $\mathcal{B} = \{\mathbf{v}_1, \dots, \mathbf{v}_n\}$ tal que:
1. Es linealmente independiente
2. Genera a $V$

**Dimensión:** Número de vectores en cualquier base de $V$.

## Coordenadas

Si $\mathcal{B} = \{\mathbf{v}_1, \dots, \mathbf{v}_n\}$ es base y $\mathbf{v} = c_1\mathbf{v}_1 + \cdots + c_n\mathbf{v}_n$, entonces:
$[\mathbf{v}]_{\mathcal{B}} = (c_1, c_2, \dots, c_n)^T$

## Teoremas Clave

- Toda base de $V$ tiene el mismo número de vectores (Teo. 5.4.2)
- Si $\dim(V) = n$, cualquier conjunto de $n$ vectores L.I. es base
- Si $\dim(V) = n$, cualquier conjunto generador de $n$ vectores es base

## Ejemplos

- $\dim(\mathbb{R}^n) = n$
- $\dim(P_n) = n+1$
- $\dim(M_{m \times n}) = mn$

## 📖 Ver en el libro

- [[Recursos/Introduccion al algebra lineal - Anton.pdf|Anton 5.4, p. 287]]
- [[Recursos/Sugerencias de estudio-AL- Bases- Dimensión-Bases de los espacios matriciales.pdf|Guía: bases y dimensión]]
