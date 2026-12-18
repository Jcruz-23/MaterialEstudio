---
concepto_clave: "Espacio Fila, Columna y Nulo"
tipo: "concepto"
dependencias:
  - "[[Base y Dimensión]]"
  - "[[Subespacio Vectorial]]"
aplicaciones:
  - "[[Rango y Nulidad]]"
referencia_bibliografica_especifica: "Anton 5.5, pp. 306-319"
dificultad: "media"
estado: "pendiente"
tags:
  - "algebra/espacios/matriciales"
---

# Espacio Fila, Columna y Nulo

## Definiciones

Para $A$ de $m \times n$:

- **Espacio fila:** gen$\{\text{filas de } A\} \subset \mathbb{R}^n$
- **Espacio columna:** gen$\{\text{columnas de } A\} \subset \mathbb{R}^m$
- **Espacio nulo:** $\{\mathbf{x} \in \mathbb{R}^n \mid A\mathbf{x} = \mathbf{0}\} \subset \mathbb{R}^n$

## Bases

- **Espacio fila:** las filas no nulas de la forma escalonada reducida
- **Espacio columna:** las columnas de $A$ correspondientes a las columnas pivote de la forma escalonada
- **Espacio nulo:** las soluciones básicas del sistema homogéneo

## Propiedades

- Las operaciones elementales NO alteran el espacio fila ni el espacio nulo
- Las operaciones elementales SÍ alteran el espacio columna, pero preservan las relaciones de dependencia entre columnas

## 📖 Ver en el libro

- [[Recursos/Introduccion al algebra lineal - Anton.pdf|Anton 5.5, p. 306]]
- [[Recursos/Sugerencias de estudio-AL- Bases- Dimensión-Bases de los espacios matriciales.pdf|Guía: espacios matriciales]]
