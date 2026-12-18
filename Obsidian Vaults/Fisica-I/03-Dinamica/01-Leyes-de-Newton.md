---
concepto_clave: "Leyes de Newton"
tipo: concepto
tema: "fisica_i/dinamica"
subtema: "leyes_newton"
libro:
  autor: "Serway"
  edicion: "7ed"
  volumen: 1
  paginas: "101-130"
guias_iua:
  - "FUERZA - LEYES DE NEWTON - DCL - APLICACIONES"
dependencias:
  - "[[02-Cinematica/01-MRU-y-MRUV]]"
  - "[[01-Introduccion/02-Magnitudes-Escalares-y-Vectoriales]]"
aplicaciones:
  - "[[03-Dinamica/02-Diagrama-de-Cuerpo-Libre]]"
  - "[[03-Dinamica/03-Friccion]]"
  - "[[03-Dinamica/04-Movimiento-Circular]]"
dificultad: media
estado: pendiente
tags:
  - fisica_i
  - fisica_i/dinamica
  - fisica_i/leyes_newton
  - fisica_i/fuerza
aliases:
  - "Primera Ley de Newton"
  - "Segunda Ley de Newton"
  - "Tercera Ley de Newton"
  - "Ley de Inercia"
  - "F = ma"
---

# Leyes de Newton

> [!tip] Concepto Central
> Las tres leyes de Newton son los **pilares de la mecánica clásica**. Describen cómo las fuerzas afectan el movimiento de los cuerpos. La **segunda ley** ($\vec{F} = m\vec{a}$) es la ecuación fundamental de la dinámica.

---

## Primera Ley de Newton (Ley de Inercia)

> [!quote] Enunciado
> "Un cuerpo permanece en reposo o en movimiento rectilíneo uniforme a menos que una fuerza neta externa actúe sobre él."

### Conceptos Clave

- **Inercia:** Tendencia de un cuerpo a resistir cambios en su estado de movimiento.
- **Sistema inercial:** Marco de referencia donde se cumple la primera ley (no acelerado).
- **Fuerza neta:** Vector suma de todas las fuerzas que actúan sobre un cuerpo: $\sum \vec{F} = \vec{0}$

### Implicaciones
- Si $\sum \vec{F} = 0$, entonces $\vec{a} = 0$ → $\vec{v} = \text{constante}$
- El reposo ($\vec{v} = 0$) es un caso particular de movimiento con velocidad constante.

---

## Segunda Ley de Newton (Ley Fundamental)

> [!quote] Enunciado
> "La aceleración de un cuerpo es directamente proporcional a la fuerza neta que actúa sobre él e inversamente proporcional a su masa."

$$\sum \vec{F} = m\vec{a}$$

### Componentes

| Magnitud | Significado | Unidad SI |
|----------|-------------|-----------|
| $\sum \vec{F}$ | Fuerza neta (vector suma de todas las fuerzas) | Newton (N) = kg·m/s² |
| $m$ | Masa del cuerpo (escalar, siempre positiva) | kilogramo (kg) |
| $\vec{a}$ | Aceleración del cuerpo (vector) | m/s² |

> [!info] Interpretación
> La segunda ley es una **ecuación vectorial**. Se aplica componente por componente:
> $$\sum F_x = ma_x, \quad \sum F_y = ma_y, \quad \sum F_z = ma_z$$

### Unidad de Fuerza: el Newton

$$1 \text{ N} = 1 \text{ kg} \cdot \text{m/s}^2$$

> [!note] Relación con el Peso
> El **peso** de un cuerpo es la fuerza gravitatoria sobre él:
> $$\vec{W} = m\vec{g}$$
> donde $g = 9.8$ m/s² (aceleración de gravedad en la superficie terrestre).
> No confundir **peso** (fuerza, N) con **masa** (inercia, kg).

---

## Tercera Ley de Newton (Acción y Reacción)

