---
concepto_clave: "Dinámica Rotacional - Momento de Fuerza"
tipo: concepto
tema: "fisica_i/rotacion"
subtema: "dinamica_rotacional"
libro:
  autor: "Serway"
  edicion: "7ed"
  volumen: 1
  paginas: "280-310"
guias_iua:
  - "DINÁMICA DEL SÓLIDO - MOMENTO DE UNA FUERZA – SEGUNDA LEY DE NEWTON PARA LA ROTACIÓN DE UN SÓLIDO ALREDEDOR DE UN EJE FIJO – MOMENTO ANGULAR"
dependencias:
  - "[[04-Rotacion/01-Cinematica-Rotacional]]"
  - "[[03-Dinamica/01-Leyes-de-Newton]]"
aplicaciones:
  - "[[04-Rotacion/03-Momento-de-Inercia]]"
  - "[[04-Rotacion/04-Momento-Angular]]"
  - "[[04-Rotacion/06-Equilibrio-Estatico]]"
dificultad: media-alta
estado: pendiente
tags:
  - fisica_i
  - fisica_i/rotacion
  - fisica_i/torque
  - fisica_i/momento_fuerza
aliases:
  - "Torque"
  - "Momento de Fuerza"
  - "Segunda Ley Rotacional"
  - "τ = Iα"
---

# Dinámica Rotacional: Momento de Fuerza

> [!tip] Concepto Central
> El **momento de fuerza** (o **torque**) es la versión rotacional de la fuerza. Es lo que produce **rotación**, del mismo modo que la fuerza produce **traslación**.

---

## Definición de Torque

$$\vec{\tau} = \vec{r} \times \vec{F}$$

La magnitud es:

$$\tau = rF\sin\theta$$

donde:
- $\vec{r}$: vector desde el eje de rotación hasta el punto de aplicación de la fuerza
- $\vec{F}$: fuerza aplicada
- $\theta$: ángulo entre $\vec{r}$ y $\vec{F}$

### Unidad

$$1 \text{ N·m} = 1 \text{ N} \cdot \text{m}$$

> [!warning] Confusión Común
> El torque se mide en N·m, igual que el trabajo. Pero son conceptos diferentes: el torque causa rotación; el trabajo transfiere energía.

---

## Segunda Ley de Newton para Rotación

$$\sum \vec{\tau} = I\vec{\alpha}$$

donde:
- $\sum \vec{\tau}$: suma de torques (alrededor de un eje fijo)
- $I$: momento de inercia del cuerpo respecto al eje
- $\vec{\alpha}$: aceleración angular

> [!note] Analogía con la Traslación
> | Traslación | Rotación |
> |------------|----------|
> | $\sum \vec{F} = m\vec{a}$ | $\sum \vec{\tau} = I\vec{\alpha}$ |
> | Fuerza $F$ | Torque $\tau$ |
> | Masa $m$ | Momento de inercia $I$ |
> | Aceleración $a$ | Aceleración angular $\alpha$ |

---

## Cálculo del Torque

### Método 1: Componente Perpendicular

$$\tau = rF_{\perp} = rF\sin\theta$$

donde $F_{\perp} = F\sin\theta$ es la componente de la fuerza perpendicular a $\vec{r}$.

### Método 2: Brazo de Palanca

$$\tau = F \cdot d_{\perp}$$

donde $d_{\perp} = r\sin\theta$ es el **brazo de palanca** (distancia perpendicular desde el eje hasta la línea de acción de la fuerza).

```
        F (fuerza)
        ↑
        │
        │  θ
        ●──── r
       ╱
      ╱
     ╱
    ● ← eje de rotación
    │
    │ d_⊥ = r sin θ (brazo de palanca)
```

> [!info] Significado del Brazo de Palanca
> A mayor brazo de palanca, menor fuerza se necesita para producir el mismo torque. Este es el principio de las palancas.

---

## Convención de Signos

- **Torque positivo:** Tiende a producir rotación en sentido antihorario (antagon horario).
- **Torque negativo:** Tiende a producir rotación en sentido horario.

---

## Ejemplo Resuelto

> [!example] Problema
> Una fuerza de 50 N se aplica tangencialmente a una rueda de radio 0.4 m. Calcule el torque resultante.

**Solución:**

La fuerza es tangencial, por lo tanto perpendicular al radio:
$$\tau = rF = (0.4)(50) = 20 \text{ N·m}$$

Si la rueda tiene momento de inercia $I = 2$ kg·m²:
$$\alpha = \frac{\tau}{I} = \frac{20}{2} = 10 \text{ rad/s}^2$$

---

## Diagrama: Analogía Traslación-Rotación

```mermaid
graph LR
    A["TRASLACIÓN"] --> B["ΣF = ma"]
    A --> C["F (fuerza)"]
    A --> D["m (masa)"]
    A --> E["a (aceleración)"]
    
    F["ROTACIÓN"] --> G["Στ = Iα"]
    F --> H["τ (torque)"]
    F --> I["I (inercia)"]
    F --> J["α (aceleración angular)"]
    
    C -.->|"analogía"| H
    D -.->|"analogía"| I
    E -.->|"analogía"| J
```

---

## Errores Comunes

> [!warning] Alertas
> 1. **No usar el brazo de palanca correcto:** $d_{\perp} = r\sin\theta$, no simplemente $r$.
> 2. **Olvidar el signo del torque:** Definir una convención y ser consistente.
> 3. **Confundir torque con fuerza:** El torque depende de la fuerza Y de dónde se aplica.
> 4. **No considerar todas las fuerzas:** En un DCL rotacional, incluir todos los torques.

---

## Referencias

### Libro: Serway 7ed Vol.1
- Capítulo 10: Rotación de un cuerpo rígido
- Secciones 10.4-10.5
- Páginas: 280-310

### Guías IUA
- [[04-Rotacion/Recursos/DINÁMICA DEL SÓLIDO - MOMENTO DE UNA FUERZA – SEGUNDA LEY DE NEWTON PARA LA ROTACIÓN DE UN SÓLIDO ALREDEDOR DE UN EJE FIJO – MOMENTO ANGULAR – IUA.pdf|Guía 10: Dinámica del Sólido]]

---

## Enlaces Relacionados

- [[04-Rotacion/01-Cinematica-Rotacional]] — Variables rotacionales
- [[04-Rotacion/03-Momento-de-Inercia]] — Resistencia a la rotación
- [[04-Rotacion/04-Momento-Angular]] — Conservación del momento angular
- [[04-Rotacion/06-Equilibrio-Estatico]] — Equilibrio de torques
- [[03-Dinamica/01-Leyes-de-Newton]] — Leyes de Newton en traslación
