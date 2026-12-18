---
concepto_clave: "Movimiento Oscilatorio Simple"
tipo: concepto
tema: "fisica_i/oscilaciones"
subtema: "movimiento_oscilatorio"
libro:
  autor: "Serway"
  edicion: "7ed"
  volumen: 1
  paginas: "411-440"
guias_iua:
  - "OSCILACIONES - MOVIMIENTO OSCILATORIO - SISTEMA MASA RESORTE"
dependencias:
  - "[[03-Dinamica/05-Trabajo-y-Energia]]"
  - "[[02-Cinematica/01-MRU-y-MRUV]]"
aplicaciones:
  - "[[06-Oscilaciones/02-Sistema-Masa-Resorte]]"
  - "[[04-Rotacion/01-Cinematica-Rotacional]]"
dificultad: media
estado: pendiente
tags:
  - fisica_i
  - fisica_i/oscilaciones
  - fisica_i/mas
  - fisica_i/oscilador_armonico
aliases:
  - "MAS"
  - "Movimiento Armónico Simple"
  - "Oscilador Armónico Simple"
  - "Período"
  - "Frecuencia"
  - "Amplitud"
---

# Movimiento Oscilatorio Simple (MAS)

> [!tip] Concepto Central
> El **movimiento armónico simple** es el movimiento periódico más simple: un cuerpo oscila alrededor de una posición de equilibrio bajo la influencia de una fuerza restauradora proporcional al desplazamiento.

---

## Condición del MAS

La fuerza restauradora debe ser proporcional al desplazamiento y de sentido opuesto:

$$F = -kx$$

(Ley de Hooke para resortes)

---

## Ecuaciones de Movimiento

### Posición

$$x(t) = A\cos(\omega t + \phi_0)$$

donde:
- $A$: **amplitud** (desplazamiento máximo)
- $\omega$: **frecuencia angular** (rad/s)
- $\phi_0$: **fase inicial** (determina la posición en $t = 0$)

### Velocidad

$$v(t) = -A\omega\sin(\omega t + \phi_0)$$

### Aceleración

$$a(t) = -A\omega^2\cos(\omega t + \phi_0) = -\omega^2 x(t)$$

> [!note] Relación Clave
> La aceleración es proporcional al desplazamiento y de sentido opuesto: $a = -\omega^2 x$.

---

## Parámetros del MAS

| Parámetro | Símbolo | Fórmula | Unidad |
|-----------|---------|---------|--------|
| Período | $T$ | $T = \frac{2\pi}{\omega}$ | s |
| Frecuencia | $f$ | $f = \frac{1}{T} = \frac{\omega}{2\pi}$ | Hz |
| Frecuencia angular | $\omega$ | $\omega = \frac{2\pi}{T} = 2\pi f$ | rad/s |
| Amplitud | $A$ | Desplazamiento máximo | m |
| Fase inicial | $\phi_0$ | Condición inicial | rad |

> [!info] Análogos
> | MAS | MCU |
> |-----|-----|
> | $\omega$ | $\omega$ (velocidad angular) |
> | $T$ | $T$ (período) |
> | $x = A\cos(\omega t + \phi_0)$ | $\theta = \theta_0 + \omega t$ |

---

## Energía en el MAS

### Energía Cinética

$$K = \frac{1}{2}mv^2 = \frac{1}{2}mA^2\omega^2\sin^2(\omega t + \phi_0)$$

### Energía Potencial Elástica

$$U = \frac{1}{2}kx^2 = \frac{1}{2}kA^2\cos^2(\omega t + \phi_0)$$

### Energía Mecánica Total

$$E = K + U = \frac{1}{2}kA^2 = \text{constante}$$

> [!warning] Conservación
> En el MAS ideal (sin fricción), la energía mecánica se conserva. La energía oscila entre cinética y potencial.

### Energía vs. Posición

```
E (energía)
 ↑
E ●─────────────────●  (E = ½kA²)
  │                 │
  │     ╱╲          │
  │   ╱    ╲        │
  │  ╱  K   ╲  U    │
  │╱          ╲      │
──●────────────●─────→ x
 -A           0      A
```

---

## Frecuencia Natural para Resortes

Para un sistema masa-resorte:

$$\omega = \sqrt{\frac{k}{m}}$$

$$T = 2\pi\sqrt{\frac{m}{k}}$$

> [!note] Observación Importante
> El período **no depende** de la amplitud $A$. Esto se llama **isocronismo**.

---

## Ejemplo Resuelto

> [!example] Problema
> Un bloque de 0.5 kg se conecta a un resorte de $k = 200$ N/m. Se estira 10 cm y se suelta. Calcule:
> a) Período de oscilación
> b) Energía mecánica total
> c) Velocidad máxima

**Solución:**

a) Período:
$$T = 2\pi\sqrt{\frac{m}{k}} = 2\pi\sqrt{\frac{0.5}{200}} = 2\pi\sqrt{0.0025} = 2\pi(0.05) = 0.314 \text{ s}$$

b) Energía mecánica:
$$E = \frac{1}{2}kA^2 = \frac{1}{2}(200)(0.1)^2 = 1.0 \text{ J}$$

c) Velocidad máxima (cuando $x = 0$):
$$E = \frac{1}{2}mv_{\text{máx}}^2$$
$$v_{\text{máx}} = \sqrt{\frac{2E}{m}} = \sqrt{\frac{2(1.0)}{0.5}} = 2.0 \text{ m/s}$$

---

## Diagrama: Variables del MAS

```mermaid
graph TD
    A["MAS: x = A cos(ωt + φ₀)"] --> B["Amplitud A"]
    A --> C["Frecuencia angular ω"]
    A --> D["Fase inicial φ₀"]
    
    B -->|"máx desplazamiento"| E["x = ±A"]
    C -->|"determina velocidad"| F["ω = √(k/m)"]
    D -->|"condición inicial"| G["x₀ y v₀"]
    
    H["Energía"] --> I["K = ½mv²"]
    H --> J["U = ½kx²"]
    H --> K["E = ½kA² = ctte"]
```

---

## Referencias

### Libro: Serway 7ed Vol.1
- Capítulo 14: Movimiento oscilatorio
- Secciones 14.1-14.3
- Páginas: 411-440

### Guías IUA
- [[06-Oscilaciones/Recursos/OSCILACIONES - MOVIMIENTO OSCILATORIO - SISTEMA MASA RESORTE - IUA.pdf|Guía 13: Oscilaciones]]

---

## Enlaces Relacionados

- [[06-Oscilaciones/02-Sistema-Masa-Resorte]] — Aplicación específica
- [[03-Dinamica/05-Trabajo-y-Energia]] — Energía mecánica
- [[02-Cinematica/01-MRU-y-MRUV]] — Análogo lineal
- [[04-Rotacion/01-Cinematica-Rotacional]] — Movimiento circular (relacionado con MAS)
