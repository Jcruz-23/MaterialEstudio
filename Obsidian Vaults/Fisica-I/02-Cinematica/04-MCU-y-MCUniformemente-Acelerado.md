---
concepto_clave: "Movimiento Circular Uniforme y Uniformemente Acelerado"
tipo: concepto
tema: "fisica_i/cinematica"
subtema: "movimiento_circular"
libro:
  autor: "Serway"
  edicion: "7ed"
  volumen: 1
  paginas: "80-96"
guias_iua:
  - "CINEMÁTICA DE UNA PARTÍCULA - MOV. DE UN PROYECTIL - MOVIMIENTO CIRCULAR UNIFORME Y NO UNIFORME"
dependencias:
  - "[[02-Cinematica/01-MRU-y-MRUV]]"
  - "[[01-Introduccion/02-Magnitudes-Escalares-y-Vectoriales]]"
aplicaciones:
  - "[[03-Dinamica/04-Movimiento-Circular]]"
  - "[[04-Rotacion/01-Cinematica-Rotacional]]"
dificultad: media
estado: pendiente
tags:
  - fisica_i
  - fisica_i/cinematica
  - fisica_i/movimiento_circular
  - fisica_i/mcu
aliases:
  - "MCU"
  - "MCUA"
  - "Movimiento Circular Uniforme"
  - "Velocidad Angular"
  - "Aceleración Centrípeta"
---

# Movimiento Circular Uniforme y Acelerado

> [!tip] Concepto Central
> El **movimiento circular** describe la trayectoria de un cuerpo que se mueve en una circunferencia. En el **MCU** la rapidez es constante; en el **MCUA** la rapidez cambia con el tiempo.

---

## Variables Rotacionales

| Variable | Símbolo | Unidad SI | Relación |
|----------|---------|-----------|----------|
| Posición angular | $\theta$ | rad | — |
| Velocidad angular | $\omega$ | rad/s | $\omega = d\theta/dt$ |
| Aceleración angular | $\alpha$ | rad/s² | $\alpha = d\omega/dt$ |

> [!note] Radián como Unidad
> El radián es la unidad natural de ángulo: $1 \text{ rad} = 57.3°$. Un arco de longitud $s = r\theta$ (con $\theta$ en radianes).

---

## Relación entre Magnitudes Lineales y Angulares

| Lineal | Angular | Relación |
|--------|---------|----------|
| Posición (arco) $s$ | $\theta$ | $s = r\theta$ |
| Velocidad tangencial $v$ | $\omega$ | $v = r\omega$ |
| Aceleración tangencial $a_t$ | $\alpha$ | $a_t = r\alpha$ |

---

## Movimiento Circular Uniforme (MCU)

### Características
- Rapidez constante: $v = |\vec{v}| = \text{cte}$
- $\omega = \text{cte}$ → $\alpha = 0$
- La dirección de la velocidad **siempre cambia** (hay aceleración)

### Aceleración Centrípeta

Aunque la rapidez es constante, hay una **aceleración centrípeta** dirigida hacia el centro:

$$a_c = \frac{v^2}{r} = r\omega^2$$

> [!warning] Concepto Clave
> La aceleración centrípeta **no** es una fuerza. Es el resultado de fuerzas que actúan hacia el centro (tensión, gravedad, fricción, etc.).

### Período y Frecuencia

$$T = \frac{2\pi r}{v} = \frac{2\pi}{\omega} \quad \text{(período: tiempo para una vuelta completa)}$$

$$f = \frac{1}{T} = \frac{\omega}{2\pi} \quad \text{(frecuencia: vueltas por segundo)}$$

$$\omega = 2\pi f = \frac{2\pi}{T}$$

---

## Movimiento Circular Uniformemente Acelerado (MCUA)

### Características
- Aceleración angular constante: $\alpha = \text{cte}$
- La rapidez varía con el tiempo

### Ecuaciones (análogas al MRUV)

| MCUA | MRUV (analogía) |
|------|-----------------|
| $\omega = \omega_0 + \alpha t$ | $v = v_0 + at$ |
| $\theta = \theta_0 + \omega_0 t + \frac{1}{2}\alpha t^2$ | $x = x_0 + v_0 t + \frac{1}{2}at^2$ |
| $\omega^2 = \omega_0^2 + 2\alpha(\theta - \theta_0)$ | $v^2 = v_0^2 + 2a(x - x_0)$ |

### Componentes de Aceleración en MCUA

$$a_t = r\alpha \quad \text{(aceleración tangencial, cambia la rapidez)}$$

$$a_c = r\omega^2 = \frac{v^2}{r} \quad \text{(aceleración centrípeta, cambia la dirección)}$$

$$a = \sqrt{a_t^2 + a_c^2} \quad \text{(aceleración total)}$$

---

## Ejemplo Resuelto: MCU

> [!example] Problema
> Una rueda gira a 300 rpm. Si su radio es 0.5 m, calcule:
> a) Velocidad angular en rad/s
> b) Rapidez lineal
> c) Aceleración centrípeta

**Solución:**

a) Velocidad angular:
$$\omega = 300 \times \frac{2\pi}{60} = 31.4 \text{ rad/s}$$

b) Rapidez lineal:
$$v = r\omega = (0.5)(31.4) = 15.7 \text{ m/s}$$

c) Aceleración centrípeta:
$$a_c = r\omega^2 = (0.5)(31.4)^2 = 493 \text{ m/s}^2$$

---

## Diagrama: Componentes de Aceleración en MCUA

```mermaid
graph LR
    A["Posición en la circunferencia"] --> B["Aceleración Tangencial (aₜ)"]
    A --> C["Aceleración Centrípeta (aᶜ)"]
    B -->|"Dirección: tangente"| D["Cambia la rapidez"]
    C -->|"Dirección: centro"| E["Cambia la dirección"]
    D --> F["Aceleración Total"]
    E --> F
```

```
          Tangente
            ↑ aₜ
            │
            │
    ○───────●───────○  ← Trayectoria circular
            │
            │
            ↓ aᶜ (centro)
```

---

## Errores Comunes

> [!warning] Alertas
> 1. **Confundir MCU con MRU:** En el MCU hay aceleración (centrípeta), aunque la rapidez sea constante.
> 2. **Usar revoluciones por minuto sin convertir:** Siempre convertir rpm a rad/s antes de usar fórmulas.
> 3. **Olvidar que $a_c$ no es fuerza:** Es una aceleración; la fuerza correspondiente es $F_c = ma_c$.
> 4. **No distinguir $a_t$ de $a_c$:** Solo $a_t$ cambia la rapidez; solo $a_c$ cambia la dirección.

---

## Referencias

### Libro: Serway 7ed Vol.1
- Capítulo 3: Movimiento en dos dimensiones
- Secciones 3.5-3.6: Movimiento circular
- Páginas: 80-96

### Guías IUA
- [[02-Cinematica/Recursos/CINEMÁTICA DE UNA PARTÍCULA - MOV. DE UN PROYECTIL - MOVIMIENTO CIRCULAR UNIFORME Y NO UNIFORME - IUA.pdf|Guía 3: Cinemática de una Partícula]]

---

## Enlaces Relacionados

- [[02-Cinematica/01-MRU-y-MRUV]] — Análogo lineal
- [[02-Cinematica/03-Movimiento-de-Projectile]] — Movimiento en 2D
- [[03-Dinamica/04-Movimiento-Circular]] — Fuerza centrípeta
- [[04-Rotacion/01-Cinematica-Rotacional]] — Rotación de sólidos rígidos
