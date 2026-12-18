---
concepto_clave: "Ley de Gravitación Universal de Newton"
tipo: concepto
tema: "fisica_i/gravitacion"
subtema: "ley_gravitacion"
libro:
  autor: "Serway"
  edicion: "7ed"
  volumen: 1
  paginas: "361-390"
guias_iua:
  - "GRAVITACIÓN - LEY DE NEWTON PARA LA GRAVITACIÓN - FUERZA GRAVITACIONAL- ENERGÍA POT. GRAVITATORIA"
dependencias:
  - "[[03-Dinamica/01-Leyes-de-Newton]]"
  - "[[02-Cinematica/04-MCU-y-MCUniformemente-Acelerado]]"
aplicaciones:
  - "[[05-Gravitacion/02-Energia-Potencial-Gravitatoria]]"
  - "[[03-Dinamica/04-Movimiento-Circular]]"
dificultad: media
estado: pendiente
tags:
  - fisica_i
  - fisica_i/gravitacion
  - fisica_i/ley_gravitacion
  - fisica_i/constante_gravitacional
aliases:
  - "Ley de Gravitación de Newton"
  - "Fuerza Gravitacional"
  - "Constante G"
  - "Satélites"
  - "Órbitas"
---

# Ley de Gravitación Universal de Newton

> [!tip] Concepto Central
> Toda partícula del universo atrae a cualquier otra partícula con una fuerza directamente proporcional al producto de sus masas e inversamente proporcional al cuadrado de la distancia que las separa.

---

## Ley de Gravitación Universal

> [!quote] Enunciado
> $$F_G = G\frac{m_1 m_2}{r^2}$$

donde:
- $F_G$: fuerza gravitacional (atracción mutua)
- $G = 6.674 \times 10^{-11}$ N·m²/kg² (constante gravitacional universal)
- $m_1, m_2$: masas de los dos cuerpos
- $r$: distancia entre los centros de masa de los cuerpos

### Características
- Es una fuerza **atractiva** (siempre).
- Es una fuerza de **acción-reacción**: $F_{12} = F_{21}$.
- Actúa a **distancia** (sin contacto).
- Es **conservativa**.

---

## Relación con el Peso

En la superficie de la Tierra, la fuerza gravitacional es el **peso**:

$$mg = G\frac{m M_T}{R_T^2}$$

$$g = \frac{G M_T}{R_T^2}$$

donde:
- $M_T = 5.97 \times 10^{24}$ kg (masa de la Tierra)
- $R_T = 6.37 \times 10^6$ m (radio de la Tierra)

> [!note] Verificación
> $$g = \frac{(6.674 \times 10^{-11})(5.97 \times 10^{24})}{(6.37 \times 10^6)^2} = 9.8 \text{ m/s}^2$$

---

## Gravedad en Función de la Altura

A una altura $h$ sobre la superficie:

$$g(h) = \frac{GM_T}{(R_T + h)^2}$$

Cuando $h \ll R_T$:
$$g(h) \approx g_0\left(1 - \frac{2h}{R_T}\right)$$

---

## Satélites en Órbita Circular

Para un satélite en órbita circular a altura $h$:

La fuerza gravitacional provee la fuerza centrípeta:

$$G\frac{m M_T}{r^2} = \frac{mv^2}{r}$$

$$v = \sqrt{\frac{GM_T}{r}} = \sqrt{\frac{GM_T}{R_T + h}}$$

### Velocidad Orbital

$$v_{\text{orb}} = \sqrt{\frac{GM}{r}}$$

### Período Orbital

$$T = \frac{2\pi r}{v} = 2\pi\sqrt{\frac{r^3}{GM}}$$

> [!info] Tercera Ley de Kepler
> El período orbital es proporcional a la raíz cúbica del radio al cuadrado: $T^2 \propto r^3$.

---

## Velocidad de Escape

Es la velocidad mínima para escapar del campo gravitatorio de un cuerpo:

$$v_{\text{escape}} = \sqrt{\frac{2GM}{R}}$$

Para la Tierra:
$$v_{\text{escape}} = \sqrt{\frac{2(6.674 \times 10^{-11})(5.97 \times 10^{24})}{6.37 \times 10^6}} = 11.2 \text{ km/s}$$

---

## Ejemplo Resuelto

> [!example] Problema
> Un satélite orbita la Tierra a 400 km de altitud. Calcule:
> a) Su velocidad orbital
> b) Su período orbital

**Solución:**

$r = R_T + h = 6.37 \times 10^6 + 400 \times 10^3 = 6.77 \times 10^6$ m

a) Velocidad:
$$v = \sqrt{\frac{GM_T}{r}} = \sqrt{\frac{(6.674 \times 10^{-11})(5.97 \times 10^{24})}{6.77 \times 10^6}} = 7670 \text{ m/s} = 7.67 \text{ km/s}$$

b) Período:
$$T = \frac{2\pi r}{v} = \frac{2\pi(6.77 \times 10^6)}{7670} = 5550 \text{ s} = 92.5 \text{ min}$$

---

## Diagrama: Gravitación Universal

```mermaid
graph TD
    A["Ley de Gravitación"] --> B["F = Gm₁m₂/r²"]
    B --> C["Atracción mutua"]
    B --> D["Proporcional a las masas"]
    B --> E["Inversamente proporcional a r²"]
    
    F["Aplicaciones"] --> G["Peso en la superficie"]
    F --> H["Satélites y órbitas"]
    F --> I["Movimiento planetario"]
    F --> J["Velocidad de escape"]
```

---

## Referencias

### Libro: Serway 7ed Vol.1
- Capítulo 13: Gravitación universal
- Secciones 13.1-13.4
- Páginas: 361-390

### Guías IUA
- [[05-Gravitacion/Recursos/GRAVITACIÓN - LEY DE NEWTON PARA LA GRAVITACIÓN - FUERZA GRAVITACIONAL- ENERGÍA POT. GRAVITATORIA - IUA.pdf|Guía 12: Gravitación]]

---

## Enlaces Relacionados

- [[05-Gravitacion/02-Energia-Potencial-Gravitatoria]] — Energía potencial
- [[03-Dinamica/04-Movimiento-Circular]] — Fuerza centrípeta
- [[02-Cinematica/04-MCU-y-MCUniformemente-Acelerado]] — Movimiento circular
- [[03-Dinamica/01-Leyes-de-Newton]] — Leyes de Newton
