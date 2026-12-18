---
concepto_clave: "Movimiento de Proyectil"
tipo: concepto
tema: "fisica_i/cinematica"
subtema: "proyectiles"
libro:
  autor: "Serway"
  edicion: "7ed"
  volumen: 1
  paginas: "68-80"
guias_iua:
  - "CINEMÁTICA DE UNA PARTÍCULA - MOV. DE UN PROYECTIL - MOVIMIENTO CIRCULAR UNIFORME Y NO UNIFORME"
dependencias:
  - "[[02-Cinematica/01-MRU-y-MRUV]]"
  - "[[01-Introduccion/02-Magnitudes-Escalares-y-Vectoriales]]"
aplicaciones:
  - "[[02-Cinematica/04-MCU-y-MCUniformemente-Acelerado]]"
dificultad: media-alta
estado: pendiente
tags:
  - fisica_i
  - fisica_i/cinematica
  - fisica_i/proyectiles
  - fisica_i/tiro_oblicuo
aliases:
  - "Tiro Oblicuo"
  - "Tiro Parabólico"
  - "Movimiento Parabólico"
  - "Trayectoria Parabólica"
---

# Movimiento de un Proyectil

> [!tip] Concepto Central
> El movimiento de proyectil es la **composición de un movimiento horizontal uniforme** (MRU) con un **movimiento vertical uniformemente acelerado** (MRUV por gravedad). La trayectoria resultante es una **parábola**.

---

## Descomposición del Movimiento

Un proyectil lanzado con velocidad inicial $v_0$ y ángulo $\theta$ respecto de la horizontal:

### Componentes de la Velocidad Inicial

$$v_{0x} = v_0 \cos\theta$$
$$v_{0y} = v_0 \sin\theta$$

```
        y ↑
          │      ╱ v₀
          │     ╱
          │    ╱ θ
          │   ╱
          │  ╱
          │ ╱
          │╱─────────→ x
```

---

## Ecuaciones de Movimiento

### Eje Horizontal ($x$) — Sin aceleración

$$x(t) = v_{0x} \cdot t = v_0 \cos\theta \cdot t$$

$$v_x(t) = v_0 \cos\theta = \text{constante}$$

### Eje Vertical ($y$) — Aceleración $g$

$$y(t) = v_{0y} \cdot t - \frac{1}{2}gt^2 = v_0 \sin\theta \cdot t - \frac{1}{2}gt^2$$

$$v_y(t) = v_{0y} - gt = v_0 \sin\theta - gt$$

> [!info] Independencia de los Ejes
> Los movimientos horizontal y vertical son **independientes**. La gravedad solo afecta al eje vertical.

---

## Trayectoria Parabólica

Eliminando el tiempo $t$ de las ecuaciones:

$$t = \frac{x}{v_0 \cos\theta}$$

Sustituyendo en $y(t)$:

$$y = x \tan\theta - \frac{g x^2}{2 v_0^2 \cos^2\theta}$$

Esta es la ecuación de una **parábola**.

---

## Momentos Clave del Vuelo

### Altura Máxima ($y_{\text{max}}$)

Se alcanza cuando $v_y = 0$:

$$t_{\text{subida}} = \frac{v_0 \sin\theta}{g}$$

$$y_{\text{max}} = \frac{v_0^2 \sin^2\theta}{2g}$$

### Alcance Máximo ($R$)

Es la distancia horizontal cuando $y = 0$ (vuelta al nivel de lanzamiento):

$$t_{\text{vuelo}} = \frac{2 v_0 \sin\theta}{g}$$

$$R = \frac{v_0^2 \sin(2\theta)}{g}$$

> [!note] Ángulo de Alcance Máximo
> El alcance es máximo cuando $\sin(2\theta) = 1$, es decir, $\theta = 45°$.

### Tiempo Total de Vuelo

$$T = \frac{2 v_0 \sin\theta}{g}$$

---

## Resumen de Fórmulas

