---
concepto_clave: "Integración por Partes"
tipo: "procedimiento"
dependencias:
  - "[[Teorema Fundamental del Cálculo]]"
  - "[[Derivada del producto]]"
  - "[[Integral Indefinida]]"
aplicaciones:
  - "[[Integrales de ln(x), arcsin, etc]]"
  - "[[Series de Fourier - coeficientes]]"
  - "[[EDOs lineales - factor integrante]]"
referencia_bibliografica_especifica: "Stewart 7.1, pp. 460-468"
dificultad: "media"
estado: "pendiente"
tags:
  - "calculo/integrales/tecnicas/partes"
---

# Integración por Partes

## Fórmula

$$\int u\,dv = uv - \int v\,du$$

Se deriva de la regla del producto: $(uv)' = u'v + uv'$

## Algoritmo

1. Identificar $u$ y $dv$ en el integrando
2. Calcular $du = u'\,dx$
3. Calcular $v = \int dv$
4. Sustituir en la fórmula
5. Evaluar $\int v\,du$ (debe ser más simple)

## Regla LIATE (para elegir $u$)

```
L - Logarítmicas (ln x)
I - Inversas trigonométricas (arcsin, arctan)
A - Algebraicas (x^n, polinomios)
T - Trigonométricas (sin x, cos x)
E - Exponenciales (e^x, a^x)
```

**$u$ = la función que aparece primero en LIATE**

## Fundamento Teórico

Este método se basa en la [[Regla del producto]] para derivadas y el [[Teorema Fundamental del Cálculo]].

## Variantes

- **Integración por partes cíclica:** cuando al aplicar la fórmula dos veces se recupera la integral original (ej: $\int e^x \sin x\,dx$)
- **Integración por partes tabular:** cuando $u$ es un polinomio, se puede organizar en tabla

## Ejemplo Rápido

$$\int x e^x\,dx$$
$u = x$, $dv = e^x\,dx$
$du = dx$, $v = e^x$
$$\int x e^x\,dx = x e^x - \int e^x\,dx = x e^x - e^x + C$$

## Conexiones

## 📖 Ver en el libro

- [[Recursos/Stewart_Ch7.pdf#page=1\|Stewart 7.1, p. 460]] — Integración por partes

- **Concepto base:** [[Teorema Fundamental del Cálculo]]
- **Técnica similar:** [[Sustitución Trigonométrica]] (otra forma de reescribir integrales)
- **Aplicación:** [[Método del Factor Integrante]] en EDOs
