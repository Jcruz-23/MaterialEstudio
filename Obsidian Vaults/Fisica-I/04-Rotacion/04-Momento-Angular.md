---
concepto_clave: "Momento Angular"
tipo: concepto
tema: "fisica_i/rotacion"
subtema: "momento_angular"
libro:
  autor: "Serway"
  edicion: "7ed"
  volumen: 1
  paginas: "310-330"
guias_iua:
  - "DINÁMICA DEL SÓLIDO - MOMENTO DE UNA FUERZA – SEGUNDA LEY DE NEWTON PARA LA ROTACIÓN DE UN SÓLIDO ALREDEDOR DE UN EJE FIJO – MOMENTO ANGULAR"
dependencias:
  - "[[04-Rotacion/02-Dinamica-Rotacional]]"
  - "[[04-Rotacion/03-Momento-de-Inercia]]"
  - "[[03-Dinamica/06-Cantidad-de-Movimiento-e-Impulso]]"
aplicaciones:
  - "[[04-Rotacion/05-Rototraslacion]]"
  - "[[07-Centro-de-Masas/02-Movimiento-del-Centro-de-Masas]]"
dificultad: media-alta
estado: pendiente
tags:
  - fisica_i
  - fisica_i/rotacion
  - fisica_i/momento_angular
  - fisica_i/conservacion_momento_angular
aliases:
  - "Momento Angular"
  - "Momentum Angular"
  - "Conservación del Momento Angular"
  - "L = Iω"
---
# Momento Angular

> [!tip] Concepto Central
> El **momento angular** ($\vec{L}$) es la versión rotacional de la cantidad de movimiento. Es una magnitud fundamental: cuando el torque neto es cero, el momento angular se conserva.

---

## Definición

### Para una Partícula

$$\vec{L} = \vec{r} \times \vec{p} = \vec{r} \times (m\vec{v})$$

La magnitud es:

$$L = r \cdot mv \cdot \sin\phi$$

donde $\phi$ es el ángulo entre $\vec{r}$ y $\vec{v}$.

### Para un Sólido Rígido

$$\vec{L} = I\vec{\omega}$$

donde $I$ es el momento de inercia y $\vec{\omega}$ es la velocidad angular.

### Unidad

$$1 \text{ kg·m²/s} = 1 \text{ J·s}$$

---

## Segunda Ley de Newton para Momento Angular

$$\sum \vec{\tau} = \frac{d\vec{L}}{dt}$$

Cuando el torque neto es cero:

$$\sum \vec{\tau} = 0 \implies \vec{L} = \text{constante}$$

> [!quote] Conservación del Momento Angular
> Si el torque neto externo es cero, el momento angular del sistema se conserva.

---

## Aplicaciones de la Conservación

### Patinador Giroscópico

Cuando un patinador contrae sus brazos:
- $L_i = L_f$ (conservación)
- $I_i \omega_i = I_f \omega_f$
- Al reducir $I$ (brazos contraídos), $\omega$ **aumenta**

### Estrella Colapsante (Supernova)

Una estrella en colapsa reduce enormemente su radio:
- $I$ disminuye drásticamente
- $\omega$ aumenta enormemente (se convierte en un púlsar)

### Peonzas y Giroscopios

El momento angular conserva la dirección del eje de rotación, lo que permite la estabilidad de peonzas y giroscopios.

---

## Ejemplo Resuelto

> [!example] Problema
> Un patinador gira con los brazos extendidos a 2 rev/s. Su momento de inercia con brazos extendidos es 4 kg·m² y con brazos contraídos es 1.5 kg·m². ¿Cuál es su velocidad angular final?

**Solución:**

Conservación del momento angular:
$$I_i \omega_i = I_f \omega_f$$
$$(4)(2 \times 2\pi) = (1.5)(\omega_f)$$
$$\omega_f = \frac{4 \times 4\pi}{1.5} = \frac{16\pi}{1.5} = 33.5 \text{ rad/s} = 5.33 \text{ rev/s}$$

El patinador casi **triplica** su velocidad angular.

---

## Diagrama: Conservación del Momento Angular

```mermaid
graph TD
    A["Στ = 0"] --> B["L = constante"]
    B --> C["Ii·ωi = If·ωf"]
    C --> D{"¿Cambia I?"}
    D -->|"I disminuye"| E["ω aumenta"]
    D -->|"I aumenta"| F["ω disminuye"]
    D -->|"I no cambia"| G["ω no cambia"]
```

---

## Referencias

### Libro: Serway 7ed Vol.1
- Capítulo 10: Rotación de un cuerpo rígido
- Sección 10.6: Momento angular
- Páginas: 310-330

### Guías IUA
- [[04-Rotacion/Recursos/DINÁMICA DEL SÓLIDO - MOMENTO DE UNA FUERZA – SEGUNDA LEY DE NEWTON PARA LA ROTACIÓN DE UN SÓLIDO ALREDEDOR DE UN EJE FIJO – MOMENTO ANGULAR – IUA.pdf|Guía 10: Dinámica del Sólido]]

---

## Enlaces Relacionados

- [[04-Rotacion/02-Dinamica-Rotacional]] — Torque y segunda ley rotacional
- [[04-Rotacion/03-Momento-de-Inercia]] — $I$ en la fórmula $L = I\omega$
- [[03-Dinamica/06-Cantidad-de-Movimiento-e-Impulso]] — Cantidad de movimiento lineal
- [[04-Rotacion/05-Rototraslacion]] — Movimiento combinado
