---
concepto_clave: "Sustitución Trigonométrica"
tipo: "procedimiento"
dependencias:
  - "[[Identidades trigonométricas]]"
  - "[[Sustitución Simple]]"
  - "[[Derivadas de funciones trigonométricas inversas]]"
aplicaciones:
  - "[[Integrales con √(a²±x²)]]"
  - "[[Cálculo de áreas de elipses]]"
  - "[[Longitud de arco]]"
referencia_bibliografica_especifica: "Stewart 7.3, pp. 472-478"
dificultad: "dificil"
estado: "pendiente"
tags:
  - "calculo/integrales/tecnicas/sust-trig"
---

# Sustitución Trigonométrica

## Tabla de Sustituciones

| Expresión | Sustitución | Identidad útil |
|-----------|-------------|----------------|
| $\sqrt{a^2 - x^2}$ | $x = a\sin\theta$ | $1 - \sin^2\theta = \cos^2\theta$ |
| $\sqrt{a^2 + x^2}$ | $x = a\tan\theta$ | $1 + \tan^2\theta = \sec^2\theta$ |
| $\sqrt{x^2 - a^2}$ | $x = a\sec\theta$ | $\sec^2\theta - 1 = \tan^2\theta$ |

## Algoritmo

1. Identificar la forma radical → elegir sustitución
2. Sustituir $x$, $dx$ y simplificar usando la identidad
3. Integrar en términos de $\theta$
4. Regresar a $x$ usando el triángulo rectángulo correspondiente

## Triángulo de Referencia

```
    /|
 a / | √(a² - x²)
  /  |
 /θ__|
   x

sin θ = x/a, cos θ = √(a²-x²)/a, etc.
```

## Dependencias

- [[Identidades trigonométricas]] — necesarias para simplificar
- [[Sustitución Simple]] — necesaria para entender el mecanismo

## 📖 Ver en el libro

- [[Recursos/Stewart_Ch7.pdf#page=15\|Stewart 7.3, p. 474]] — Sustitución trigonométrica

## Conexiones

- **Concepto base:** [[Integral Definida]]
- **Técnica hermana:** [[Fracciones Parciales]]
- **Aplicación:** [[Ej: Longitud de arco]]
