---
concepto_clave: "Cinemática del Punto"
tipo: concepto
tema: "fisica_i/cinematica"
subtema: "cinematica_punto"
libro:
  autor: "Serway"
  edicion: "7ed"
  volumen: 1
  paginas: "21-40"
guias_iua:
  - "CINEMÁTICA DEL PUNTO - VELOCIDAD Y ACELERACIÓN - M.R.U. - M.R.U.V. - APLICACIONES - C. LIBRE - T. VERTICAL"
dependencias:
  - "[[01-Introduccion/01-Medicion-y-Unidades]]"
  - "[[01-Introduccion/02-Magnitudes-Escalares-y-Vectoriales]]"
aplicaciones:
  - "[[02-Cinematica/01-MRU-y-MRUV]]"
  - "[[02-Cinematica/03-Movimiento-de-Projectile]]"
dificultad: media
estado: pendiente
tags:
  - fisica_i
  - fisica_i/cinematica
  - fisica_i/punto_material
  - fisica_i/trayectoria
aliases:
  - "Punto Material"
  - "Trayectoria"
  - "Velocidad Instantánea"
  - "Aceleración Instantánea"
---

# Cinemática del Punto

> [!tip] Concepto Central
> La cinemática describe **cómo** se mueve un cuerpo, sin considerar las fuerzas que causan el movimiento. El **punto material** es una abstracción que simplifica el análisis.

---

## Definiciones Fundamentales

| Concepto | Definición |
|----------|-----------|
| **Punto material** | Abstracción de un cuerpo cuyas dimensiones son despreciables comparadas con la escala del problema |
| **Trayectoria** | Curva que describe la posición de un punto material en el espacio |
| **Posición** | Vector que va desde un origen fijo hasta el punto material: $\vec{r}(t)$ |
| **Desplazamiento** | Variación del vector posición: $\Delta\vec{r} = \vec{r}_f - \vec{r}_i$ |
| **Distancia recorrida** | Longitud total del camino recorrido (escalar, siempre creciente) |

> [!warning] Distinción Importante
> **Desplazamiento** ≠ **Distancia recorrida**
> - El desplazamiento es un vector que depende solo de los puntos inicial y final.
> - La distancia recorrida es un escalar que suma todo el camino.

---

## Velocidad

### Velocidad Promedio

$$\vec{v}_{\text{prom}} = \frac{\Delta\vec{r}}{\Delta t} = \frac{\vec{r}_f - \vec{r}_i}{t_f - t_i}$$

### Velocidad Instantánea

$$\vec{v} = \lim_{\Delta t \to 0} \frac{\Delta\vec{r}}{\Delta t} = \frac{d\vec{r}}{dt}$$

- Es un **vector** tangente a la trayectoria.
- Su magnitud $|\vec{v}|$ se llama **rapidez** (escalar).

---

## Aceleración

### Aceleración Promedio

$$\vec{a}_{\text{prom}} = \frac{\Delta\vec{v}}{\Delta t}$$

### Aceleración Instantánea

$$\vec{a} = \lim_{\Delta t \to 0} \frac{\Delta\vec{v}}{\Delta t} = \frac{d\vec{v}}{dt} = \frac{d^2\vec{r}}{dt^2}$$

---

## Tipos de Movimiento

| Tipo | Trayectoria | Ejemplo |
|------|-------------|---------|
| **Unidimensional** | Recta | M.R.U., M.R.U.V. |
| **Bidimensional** | Plano | Proyectil, MCU |
| **Tridimensional** | Espacio | Movimiento planetario |

### Clasificación por Aceleración

```mermaid
graph TD
    A["Movimiento"] --> B{"¿Aceleración?"}
    B -->|"a = 0"| C["Movimiento Uniforme<br/>(velocidad constante)"]
    B -->|"a = constante ≠ 0"| D["Movimiento Uniformemente Acelerado"]
    B -->|"a = variable"| E["Movimiento con Aceleración Variable"]
    
    D --> D1["Rectilíneo: M.R.U.V."]
    D --> D2["Circular: M.C.U.A."]
    D --> D3["Proyectil (composición)"]
```

---

## Diagramas de Movimiento

### Diagrama de Posición vs. Tiempo ($x$ vs. $t$)
- **Pendiente** = Velocidad instantánea
- Recta horizontal → $v = 0$ (reposo)
- Recta inclinada → MRU
- Curva → MRUV (parábola)

### Diagrama de Velocidad vs. Tiempo ($v$ vs. $t$)
- **Pendiente** = Aceleración
- **Área bajo la curva** = Desplazamiento
- Recta horizontal → $a = 0$ (MRU)
- Recta inclinada → $a = \text{cte}$ (MRUV)

### Diagrama de Aceleración vs. Tiempo ($a$ vs. $t$)
- **Área bajo la curva** = Cambio de velocidad

> [!tip] Regla de los Diagramas
> En cada diagrama, la pendiente relaciona con la variable "una nivel arriba" y el área con "una nivel abajo".

---

## Ejemplo Resuelto

> [!example] Problema
> La posición de una partícula está dada por $x(t) = 3t^2 - 2t + 1$ (en metros). Halle:
> a) Posición en $t = 2$ s
> b) Velocidad en $t = 2$ s
> c) Aceleración

**Solución:**

a) Posición:
$$x(2) = 3(4) - 2(2) + 1 = 12 - 4 + 1 = 9 \text{ m}$$

b) Velocidad (derivada de posición):
$$v(t) = \frac{dx}{dt} = 6t - 2$$
$$v(2) = 6(2) - 2 = 10 \text{ m/s}$$

c) Aceleración (derivada de velocidad):
$$a(t) = \frac{dv}{dt} = 6 \text{ m/s}^2$$

La aceleración es constante → es un **M.R.U.V.**

---

## Referencias

### Libro: Serway 7ed Vol.1
- Capítulo 2: Movimiento a lo largo de una recta
- Secciones 2.1-2.3
- Páginas: 21-40

### Guías IUA
- [[02-Cinematica/Recursos/CINEMÁTICA DEL PUNTO - VELOCIDAD Y ACELERACIÓN - M.R.U. - M.R.U.V. - APLICACIONES - C. LIBRE - T. VERTICAL - IUA.pdf|Guía 2: Cinemática del Punto]]

---

## Enlaces Relacionados

- [[02-Cinematica/01-MRU-y-MRUV]] — Casos particulares
- [[02-Cinematica/03-Movimiento-de-Projectile]] — Movimiento en 2D
- [[02-Cinematica/04-MCU-y-MCUniformemente-Acelerado]] — Movimiento circular
- [[01-Introduccion/02-Magnitudes-Escalares-y-Vectoriales]] — Vectores