| Cantidad | Fórmula |
|----------|---------|
| $v_{0x}$ | $v_0 \cos\theta$ |
| $v_{0y}$ | $v_0 \sin\theta$ |
| $x(t)$ | $v_0 \cos\theta \cdot t$ |
| $y(t)$ | $v_0 \sin\theta \cdot t - \frac{1}{2}gt^2$ |
| $y_{\text{max}}$ | $\frac{v_0^2 \sin^2\theta}{2g}$ |
| $R$ | $\frac{v_0^2 \sin(2\theta)}{g}$ |
| $T$ | $\frac{2v_0 \sin\theta}{g}$ |

---

## Ejemplo Resuelto

> [!example] Problema
> Un proyectil se lanza con $v_0 = 20$ m/s a $\theta = 30°$. Calcule:
> a) Componentes de velocidad inicial
> b) Altura máxima
> c) Alcance
> d) Tiempo de vuelo

**Solución:**

a) Componentes:
$$v_{0x} = 20\cos(30°) = 20(0.866) = 17.3 \text{ m/s}$$
$$v_{0y} = 20\sin(30°) = 20(0.5) = 10 \text{ m/s}$$

b) Altura máxima:
$$y_{\text{max}} = \frac{(10)^2}{2(9.8)} = \frac{100}{19.6} = 5.10 \text{ m}$$

c) Alcance:
$$R = \frac{(20)^2 \sin(60°)}{9.8} = \frac{400(0.866)}{9.8} = 35.3 \text{ m}$$

d) Tiempo de vuelo:
$$T = \frac{2(10)}{9.8} = 2.04 \text{ s}$$

---

## Diagrama: Trayectoria del Proyectil

```mermaid
graph TD
    A["Lanzamiento<br/>(x₀, y₀)"] -->|"v₀, θ"| B["Punto más alto<br/>v_y = 0"]
    B -->|"Solo v_x"| C["Caída"]
    C --> D["Impacto<br/>(x = R, y = 0)"]
    
    subgraph "Ejes"
        E["Horizontal: MRU<br/>vₓ = v₀cosθ"]
        F["Vertical: MRUV<br/>a = -g"]
    end
```

---

## Casos Especiales

### Lanzamiento Horizontal ($\theta = 0°$)

$$v_{0x} = v_0, \quad v_{0y} = 0$$
$$y = -\frac{1}{2}gt^2$$
$$x = v_0 t$$

La trayectoria es una parábola invertida.

### Lanzamiento Vertical ($\theta = 90°$)

Se reduce al **tiro vertical** (movimiento en una dimensión).

---

## Errores Comunes

> [!warning] Alertas
> 1. **Usar $g = 10$ m/s² en vez de 9.8:** Solo se acepta si el problema lo indica.
> 2. **Olvidar que $v_x$ es constante:** No hay aceleración horizontal (sin aire).
> 3. **Confundir alcance con distancia total recorrida:** El alcance es solo la distancia horizontal neta.
> 4. **No descomponer la velocidad inicial:** Siempre trabajar con componentes.

---

## Referencias

### Libro: Serway 7ed Vol.1
- Capítulo 3: Movimiento en dos dimensiones
- Sección 3.4: Movimiento de proyectiles
- Páginas: 68-80

### Guías IUA
- [[02-Cinematica/Recursos/CINEMÁTICA DE UNA PARTÍCULA - MOV. DE UN PROYECTIL - MOVIMIENTO CIRCULAR UNIFORME Y NO UNIFORME - IUA.pdf|Guía 3: Cinemática de una Partícula]]

---

## Enlaces Relacionados

- [[02-Cinematica/01-MRU-y-MRUV]] — MRU y MRUV en 1D
- [[02-Cinematica/02-Caida-Libre-y-Tiro-Vertical]] — Caso vertical
- [[02-Cinematica/04-MCU-y-MCUniformemente-Acelerado]] — Movimiento circular
- [[01-Introduccion/02-Magnitudes-Escalares-y-Vectoriales]] — Vectores y componentes
