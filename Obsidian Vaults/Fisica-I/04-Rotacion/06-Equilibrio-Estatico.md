---
concepto_clave: "Equilibrio Estático"
tipo: concepto
tema: "fisica_i/rotacion"
subtema: "equilibrio_estatico"
libro:
  autor: "Serway"
  edicion: "7ed"
  volumen: 1
  paginas: "340-360"
guias_iua:
  - "DINAMICA DEL SOLIDO - OTRA FORMA DE EXPRESAR LA SEG. LEY DE NEWTON – RELACION ENTRE Io, Lo y w –ROTOTRASLACION – EQUILIBRIO ESTÁTICO"
dependencias:
  - "[[04-Rotacion/02-Dinamica-Rotacional]]"
  - "[[03-Dinamica/01-Leyes-de-Newton]]"
aplicaciones:
  - "[[04-Rotacion/05-Rototraslacion]]"
dificultad: media
estado: pendiente
tags:
  - fisica_i
  - fisica_i/rotacion
  - fisica_i/equilibrio
  - fisica_i/estatica
aliases:
  - "Equilibrio Estático"
  - "Primeras Condiciones de Equilibrio"
  - "Centro de Gravedad"
  - "Palancas"
---

# Equilibrio Estático

> [!tip] Concepto Central
> Un cuerpo está en **equilibrio estático** cuando tanto su velocidad como su aceleración angular son cero. Esto implica que la suma de fuerzas y la suma de torques son ambas nulas.

---

## Condiciones de Equilibrio

### Condición de Equilibrio Traslacional

$$\sum \vec{F} = 0$$

$$\sum F_x = 0 \qquad \sum F_y = 0$$

### Condición de Equilibrio Rotacional

$$\sum \vec{\tau} = 0$$

> [!warning] Ambas Condiciones
> Para equilibrio estático se deben cumplir **ambas** condiciones simultáneamente. Solo con $\sum \vec{F} = 0$ no es suficiente (podría haber rotación).

---

## Palancas

### Ley de la Palanca

Una palanca en equilibrio cumple:

$$F_1 \cdot d_1 = F_2 \cdot d_2$$

donde $d_1$ y $d_2$ son los brazos de palanca (distancia perpendicular desde el fulcro a la línea de acción de cada fuerza).

```
  F₁                F₂
   ↓                 ↓
   ●─────────────────●
   │                 │
   d₁     fulcro     d₂
         (●)
```

> [!note] Tipos de Palanca
> - **Palanca de 1er orden:** El fulcro está entre la fuerza y la carga (tijeras, balanza).
> - **Palanca de 2do orden:** La carga está entre el fulcro y la fuerza (carretilla).
> - **Palanca de 3er orden:** La fuerza está entre el fulcro y la carga (pinza).

---

## Centro de Gravedad

El **centro de gravedad** es el punto donde se puede considerar que actúa toda la fuerza gravitatoria (peso) del cuerpo.

- En un campo gravitatorio uniforme, el centro de gravedad coincide con el **centro de masa**.
- Para equilibrio estable, el centro de gravedad debe estar **debajo** del punto de apoyo.

### Estabilidad

| Condición | Resultado |
|-----------|-----------|
| Centro de gravedad debajo del punto de apoyo | **Estable** (regresa al equilibrio) |
| Centro de gravedad en el punto de apoyo | **Indiferente** (se queda donde esté) |
| Centro de gravedad sobre el punto de apoyo | **Inestable** (cae) |

---

## Ejemplo Resuelto: Viga con Cargas

> [!example] Problema
> Una viga de 10 kg y 4 m de largo está soportada en sus extremos. Se coloca una carga de 20 kg a 1 m del extremo izquierdo. Halle las fuerzas de reacción en cada soporte.

**Solución:**

Sean $R_1$ (izquierda) y $R_2$ (derecha) las reacciones.

**Equilibrio de fuerzas verticales:**
$$R_1 + R_2 = (10)(9.8) + (20)(9.8) = 294 \text{ N}$$

**Equilibrio de torques (respecto al extremo izquierdo):**
$$\sum \tau = 0$$
$$R_2(4) - (10)(9.8)(2) - (20)(9.8)(1) = 0$$
$$4R_2 = 196 + 196 = 392$$
$$R_2 = 98 \text{ N}$$

$$R_1 = 294 - 98 = 196 \text{ N}$$

---

## Diagrama: Condiciones de Equilibrio

```mermaid
graph TD
    A["Equilibrio Estático"] --> B["ΣF = 0 (traslación)"]
    A --> C["Στ = 0 (rotación)"]
    
    B --> B1["ΣFx = 0"]
    B --> B2["ΣFy = 0"]
    
    C --> C1["Elegir un punto como eje"]
    C --> C2["Sumar todos los torques = 0"]
    
    D["Aplicaciones"] --> E["Palancas"]
    D --> F["Vigas y puentes"]
    D --> G["Estructuras estáticas"]
```

---

## Errores Comunes

> [!warning] Alertas
> 1. **No verificar ambas condiciones:** Solo $\sum \vec{F} = 0$ no garantiza equilibrio.
> 2. **Elegir un eje inadecuado para torques:** Cualquier eje funciona, pero algunos simplifican el cálculo.
> 3. **Olvidar el peso de la estructura:** La viga, la barra, etc., también tienen peso.
> 4. **Confundir centro de masa con centro de gravedad:** Coinciden en campo gravitatorio uniforme.

---

## Referencias

### Libro: Serway 7ed Vol.1
- Capítulo 12: Estática y elasticidad
- Secciones 12.1-12.3
- Páginas: 340-360

### Guías IUA
- [[04-Rotacion/Recursos/DINAMICA DEL SOLIDO - OTRA FORMA DE EXPRESAR LA SEG. LEY DE NEWTON – RELACION ENTRE Io, Lo y w –ROTOTRASLACION – EQUILIBRIO ESTÁTICO - IUA.pdf|Guía 11: Rototraslación y Equilibrio]]

---

## Enlaces Relacionados

- [[04-Rotacion/02-Dinamica-Rotacional]] — Torque
- [[04-Rotacion/05-Rototraslacion]] — Movimiento combinado
- [[03-Dinamica/01-Leyes-de-Newton]] — Leyes de Newton
- [[07-Centro-de-Masas/01-Centro-de-Masas]] — Centro de masa
