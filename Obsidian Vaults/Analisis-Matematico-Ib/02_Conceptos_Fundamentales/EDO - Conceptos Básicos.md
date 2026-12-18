---
concepto_clave: "EDO - Conceptos Básicos"
tipo: "concepto"
dependencias:
  - "[[Derivada]]"
  - "[[Integral Indefinida]]"
aplicaciones:
  - "[[Modelado matemático]]"
  - "[[Física - Cinética]]"
  - "[[Circuitos eléctricos]]"
referencia_bibliografica_especifica: "Stewart 9.1, pp. 590-598"
dificultad: "facil"
estado: "pendiente"
tags:
  - "edo/fundamentos/definicion"
---

# EDO - Conceptos Básicos

## Definición

Ecuación que involucra una función desconocida $y(x)$ y sus derivadas.

**Ejemplo:** $\frac{dy}{dx} = 2x$ → solución: $y = x^2 + C$

## Terminología

| Término | Significado |
|---------|-------------|
| **Orden** | Mayor derivada presente |
| **Lineal** | $y$ y sus derivadas aparecen linealmente |
| **PVI** | EDO + condición inicial $y(x_0) = y_0$ |
| **Solución general** | Familia de soluciones con constante(s) |
| **Solución particular** | Solución que satisface una condición inicial |

## Clasificación Rápida

```
EDO
├── 1er orden
│   ├── Lineal: dy/dx + P(x)y = Q(x)
│   ├── Separable: dy/dx = g(x)h(y)
│   └── Exacta: M dx + N dy = 0
└── 2do orden (próximo curso)
```

## Dependencias

- [[Derivada]] — entender qué significa dy/dx
- [[Integral Indefinida]] — resolver EDOs es integrar

## 📖 Ver en el libro

- [[Recursos/Stewart_Ch9.pdf#page=5\|Stewart 9.1, p. 590]] — Conceptos básicos de EDOs
- [[Recursos/ECUACIONES DIFERENCIALES.pdf\|Guía: Ecuaciones Diferenciales]]

## Procedimientos Relacionados

- [[Método de Separación de Variables]]
- [[Método del Factor Integrante]]
