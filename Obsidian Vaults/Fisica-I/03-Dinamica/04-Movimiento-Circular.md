---
concepto_clave: "Movimiento Circular - Fuerza Centrípeta"
tipo: concepto
tema: "fisica_i/dinamica"
subtema: "movimiento_circular"
libro:
  autor: "Serway"
  edicion: "7ed"
  volumen: 1
  paginas: "145-160"
guias_iua:
  - "FUERZAS DE FRICCIÓN - INTRODUCCIÓN - SEGUNDA LEY DE NEWTON APLICADA AL MCU - APLICACIONES"
dependencias:
  - "[[03-Dinamica/01-Leyes-de-Newton]]"
  - "[[02-Cinematica/04-MCU-y-MCUniformemente-Acelerado]]"
aplicaciones:
  - "[[03-Dinamica/06-Cantidad-de-Movimiento-e-Impulso]]"
  - "[[04-Rotacion/02-Dinamica-Rotacional]]"
dificultad: media
estado: pendiente
tags:
  - fisica_i
  - fisica_i/dinamica
  - fisica_i/movimiento_circular
  - fisica_i/fuerza_centripeta
aliases:
  - "Fuerza Centrípeta"
  - "Fuerza Centrífuga"
  - "MCU Dinámica"
---
 
# Movimiento Circular - Fuerza Centrípeta

> [!tip] Concepto Central
> Para que un cuerpo se mueva en una circunferencia, debe existir una **fuerza neta** dirigida hacia el centro. Esta fuerza se llama **fuerza centrípeta** y es consecuencia de la segunda ley de Newton.

---

## Fuerza Centrípeta

### Definición

$$\vec{F}_c = m\vec{a}_c$$

La magnitud de la fuerza centrípeta es:

$$F_c = \frac{mv^2}{r} = m\omega^2 r$$

donde:
- $m$: masa del cuerpo
- $v$: rapidez lineal
- $r$: radio de la trayectoria circular
- $\omega$: velocidad angular

> [!warning] Concepto Clave
> La fuerza centrípeta **no es una fuerza nueva**. Es el nombre que se le da a la **componente de la fuerza neta** que apunta hacia el centro de la circunferencia.

---

## Fuentes de Fuerza Centrípeta

| Situación | Fuerza que provee $F_c$ |
|-----------|------------------------|
| Objeto atado a una cuerda girando | Tensión de la cuerda |
| Auto en una curva | Fricción estática entre neumáticos y pavimento |
| Satélite orbitando la Tierra | Gravitación |
| Electron orbitando el núcleo | Fuerza electrostática |
| Persona en una montaña rusa | Normal + Peso (componente) |

---

## Análisis DCL en Movimiento Circular

### Auto en una Curva

```
        N (normal)
        ↑
        │
  ○─────●─────○  ← auto
        │
        ↓ W = mg
        │
     ← f (fricción = Fc)
```

**Ecuaciones:**
$$\sum F_y = N - mg = 0 \implies N = mg$$
$$\sum F_x = f = F_c = \frac{mv^2}{r}$$

### Fricción Máxima y Velocidad Máxima

Si la fricción provee la fuerza centrípeta:
$$\mu_s N = \frac{mv^2}{r}$$
$$\mu_s mg = \frac{mv^2}{r}$$
$$v_{\text{máx}} = \sqrt{\mu_s g r}$$

> [!info] Radio de Curvatura
> A mayor radio de curvatura, mayor velocidad máxima. Las autopistas tienen curvas de radio grande para permitir mayor velocidad.

---

## Ejemplo Resuelto

> [!example] Problema
> Un avión de 2000 kg gira en una curva horizontal de radio 500 m a 200 m/s. Calcule la fuerza centrípeta necesaria y el ángulo de inclinación del ala.

**Solución:**

Fuerza centrípeta:
$$F_c = \frac{mv^2}{r} = \frac{(2000)(200)^2}{500} = \frac{2000 \times 40000}{500} = 160{,}000 \text{ N} = 160 \text{ kN}$$

El ángulo de inclinación del ala:
$$\tan\theta = \frac{F_c}{mg} = \frac{160000}{(2000)(9.8)} = 8.16$$
$$\theta = \arctan(8.16) = 83.0°$$

---

## Fuerza Centrífuga (Fuerza Ficticia)

> [!warning] Aclaración Importante
> La **fuerza centrífuga** NO es una fuerza real. Es una **fuerza ficticia** que aparece solo en marcos de referencia rotatorios (no inerciales). En un marco inercial, la única fuerza es la centrípeta (hacia el centro).

---

## Diagrama: Fuentes de Fuerza Centrípeta

```mermaid
graph TD
    A["Movimiento Circular"] --> B["Necesita Fc = mv²/r"]
    B --> C{"¿Qué provee Fc?"}
    C --> D["Tensión (cuerda)"]
    C --> E["Fricción (auto)"]
    C --> F["Gravitación (satélite)"]
    C --> G["Normal (montaña rusa)"]
    C --> H["Electrostática (electrón)"]
```

---

## Ejemplo: El Láτερν de Fuerzas

```
          N
          ↑
          │     ╱ T (tensión)
          │    ╱
          │   ╱ θ
          │  ╱
  ○───────●───────○
          │
          ↓ W = mg

  T·sinθ = Fc = mv²/r  (componente horizontal)
  T·cosθ = mg           (componente vertical)
  
  tanθ = v²/(rg)
```

---

## Errores Comunes

> [!warning] Alertas
> 1. **Incluir "fuerza centrífuga" en el DCL:** En un marco inercial, no existe. Solo usar fuerzas reales.
> 2. **Pensar que $F_c$ es una fuerza adicional:** Es la resultante de fuerzas reales (tensión, fricción, etc.).
> 3. **Usar masa en lugar del peso:** En $F_c = mv²/r$, se usa la masa, no el peso.
> 4. **Olvidar que la dirección cambia:** La fuerza centrípeta siempre apunta al centro, no es constante en dirección.

---

## Referencias

### Libro: Serway 7ed Vol.1
- Capítulo 6: Movimiento circular y gravitación
- Secciones 6.1-6.3
- Páginas: 145-160

### Guías IUA
- [[03-Dinamica/Recursos/FUERZAS DE FRICCIÓN - INTRODUCCIÓN - SEGUNDA LEY DE NEWTON APLICADA AL MCU - APLICACIONES - IUA.pdf|Guía 5: Fricción y MCU]]

---

## Enlaces Relacionados

- [[02-Cinematica/04-MCU-y-MCUniformemente-Acelerado]] — Cinemática del MCU
- [[03-Dinamica/01-Leyes-de-Newton]] — Segunda ley de Newton
- [[03-Dinamica/03-Friccion]] — Fricción como fuente de $F_c$
- [[05-Gravitacion/01-Ley-de-Gravitacion-Newton]] — Gravitación como fuerza centrípeta
