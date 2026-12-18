---
concepto_clave: "Cinemática Rotacional"
tipo: concepto
tema: "fisica_i/rotacion"
subtema: "cinematica_rotacional"
libro:
  autor: "Serway"
  edicion: "7ed"
  volumen: 1
  paginas: "251-280"
guias_iua:
  - "CINEMÁTICA DEL SÓLIDO - VARIABLES ROTACIONALES - M.C.U.V. - ENERGÍA CINÉTICA ROTACIONAL Y MOMENTO DE INERCIA"
dependencias:
  - "[[02-Cinematica/04-MCU-y-MCUniformemente-Acelerado]]"
aplicaciones:
  - "[[04-Rotacion/02-Dinamica-Rotacional]]"
  - "[[04-Rotacion/05-Rototraslacion]]"
dificultad: media
estado: pendiente
tags:
  - fisica_i
  - fisica_i/rotacion
  - fisica_i/cinematica_rotacional
  - fisica_i/variables_rotacionales
aliases:
  - "Variables Rotacionales"
  - "Velocidad Angular"
  - "Aceleración Angular"
  - "MCUV"
  - "Relación Lineal-Angular"
---

# Cinemática del Sólido Rígido

> [!tip] Concepto Central
> Un **sólido rígido** es un cuerpo cuyas partes mantienen distancias fijas entre sí. Su movimiento se describe mediante **variables rotacionales** que son análogas a las lineales.

---

## Variables Rotacionales vs. Lineales

| Lineal | Angular | Unidad | Relación |
|--------|---------|--------|----------|
| Posición $x$ | Posición angular $\theta$ | rad | $x = r\theta$ |
| Velocidad $v$ | Velocidad angular $\omega$ | rad/s | $v = r\omega$ |
| Aceleración $a$ | Aceleración angular $\alpha$ | rad/s² | $a = r\alpha$ |

> [!note] Radián
> El radián es la unidad natural: $1 \text{ rad} = \frac{180°}{\pi} = 57.3°$. Un arco de longitud $s = r\theta$.

---

## Movimiento Circular Uniformemente Variable (MCUV)

Análogo al MRUV pero en rotación:

| MCUV                                                     | MRUV (analogía)                     | 20  |
| -------------------------------------------------------- | ----------------------------------- | --- |
| $\omega = \omega_0 + \alpha t$                           | $v = v_0 + at$                      |     |
| $\theta = \theta_0 + \omega_0 t + \frac{1}{2}\alpha t^2$ | $x = x_0 + v_0 t + \frac{1}{2}at^2$ |     |
| $\omega^2 = \omega_0^2 + 2\alpha(\theta - \theta_0)$     | $v^2 = v_0^2 + 2a(x - x_0)$         |     |

---

## Relaciones Lineal-Angular en un Sólido Rígido

Para un punto a distancia $r$ del eje de rotación:

```
         ●  (punto en el borde)
        ╱│
       ╱ │
      ╱  │ r
     ╱   │
    ╱ θ  │
   ●─────●
   eje   
```

| Magnitud | Relación |
|----------|----------|
| Arco recorrido | $s = r\theta$ |
| Velocidad tangencial | $v = r\omega$ |
| Aceleración tangencial | $a_t = r\alpha$ |
| Aceleración centrípeta | $a_c = r\omega^2 = v^2/r$ |

---

## Ejemplo Resuelto

> [!example] Problema
> Una rueda de radio 0.5 m parte del reposo y acelera a 4 rad/s² durante 3 segundos. Calcule:
> a) Velocidad angular final
> b) Número de vueltas
> c) Velocidad lineal de un punto del borde

**Solución:**

a) Velocidad angular:
$$\omega = \omega_0 + \alpha t = 0 + (4)(3) = 12 \text{ rad/s}$$

b) Ángulo recorrido:
$$\theta = \omega_0 t + \frac{1}{2}\alpha t^2 = 0 + \frac{1}{2}(4)(9) = 18 \text{ rad}$$
$$\text{Vueltas} = \frac{18}{2\pi} = 2.86 \text{ vueltas}$$

c) Velocidad lineal:
$$v = r\omega = (0.5)(12) = 6 \text{ m/s}$$

---

## Diagrama: Relaciones Lineal-Angular

```mermaid
graph TD
    A["Movimiento Rotacional"] --> B["Variables Angulares"]
    A --> C["Variables Lineales"]
    
    B --> B1["θ (posición angular)"]
    B --> B2["ω (velocidad angular)"]
    B --> B3["α (aceleración angular)"]
    
    C --> C1["x (posición)"]
    C --> C2["v (velocidad)"]
    C --> C3["a (aceleración)"]
    
    B1 -->|"x = rθ"| C1
    B2 -->|"v = rω"| C2
    B3 -->|"a = rα"| C3
```

---

## Referencias

### Libro: Serway 7ed Vol.1
- Capítulo 10: Rotación de un cuerpo rígido
- Secciones 10.1-10.3
- Páginas: 251-280

### Guías IUA
- [[04-Rotacion/Recursos/CINEMÁTICA DEL SÓLIDO - VARIABLES ROTACIONALES - M.C.U.V. - ENERGÍA CINÉTICA ROTACIONAL Y MOMENTO DE INERCIA - IUA.pdf|Guía 9: Cinemática del Sólido]]

---

## Enlaces Relacionados

- [[02-Cinematica/04-MCU-y-MCUniformemente-Acelerado]] — Cinemática circular
- [[04-Rotacion/02-Dinamica-Rotacional]] — Dinámica rotacional
- [[04-Rotacion/03-Momento-de-Inercia]] — Inercia rotacional
- [[04-Rotacion/05-Rototraslacion]] — Movimiento combinado
