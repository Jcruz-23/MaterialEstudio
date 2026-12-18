---
concepto_clave: "Convergencia de Series"
tipo: "concepto"
dependencias:
  - "[[Sucesiones]]"
  - "[[Límite]]"
  - "[[Sumas parciales]]"
aplicaciones:
  - "[[Aproximación de funciones]]"
  - "[[Series de Taylor]]"
  - "[[EDOs - Soluciones en serie]]"
referencia_bibliografica_especifica: "Stewart 11.2, pp. 704-712"
dificultad: "media"
estado: "pendiente"
tags:
  - "series/convergencia/definicion"
---

# Convergencia de Series

## Definición

Dada una serie $\sum_{n=1}^\infty a_n$, sea $s_n = \sum_{i=1}^n a_i$ la n-ésima suma parcial. La serie converge si $\lim_{n \to \infty} s_n = L$ (finito).

Si el límite no existe o es infinito, la serie diverge.

## Condición Necesaria

Si $\sum a_n$ converge, entonces $\lim_{n \to \infty} a_n = 0$.

**Cuidado:** Lo contrario **no** es cierto (ej: serie armónica).

## Clasificación de Series Comunes

| Serie | Forma | Converge si |
|-------|-------|-------------|
| Geométrica | $\sum ar^{n-1}$ | $\|r\| < 1$ |
| Armónica | $\sum 1/n$ | Nunca |
| p-series | $\sum 1/n^p$ | $p > 1$ |

## Dependencias

- [[Sucesiones]] — las sumas parciales son una sucesión

## 📖 Ver en el libro

- [[Recursos/Stewart_Ch11.pdf#page=11\|Stewart 11.2, p. 704]] — Series y convergencia
- [[Recursos/SUCESIONES - LÍMITE DE UNA SUCESIÓN.pdf\|Guía: Sucesiones]]
- [[Recursos/SERIES - DEFINICIÓN-LA SERIE GEOMÉTRICA (1a Parte).pdf\|Guía: Series - Parte 1]]

## Procedimientos Relacionados

- [[Criterio de la Razón]]
- [[Criterio de la Integral]]
- [[Criterio de Comparación]]
