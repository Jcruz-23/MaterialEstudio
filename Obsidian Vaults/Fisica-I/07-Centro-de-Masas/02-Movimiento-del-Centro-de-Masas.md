---
concepto_clave: "Movimiento del Centro de Masas"
tipo: concepto
tema: "fisica_i/centro_de_masas"
subtema: "movimiento_cm"
libro:
  autor: "Serway"
  edicion: "7ed"
  volumen: 1
  paginas: "220-240"
guias_iua:
  - "CENTRO DE MASAS - MOVIMIENTO DEL CENTRO DE MASAS - APLICACIONES"
dependencias:
  - "[[07-Centro-de-Masas/01-Centro-de-Masas]]"
  - "[[03-Dinamica/01-Leyes-de-Newton]]"
  - "[[03-Dinamica/06-Cantidad-de-Movimiento-e-Impulso]]"
aplicaciones:
  - "[[03-Dinamica/07-Choques]]"
  - "[[04-Rotacion/05-Rototraslacion]]"
dificultad: media
estado: pendiente
tags:
  - fisica_i
  - fisica_i/centro_de_masas
  - fisica_i/movimiento_cm
  - fisica_i/fuerza_externa
aliases:
  - "Movimiento del CM"
  - "Fuerza sobre el CM"
  - "Momentum del CM"
---

# Movimiento del Centro de Masas

> [!tip] Concepto Central
> El movimiento del centro de masas de un sistema se determina exclusivamente por las **fuerzas externas**. Las fuerzas internas no afectan el movimiento del CM.

---

## Segunda Ley de Newton para el CM

$$\sum \vec{F}_{\text{ext}} = M\vec{a}_{CM}$$

donde $M$ es la masa total del sistema y $\vec{a}_{CM}$ es la aceleración del centro de masa.

> [!note] Implicación
> Las fuerzas internas (entre partículas del sistema) se cancelan por pares (tercera ley de Newton) y no contribuyen al movimiento del CM.

---

## Cantidad de Movimiento del CM

$$\vec{P} = M\vec{v}_{CM} = \sum_{i} m_i \vec{v}_i$$

### Conservación

Si $\sum \vec{F}_{\text{ext}} = 0$, entonces:
$$\vec{P} = \text{constante}$$
$$M\vec{v}_{CM} = \text{constante}$$

---

## Aplicaciones

### Explosiones

Un cuerpo en reposo se divide en dos partes. El CM sigue en reposo (o con la misma velocidad que tenía antes).

$$0 = m_1\vec{v}_1 + m_2\vec{v}_2$$

### Un Pájaro en una Jaula

Un pájaro vuela dentro de una jaula suspendida por una cuerda. Si el pájaro vuela, ¿la jaula se mueve?

- Si el sistema (jaula + pájaro) estaba en reposo, el CM no se mueve.
- La jaula puede oscilar, pero su centro de masa se mantiene fijo.

### Persona en un Bote

Una persona camina en un bote. El bote se mueve en la dirección opuesta para que el CM del sistema no se desplace.

---

## Ejemplo Resuelto

> [!example] Problema
> Un hombre de 70 kg está en la popa de un bote de 200 kg (longitud 4 m). El bote está en reposo. El hombre camina hacia la proa. ¿Cuánto se mueve el bote?

**Solución:**

El CM del sistema no se mueve (no hay fuerzas externas horizontales).

Si el hombre camina una distancia $d$ relativa al bote, el bote se mueve una distancia $x$ en sentido opuesto:

$$70(d - x) = 200x$$
$$70d - 70x = 200x$$
$$x = \frac{70d}{270} = 0.259d$$

Si el hombre camina 4 m (toda la longitud del bote):
$$x = \frac{70 \times 4}{270} = 1.04 \text{ m}$$

---

## Diagrama: Movimiento del CM

```mermaid
graph TD
    A["Sistema de Partículas"] --> B{"¿Fuerzas externas?"}
    B -->|"ΣF_ext ≠ 0"| C["a_CM = ΣF_ext / M"]
    B -->|"ΣF_ext = 0"| D["v_CM = constante"]
    
    C --> E["CM se acelera"]
    D --> F["CM se mueve uniformemente"]
    
    G["Fuerzas internas"] --> H["Se cancelan por pares"]
    H --> I["No afectan el CM"]
```

---

## Referencias

### Libro: Serway 7ed Vol.1
- Capítulo 8: Sistemas de partículas
- Secciones 8.4-8.5
- Páginas: 220-240

### Guías IUA
- [[07-Centro-de-Masas/Recursos/CENTRO DE MASAS - MOVIMIENTO DEL CENTRO DE MASAS - APLICACIONES - IUA.pdf|Guía 8: Centro de Masas]]

---

## Enlaces Relacionados

- [[07-Centro-de-Masas/01-Centro-de-Masas]] — Definición del CM
- [[03-Dinamica/01-Leyes-de-Newton]] — Leyes de Newton
- [[03-Dinamica/06-Cantidad-de-Movimiento-e-Impulso]] — Cantidad de movimiento
- [[03-Dinamica/07-Choques]] — Choques y conservación del momentum
- [[04-Rotacion/05-Rototraslacion]] — Movimiento del CM en rototraslación
