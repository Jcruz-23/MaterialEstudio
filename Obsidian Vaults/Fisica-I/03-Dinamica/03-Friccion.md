---
concepto_clave: "Fuerzas de Fricción"
tipo: concepto
tema: "fisica_i/dinamica"
subtema: "friccion"
libro:
  autor: "Serway"
  edicion: "7ed"
  volumen: 1
  paginas: "130-145"
guias_iua:
  - "FUERZAS DE FRICCIÓN - INTRODUCCIÓN - SEGUNDA LEY DE NEWTON APLICADA AL MCU - APLICACIONES"
dependencias:
  - "[[03-Dinamica/01-Leyes-de-Newton]]"
  - "[[03-Dinamica/02-Diagrama-de-Cuerpo-Libre]]"
aplicaciones:
  - "[[03-Dinamica/04-Movimiento-Circular]]"
  - "[[03-Dinamica/05-Trabajo-y-Energia]]"
dificultad: media
estado: pendiente
tags:
  - fisica_i
  - fisica_i/dinamica
  - fisica_i/friccion
  - fisica_i/coeficiente_friccion
aliases:
  - "Fricción Estática"
  - "Fricción Cinética"
  - "Coeficiente de Fricción"
  - "Rozamiento"
---

# Fuerzas de Fricción

> [!tip] Concepto Central
> La **fricción** (o rozamiento) es una fuerza que se opone al movimiento relativo entre dos superficies en contacto. Existe en dos tipos: **estática** (impide el inicio del movimiento) y **cinética** (se opone al movimiento existente).

---

## Tipos de Fricción

### Fricción Estática ($f_s$)

Impide que un cuerpo comience a moverse.

$$f_s \leq \mu_s N$$

- $f_s$: fuerza de fricción estática (variable, se ajusta hasta un máximo)
- $\mu_s$: coeficiente de fricción estática (adimensional, depende de los materiales)
- $N$: fuerza normal

> [!note] Fricción Estática Variable
> La fricción estática **no** es constante. Se ajusta para equilibrar la fuerza aplicada, hasta alcanzar su valor máximo $\mu_s N$.

### Fricción Cinética ($f_k$)

Se opone al movimiento de un cuerpo que ya está en deslizamiento.

$$f_k = \mu_k N$$

- $\mu_k$: coeficiente de fricción cinética (generalmente $\mu_k < \mu_s$)

> [!warning] Relación entre Coeficientes
> Siempre $\mu_k \leq \mu_s$. Es más difícil iniciar el movimiento que mantenerlo.

---

## Valores Típicos de Coeficientes de Fricción

| Superficie | $\mu_s$ | $\mu_k$ |
|------------|---------|---------|
| Madera sobre madera | 0.25 - 0.50 | 0.20 - 0.40 |
| Acero sobre acero | 0.74 | 0.57 |
| Hielo sobre hielo | 0.10 | 0.03 |
| Caucho sobre concreto (seco) | 1.0 | 0.80 |
| Caucho sobre concreto (mojado) | 0.30 | 0.25 |
| Teflón sobre teflón | 0.04 | 0.04 |

---

## Análisis de Fricción en un D.C.L.

### Caja en Plano Inclinado

```
        N (normal)
        ↑
        │    
  ○─────●─────○  
       ╱│╲
      ╱ │ ╲
     ╱  │  ╲
    ╱ θ │   ╲
   ╱────●────╲  
         │╲
         │ ╲
         ↓  ╲
        W    f (fricción, paralela al plano)
```

### Ecuaciones de Movimiento