> [!quote] Enunciado
> "Para cada acción hay una reacción igual en magnitud pero opuesta en dirección."

$$\vec{F}_{A \to B} = -\vec{F}_{B \to A}$$

### Características
- Las fuerzas de acción y reacción actúan sobre **cuerpos diferentes**.
- Son del **mismo tipo** (ambas de contacto, ambas gravitatorias, etc.).
- **Nunca** se cancelan porque actúan sobre distintos cuerpos.

> [!warning] Error Común
> La tercera ley **NO** significa que las fuerzas se cancelen. Si actúan sobre el mismo cuerpo, no son acción-reacción.

---

## Fuerzas Comunes

| Fuerza | Símbolo | Descripción |
|--------|---------|-------------|
| Peso | $\vec{W}$ | $W = mg$, hacia abajo |
| Normal | $\vec{N}$ | Perpendicular a la superficie de contacto |
| Tensión | $\vec{T}$ | A lo largo de una cuerda/cable |
| Fricción | $\vec{f}$ | Paralela a la superficie, opuesta al movimiento |
| Elástica (resorte) | $\vec{F}_s$ | $F_s = -kx$ (Ley de Hooke) |

---

## Diagrama: Las Tres Leyes

```mermaid
graph TD
    A["Leyes de Newton"] --> B["1ª Ley: Inercia"]
    A --> C["2ª Ley: F = ma"]
    A --> D["3ª Ley: Acción-Reacción"]
    
    B --> B1["Si ΣF = 0 → a = 0"]
    B --> B2["v = constante"]
    
    C --> C1["ΣF = ma"]
    C --> C2["Fuerza = masa × aceleración"]
    
    D --> D1["F_AB = -F_BA"]
    D --> D2["Igual magnitud, sentido opuesto"]
    D --> D3["Actúan sobre cuerpos diferentes"]
```

---

## Ejemplo Resuelto

> [!example] Problema
> Una caja de 10 kg se empuja con una fuerza horizontal de 40 N sobre una superficie sin fricción. ¿Cuál es su aceleración?

**Solución:**

Por la segunda ley de Newton:
$$\sum F_x = ma_x$$
$$40 \text{ N} = (10 \text{ kg}) \cdot a_x$$
$$a_x = \frac{40}{10} = 4 \text{ m/s}^2$$

**Verificación dimensional:** $\frac{N}{kg} = \frac{kg \cdot m/s^2}{kg} = m/s^2$ ✓

---

## Errores Comunes

> [!warning] Alertas
> 1. **Confundir fuerza neta con fuerza aplicada:** $\sum \vec{F}$ incluye **todas** las fuerzas (peso, normal, fricción, etc.).
> 2. **Usar la masa en lugar del peso:** En la segunda ley se usa masa (kg), no peso (N).
> 3. **Asumir que hay movimiento cuando hay fuerza:** Si $\sum \vec{F} = 0$, no hay aceleración (puede haber velocidad constante).
> 4. **Confundir acción-reacción:** Actúan sobre cuerpos distintos, no sobre el mismo.

---

## Referencias

### Libro: Serway 7ed Vol.1
- Capítulo 4: Las leyes de Newton
- Secciones 4.1-4.4
- Páginas: 101-130

### Guías IUA
- [[03-Dinamica/Recursos/FUERZA - LEYES DE NEWTON - DCL - APLICACIONES - IUA.pdf|Guía 4: Fuerza y Leyes de Newton]]

---

## Enlaces Relacionados

- [[03-Dinamica/02-Diagrama-de-Cuerpo-Libre]] — Aplicación práctica de las leyes
- [[03-Dinamica/03-Friccion]] — Fuerza de fricción
- [[03-Dinamica/04-Movimiento-Circular]] — Fuerza centrípeta
- [[03-Dinamica/05-Trabajo-y-Energia]] — Trabajo de fuerzas
- [[02-Cinematica/01-MRU-y-MRUV]] — Cinemática (el "cómo")
