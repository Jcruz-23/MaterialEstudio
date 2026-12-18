---
concepto_clave: "Sistema Masa-Resorte"
tipo: concepto
tema: "fisica_i/oscilaciones"
subtema: "masa_resorte"
libro:
  autor: "Serway"
  edicion: "7ed"
  volumen: 1
  paginas: "420-445"
guias_iua:
  - "OSCILACIONES - MOVIMIENTO OSCILATORIO - SISTEMA MASA RESORTE"
dependencias:
  - "[[06-Oscilaciones/01-Movimiento-Oscilatorio-Simple]]"
  - "[[03-Dinamica/01-Leyes-de-Newton]]"
aplicaciones:
  - "[[06-Oscilaciones/01-Movimiento-Oscilatorio-Simple]]"
  - "[[03-Dinamica/05-Trabajo-y-Energia]]"
dificultad: media
estado: pendiente
tags:
  - fisica_i
  - fisica_i/oscilaciones
  - fisica_i/masa_resorte
  - fisica_i/ley_hooke
aliases:
  - "Ley de Hooke"
  - "Constante del Resorte"
  - "Frecuencia Natural"
  - "Resorte"
---

# Sistema Masa-Resorte

> [!tip] Concepto Central
> El sistema masa-resorte es la implementación física más directa del MAS. Un bloque conectado a un resorte oscila alrededor de su posición de equilibrio bajo la acción de la fuerza restauradora del resorte.

---

## Ley de Hooke

$$F_s = -kx$$

donde:
- $F_s$: fuerza del resorte (restauradora)
- $k$: constante del resorte (rigidez, en N/m)
- $x$: deformación desde la posición de equilibrio

> [!warning] Signo Negativo
> La fuerza es restauradora: se opone al desplazamiento. Si el bloque se mueve a la derecha ($x > 0$), el resorte tira a la izquierda ($F < 0$).

---

## Análisis del Movimiento

### Aplicando la Segunda Ley de Newton

$$\sum F = ma$$
$$-kx = ma$$
$$a = -\frac{k}{m}x$$

La aceleración es proporcional al desplazamiento y de sentido opuesto → **MAS**.

### Frecuencia Natural

$$\omega = \sqrt{\frac{k}{m}}$$

$$f = \frac{1}{2\pi}\sqrt{\frac{k}{m}}$$

$$T = 2\pi\sqrt{\frac{m}{k}}$$

> [!note] Interpretación
> - Mayor $k$ (resorte más rígido) → mayor $\omega$, menor $T$ (oscila más rápido)
> - Mayor $m$ → menor $\omega$, mayor $T$ (oscila más lento)

---

## Posición de Equilibrio

La posición de equilibrio es donde la fuerza neta es cero. Para un resorte vertical:

$$k\delta = mg$$

$$\delta = \frac{mg}{k}$$

donde $\delta$ es la elongación estática del resorte.

> [!info] Oscilación Vertical
> Para un sistema masa-resorte vertical, se puede medir $x$ desde la posición de equilibrio (elongada por el peso). La ecuación de movimiento es la misma del MAS.

---

## Ejemplo Resuelto: Resorte Horizontal

> [!example] Problema
> Un bloque de 0.2 kg se conecta a un resorte de $k = 50$ N/m. Se comprime 5 cm y se suelta. Determine:
> a) Frecuencia y período
> b) Energía mecánica
> c) Velocidad cuando $x = 2$ cm
> d) Posición cuando $v = 0.5$ m/s

**Solución:**

a) Frecuencia y período:
$$\omega = \sqrt{\frac{k}{m}} = \sqrt{\frac{50}{0.2}} = \sqrt{250} = 15.8 \text{ rad/s}$$
$$f = \frac{\omega}{2\pi} = \frac{15.8}{2\pi} = 2.52 \text{ Hz}$$
$$T = \frac{1}{f} = 0.397 \text{ s}$$

b) Energía mecánica:
$$E = \frac{1}{2}kA^2 = \frac{1}{2}(50)(0.05)^2 = 0.0625 \text{ J}$$

c) Velocidad cuando $x = 0.02$ m:
$$E = K + U = \frac{1}{2}mv^2 + \frac{1}{2}kx^2$$
$$0.0625 = \frac{1}{2}(0.2)v^2 + \frac{1}{2}(50)(0.02)^2$$
$$0.0625 = 0.1v^2 + 0.01$$
$$v^2 = \frac{0.0525}{0.1} = 0.525$$
$$v = 0.725 \text{ m/s}$$

d) Posición cuando $v = 0.5$ m/s:
$$0.0625 = \frac{1}{2}(0.2)(0.5)^2 + \frac{1}{2}(50)x^2$$
$$0.0625 = 0.025 + 25x^2$$
$$x^2 = \frac{0.0375}{25} = 0.0015$$
$$x = 0.0387 \text{ m} = 3.87 \text{ cm}$$

---

## Diagrama: Sistema Masa-Resorte

```mermaid
graph TD
    A["Sistema Masa-Resorte"] --> B["Ley de Hooke: F = -kx"]
    B --> C["MAS: a = -(k/m)x"]
    C --> D["ω = √(k/m)"]
    D --> E["T = 2π√(m/k)"]
    D --> F["f = (1/2π)√(k/m)"]
    
    G["Energía"] --> H["U = ½kx² (potencial)"]
    G --> I["K = ½mv² (cinética)"]
    G --> J["E = ½kA² (total)"]
```

```
Posición de equilibrio
        │
  ──────●──────  x = 0 (equilibrio)
   ╱╱╱╱╱│
  ╱╱╱╱╱ │  (resorte)
  ╱╱╱╱╱  │
  ●──────●──────
  pared  bloque
         │
         ↓ mg
```

---

## Referencias

### Libro: Serway 7ed Vol.1
- Capítulo 14: Movimiento oscilatorio
- Sección 14.2: Sistema masa-resorte
- Páginas: 420-445

### Guías IUA
- [[06-Oscilaciones/Recursos/OSCILACIONES - MOVIMIENTO OSCILATORIO - SISTEMA MASA RESORTE - IUA.pdf|Guía 13: Oscilaciones]]

---

## Enlaces Relacionados

- [[06-Oscilaciones/01-Movimiento-Oscilatorio-Simple]] — Teoría general del MAS
- [[03-Dinamica/01-Leyes-de-Newton]] — Segunda ley de Newton
- [[03-Dinamica/05-Trabajo-y-Energia]] — Energía mecánica
- [[01-Introduccion/02-Magnitudes-Escalares-y-Vectoriales]] — Vectores