**Eje perpendicular al plano ($y'$):**
$$N - mg\cos\theta = 0 \implies N = mg\cos\theta$$

**Eje paralelo al plano ($x'$):**

Caso 1: Caja en reposo (fricción estática)
$$mg\sin\theta - f_s = 0 \implies f_s = mg\sin\theta$$

Caso 2: Caja deslizándose (fricción cinética)
$$mg\sin\theta - f_k = ma$$
$$mg\sin\theta - \mu_k mg\cos\theta = ma$$
$$a = g(\sin\theta - \mu_k\cos\theta)$$

---

## Ángulo de Inclinación Crítico

¿Cuál es el ángulo mínimo para que una caja comience a deslizar?

En el punto justo de deslizamiento:
$$mg\sin\theta = \mu_s mg\cos\theta$$
$$\tan\theta = \mu_s$$
$$\theta_{\text{crítico}} = \arctan(\mu_s)$$

> [!info] Aplicación
> Este ángulo es independiente de la masa. Si $\mu_s = 0.5$, entonces $\theta = 26.6°$.

---

## Ejemplo Resuelto

> [!example] Problema
> Una caja de 20 kg está sobre una superficie horizontal. Se aplica una fuerza horizontal de 80 N. Si $\mu_s = 0.4$ y $\mu_k = 0.3$, determine:
> a) ¿La caja se mueve?
> b) Si se mueve, ¿cuál es su aceleración?

**Solución:**

a) Verificar si se mueve:
$$f_{s,\text{máx}} = \mu_s N = \mu_s mg = (0.4)(20)(9.8) = 78.4 \text{ N}$$

La fuerza aplicada (80 N) > $f_{s,\text{máx}}$ (78.4 N) → **La caja se mueve**.

b) Aceleración con fricción cinética:
$$f_k = \mu_k N = (0.3)(20)(9.8) = 58.8 \text{ N}$$

Por la segunda ley:
$$F_{\text{aplicada}} - f_k = ma$$
$$80 - 58.8 = 20a$$
$$a = \frac{21.2}{20} = 1.06 \text{ m/s}^2$$

---

## Diagrama: Decisiones de Fricción

```mermaid
graph TD
    A["¿Hay contacto entre superficies?"] -->|No| B["No hay fricción"]
    A -->|Sí| C["¿Hay movimiento relativo?"]
    C -->|No| D["Fricción Estática<br/>fs ≤ μsN"]
    C -->|Sí| E["Fricción Cinética<br/>fk = μkN"]
    
    D --> F["¿Fuerza aplicada > fs,máx?"]
    F -->|No| G["Cuerpo en reposo<br/>fs = F_aplicada"]
    F -->|Sí| H["Cuerpo comienza a moverse<br/>Usar fk"]
```

---

## Errores Comunes

> [!warning] Alertas
> 1. **Usar $\mu_s$ cuando el cuerpo ya se mueve:** Si hay movimiento, usar $\mu_k$.
> 2. **Asumir que $f = \mu N$ siempre:** La fricción estática es $f_s \leq \mu_s N$ (desigualdad).
> 3. **Olvidar que la fricción depende de $N$:** Si cambia la normal, cambia la fricción.
> 4. **Confundir dirección:** La fricción siempre se opone al movimiento relativo, no necesariamente al movimiento absoluto.

---

## Referencias

### Libro: Serway 7ed Vol.1
- Capítulo 5: Aplicación de las leyes de Newton
- Sección 5.3: Fuerzas de fricción
- Páginas: 130-145

### Guías IUA
- [[03-Dinamica/Recursos/FUERZAS DE FRICCIÓN - INTRODUCCIÓN - SEGUNDA LEY DE NEWTON APLICADA AL MCU - APLICACIONES - IUA.pdf|Guía 5: Fricción y MCU]]

---

## Enlaces Relacionados

- [[03-Dinamica/01-Leyes-de-Newton]] — Segunda ley de Newton
- [[03-Dinamica/02-Diagrama-de-Cuerpo-Libre]] — Cómo representar fuerzas
- [[03-Dinamica/04-Movimiento-Circular]] — Fricción en MCU
- [[03-Dinamica/05-Trabajo-y-Energia]] — Trabajo de la fricción
