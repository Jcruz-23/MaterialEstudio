---
concepto_clave: "Criterio de la Razón"
tipo: "procedimiento"
dependencias:
  - "[[Convergencia de Series]]"
  - "[[Límite]]"
aplicaciones:
  - "[[Radio de convergencia de series de potencias]]"
  - "[[Series con factoriales]]"
  - "[[Series con exponenciales]]"
referencia_bibliografica_especifica: "Stewart 11.6, pp. 734-740"
dificultad: "facil"
estado: "pendiente"
tags:
  - "series/criterios/razon"
---

# Criterio de la Razón

## Enunciado

Para la serie $\sum a_n$, sea:

$$L = \lim_{n \to \infty} \left|\frac{a_{n+1}}{a_n}\right|$$

- $L < 1$ → **converge absolutamente**
- $L > 1$ → **diverge**
- $L = 1$ → **no concluye** (usar otro criterio)

## Algoritmo

1. Escribir $a_{n+1}$ y $a_n$
2. Calcular $\frac{a_{n+1}}{a_n}$ y simplificar
3. Tomar el límite $n \to \infty$
4. Comparar $L$ con 1

## Cuándo Usarlo

Ideal para series con:
- Factoriales: $n!$, $(2n)!$
- Exponenciales: $r^n$, $e^{n}$
- Potencias n-ésimas: $a^n$

## Dependencias

- [[Convergencia de Series]] — entender qué significa convergencia
- [[Límite]] — operación fundamental del criterio

## Fundamento Teórico

Compara la serie con una [[Serie Geométrica]]. Si el cociente tiende a $L < 1$, eventualmente los términos decrecen geométricamente.

## 📖 Ver en el libro

- [[Recursos/Stewart_Ch11.pdf#page=43\|Stewart 11.6, p. 734]] — Criterio de la razón
- [[Recursos/Apellido y Nombre_ - SERIES - CRITERIOS DE ANÁLISIS DE CONVERGENCIA (2a Parte).pdf\|Guía: Criterios de convergencia]]

## Conexiones

- **Aplicación principal:** [[Series de Potencias]] — encontrar el radio de convergencia
- **Criterio hermano:** [[Criterio de la Raíz]] (más efectivo cuando hay exponentes $n$)
