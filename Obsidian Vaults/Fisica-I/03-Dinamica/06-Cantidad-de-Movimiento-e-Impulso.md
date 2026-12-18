---
concepto_clave: "Cantidad de Movimiento e Impulso"
tipo: concepto
tema: "fisica_i/dinamica"
subtema: "impulso"
libro:
  autor: "Serway"
  edicion: "7ed"
  volumen: 1
  paginas: "200-225"
guias_iua:
  - "CANTIDAD DE MOVIMIENTO - IMPULSO - CONSERVACIÓN DE LA CANT. DE MOVIMIENTO - CHOQUES"
dependencias:
  - "[[03-Dinamica/01-Leyes-de-Newton]]"
  - "[[03-Dinamica/05-Trabajo-y-Energia]]"
aplicaciones:
  - "[[03-Dinamica/07-Choques]]"
  - "[[07-Centro-de-Masas/02-Movimiento-del-Centro-de-Masas]]"
dificultad: media
estado: pendiente
tags:
  - fisica_i
  - fisica_i/dinamica
  - fisica_i/cantidad_movimiento
  - fisica_i/impulso
aliases:
  - "Cantidad de Movimiento"
  - "Momentum"
  - "Impulso"
  - "Conservación del Momentum"
  - "Segunda Ley de Newton (forma general)"
---

# Cantidad de Movimiento e Impulso

> [!tip] Concepto Central
> La **cantidad de movimiento** ($\vec{p} = m\vec{v}$) es una magnitud fundamental de la mecánica. El **impulso** es la variación de la cantidad de movimiento y está relacionado con la fuerza y el tiempo de aplicación.

---

## Cantidad de Movimiento (Momentum)

### Definición

$$\vec{p} = m\vec{v}$$

- Es un **vector** con la misma dirección que la velocidad.
- Unidad: kg·m/s (equivalente a N·s).

### Segunda Ley de Newton (Forma General)

> [!quote] Forma General
> La fuerza neta es igual a la tasa de cambio de la cantidad de movimiento:

$$\sum \vec{F} = \frac{d\vec{p}}{dt}$$

Cuando la masa es constante, esto se reduce a $\sum \vec{F} = m\vec{a}$.

---

## Impulso

### Definición
	
El **impulso** $\vec{J}$ de una fuerza constante $\vec{F}$ que actúa durante un tiempo $\Delta t$:

$$\vec{J} = \vec{F} \cdot \Delta t$$

### Teorema del Impulso

> [!quote] Teorema
> El impulso neto es igual al cambio de la cantidad de movimiento:

$$\vec{J}_{\text{net}} = \Delta \vec{p} = \vec{p}_f - \vec{p}_i$$
$$\vec{F}_{\text{net}} \cdot \Delta t = m\vec{v}_f - m\vec{v}_i$$

> [!info] Relación con el TTK
> El TTK relaciona fuerza y **distancia** ($W = Fd\cos\theta$).
> El impulso relaciona fuerza y **tiempo** ($J = F\Delta t$).

---

## Conservación de la Cantidad de Movimiento

> [!quote] Principio
> Si la fuerza neta externa es cero, la cantidad de movimiento total del sistema se conserva:

$$\sum \vec{F}_{\text{ext}} = 0 \implies \sum \vec{p}_i = \sum \vec{p}_f$$

### Aplicaciones

| Caso | Descripción |
|------|-------------|
| **Explosiones** | Un cuerpo se divide en dos o más partes |
| **Recoils** | Un cuerpo dispara un proyectil (retroceso) |
| **Choques** | Dos cuerpos colisionan |

---

## Ejemplo: Explosión

> [!example] Problema
> Una bomba de 10 kg explota en dos partes: A (3 kg) y B (7 kg). Si A se mueve a 50 m/s hacia la derecha, ¿cuál es la velocidad de B?

**Solución:**

Antes de la explosión: $\vec{p}_i = 0$ (la bomba estaba en reposo)

Conservación del momentum:
$$0 = m_A v_A + m_B v_B$$
$$0 = (3)(50) + (7)(v_B)$$
$$v_B = -\frac{150}{7} = -21.4 \text{ m/s}$$

El signo negativo indica que B se mueve hacia la **izquierda**.

---

## Fuerza Promedio en Colisiones

En una colisión, la fuerza varía con el tiempo. Se define la **fuerza promedio**:

$$\vec{F}_{\text{prom}} = \frac{\Delta \vec{p}}{\Delta t} = \frac{\vec{J}}{\Delta t}$$

> [!note] Aplicación Práctica
> Para reducir el impacto de una colisión, se **aumenta el tiempo de contacto** (airbags, colchones, doblar las rodillas al aterrizar).

---

## Diagrama: Impulso y Cantidad de Movimiento

```mermaid
graph LR
    A["Fuerza F"] -->|"× tiempo Δt"| B["Impulso J = FΔt"]
    B -->|"igual a"| C["Cambio de momentum Δp"]
    C -->|"igual a"| D["mvf - mvi"]
    
    E["ΣF_ext = 0"] -->|"implica"| F["Σpi = Σpf"]
    F -->|"conservación"| G["Choques, explosiones"]
```

---

## Ejemplo: Recoil (Retroceso)

> [!example] Problema
> Un canon de 200 kg dispara un proyectil de 10 kg a 300 m/s. ¿Cuál es la velocidad de retroceso del canon?

**Solución:**

$$0 = m_p v_p + m_c v_c$$
$$0 = (10)(300) + (200)(v_c)$$
$$v_c = -\frac{3000}{200} = -15 \text{ m/s}$$

El canon retrocede a 15 m/s en dirección opuesta al proyectil.

---

## Errores Comunes

> [!warning] Alertas
> 1. **Olvidar que el momentum es vectorial:** Las direcciones importan. Usar signos consistentes.
> 2. **Confundir impulso con fuerza:** El impulso es fuerza × tiempo, no solo fuerza.
> 3. **No verificar si hay fuerza externa:** La conservación solo aplica si $\sum \vec{F}_{\text{ext}} = 0$.
> 4. **Olvidar que la masa puede cambiar:** En cohetes, la masa del sistema varía con el tiempo.

---

## Referencias

### Libro: Serway 7ed Vol.1
- Capítulo 8: Cantidad de movimiento y colisiones
- Secciones 8.1-8.3
- Páginas: 200-225

### Guías IUA
- [[03-Dinamica/Recursos/CANTIDAD DE MOVIMIENTO - IMPULSO - CONSERVACIÓN DE LA CANT. DE MOVIMIENTO - CHOQUES - IUA.pdf|Guía 7: Cantidad de Movimiento y Choques]]

---

## Enlaces Relacionados

- [[03-Dinamica/01-Leyes-de-Newton]] — Segunda ley de Newton
- [[03-Dinamica/07-Choques]] — Aplicación de conservación
- [[03-Dinamica/05-Trabajo-y-Energia]] — Energía en colisiones
- [[07-Centro-de-Masas/02-Movimiento-del-Centro-de-Masas]] — Momentum del CM
