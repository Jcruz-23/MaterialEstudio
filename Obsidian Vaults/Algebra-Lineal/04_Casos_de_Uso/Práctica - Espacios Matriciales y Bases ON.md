---
concepto_clave: "Práctica - Espacios Matriciales y Bases ON"
tipo: "caso_uso"
dependencias:
  - "[[Espacio Fila, Columna y Nulo]]"
  - "[[Rango y Nulidad]]"
  - "[[Proceso de Gram-Schmidt]]"
  - "[[Matriz Ortogonal]]"
  - "[[Cambio de Base]]"
referencia_bibliografica_especifica: "Anton 5.5-5.6, 6.3-6.5"
dificultad: "media"
estado: "pendiente"
tags:
  - "algebra/practica/bloque2"
---

# Práctica - Espacios Matriciales y Bases Ortonormales

## Problema 11

Dada $A = \begin{pmatrix} 1 & 2 & 0 & -1 \\ 2 & 4 & 1 & 0 \\ -1 & -2 & 1 & 3 \end{pmatrix}$, encuentra bases para el espacio fila, espacio columna y espacio nulo de $A$. Calcula el rango y la nulidad.

## Problema 12

Para la matriz del ejercicio anterior, verifica que $\dim(\text{Espacio fila}) = \dim(\text{Espacio columna}) = \text{rango}(A)$. Aplica el teorema de la dimensión.

## Problema 13

Sea $A$ una matriz $5 \times 7$ con rango 3. ¿Cuáles son las dimensiones del espacio nulo de $A$ y del espacio nulo de $A^T$? ¿Cuántas filas y columnas linealmente independientes tiene?

## Problema 14

Aplica el proceso de Gram-Schmidt a la base $\mathcal{B} = \{ (1,1,0), (0,1,1), (1,0,1) \}$ de $\mathbb{R}^3$ para obtener una base ortonormal.

## Problema 15

Encuentra la proyección ortogonal del vector $\mathbf{v} = (4, -1, 3)$ sobre el subespacio generado por $\mathbf{u}_1 = (1,0,1)$ y $\mathbf{u}_2 = (0,1,-1)$.

## Problema 16

Determina si la matriz $P = \frac{1}{3} \begin{pmatrix} 2 & 2 & -1 \\ -1 & 2 & 2 \\ 2 & -1 & 2 \end{pmatrix}$ es ortogonal. Si lo es, verifica que $P^T = P^{-1}$ y explica qué representa geométricamente.

## Problema 17

Dadas las bases $\mathcal{B} = \{ (1,0), (0,1) \}$ y $\mathcal{B}' = \{ (1,2), (-1,1) \}$ de $\mathbb{R}^2$, encuentra la matriz de transición de $\mathcal{B}$ a $\mathcal{B}'$. Luego halla el vector de coordenadas de $\mathbf{v} = (5,3)$ en $\mathcal{B}'$.

## Problema 18

Sea $\mathcal{B} = \{ \mathbf{v}_1, \mathbf{v}_2, \mathbf{v}_3 \}$ una base ortogonal de $\mathbb{R}^3$. Expresa $\mathbf{u} = (a,b,c)$ como combinación lineal de los vectores de $\mathcal{B}$ usando el teorema de proyección ortogonal (coordenadas en base ortogonal sin resolver sistemas).

## Problema 19

Explica por qué rotar los ejes coordenados en $\mathbb{R}^2$ un ángulo $\theta$ equivale a un cambio de base ortonormal. Construye la matriz de rotación para $\theta = 60^\circ$ y verifica que es ortogonal.

## Problema 20

Una matriz $A$ tiene espacio nulo de dimensión 2 y es de tamaño $4 \times 6$. ¿Cuál es el rango de $A$? ¿Y la dimensión del espacio columna? ¿Puede el espacio fila tener dimensión 1?

---

**Referencias:**
- [[Recursos/Introduccion al algebra lineal - Anton.pdf|Anton, Sec. 5.5-5.6 y 6.3-6.5]]
- [[Recursos/BASES ORTOGONALES Y ORTONORMALES-PROCESO DE GRAM-SCHMIDT.pdf|Guía: Bases ortogonales]]
- [[Recursos/MATRICES ORTOGONALES-EL PROBLEMA DEL CAMBIO DE BASE.pdf|Guía: Matrices ortogonales y cambio de base]]
- [[Recursos/Sugerencias de estudio-AL- Bases- Dimensión-Bases de los espacios matriciales.pdf|Guía: Bases y dimensión]]
