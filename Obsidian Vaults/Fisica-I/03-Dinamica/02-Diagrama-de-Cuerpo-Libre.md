---
concepto_clave: "Diagrama de Cuerpo Libre"
tipo: concepto
tema: "fisica_i/dinamica"
subtema: "dcl"
libro:
  autor: "Serway"
  edicion: "7ed"
  volumen: 1
  paginas: "110-130"
guias_iua:
  - "FUERZA - LEYES DE NEWTON - DCL - APLICACIONES"
dependencias:
  - "[[03-Dinamica/01-Leyes-de-Newton]]"
aplicaciones:
  - "[[03-Dinamica/03-Friccion]]"
  - "[[03-Dinamica/04-Movimiento-Circular]]"
  - "[[03-Dinamica/05-Trabajo-y-Energia]]"
dificultad: media
estado: pendiente
tags:
  - fisica_i
  - fisica_i/dinamica
  - fisica_i/dcl
  - fisica_i/diagrama_fuerzas
aliases:
  - "DCL"
  - "Free Body Diagram"
  - "Diagrama de Fuerzas"
  - "FBD"
---

# Diagrama de Cuerpo Libre (D.C.L.)

> [!tip] Concepto Central
> El D.C.L. es la herramienta fundamental para resolver problemas de dinámica. Consiste en **aislar** un cuerpo y representar **todas las fuerzas** que actúan sobre él.

---

## Pasos para Construir un D.C.L.

1. **Identificar** el cuerpo de interés (aislarlo del entorno).
2. **Dibujar** el cuerpo como un punto o figura simplificada.
3. **Identificar y dibujar** todas las fuerzas que actúan sobre él:
   - Fuerza gravitatoria (peso): siempre hacia abajo, $\vec{W} = m\vec{g}$
   - Fuerza normal: perpendicular a la superficie de contacto, $\vec{N}$
   - Fuerza de tensión: a lo largo de una cuerda, $\vec{T}$
   - Fuerza de fricción: paralela a la superficie, opuesta al movimiento, $\vec{f}$
   - Fuerza aplicada/externa: la fuerza que se aplica al cuerpo
   - Fuerza elástica: de un resorte, $\vec{F}_s = -kx$
4. **No incluir** fuerzas que actúan sobre otros cuerpos.
5. **Aplicar** la segunda ley de Newton: $\sum \vec{F} = m\vec{a}$

> [!warning] Regla de Oro
> **Solo incluir fuerzas que actúan SOBRE el cuerpo de interés**, no fuerzas que el cuerpo ejerce sobre otros.

---

## Fuerzas Típicas en un D.C.L.

| Fuerza | Dirección | Condición |
|--------|-----------|----------|
| Peso ($W = mg$) | Siempre vertical hacia abajo | Siempre presente en la Tierra |
| Normal ($N$) | Perpendicular a la superficie | Solo en superficies de contacto |
| Tensión ($T$) | A lo largo de la cuerda | Solo con cuerdas/cables |
| Fricción ($f$) | Paralela a la superficie | Solo con superficies rugosas |
| Aplicada ($F$) | Según la fuerza externa | Cuando alguien empuja/tira |
| Elástica ($F_s = -kx$) | Hacia la posición de equilibrio del resorte | Solo con resortes |

---

## Ejemplo: Caja en Plano Inclinado

### Situación
Una caja de masa $m$ está sobre un plano inclinado de ángulo $\theta$.

```
        N
        ↑
        │    ╱ F (fuerza aplicada)
        │   ╱
        │  ╱
  ○─────┼─────○  ← caja
       ╱│╲
      ╱ │ ╲
     ╱  │  ╲
    ╱ θ │   ╲
   ╱────●────╲  ← superficie
         │
         ↓ W = mg
```

### D.C.L. (vista lateral)

```
        N (normal)
        ↑
        │
        │    
  ○─────●─────○  ← caja
         │╲
         │ ╲  θ (ángulo con la vertical)
         │  ╲
         ↓   ╲
        W·cosθ   W·sinθ
        (⊥)      (∥)
         
         ↓ W = mg (peso total)
```

### Ecuaciones de Movimiento

Eje perpendicular al plano ($y'$):
$$N - mg\cos\theta = 0 \implies N = mg\cos\theta$$

Eje paralelo al plano ($x'$):
$$mg\sin\theta - f = ma$$

Si hay fricción: $f = \mu_k N = \mu_k mg\cos\theta$

---

## Ejemplo: Bloques Unidos por una Cuerda

### Situación
Dos masas $m_1$ y $m_2$ conectadas por una cuerda, $m_2$ cuelga del borde de una mesa.

```
  m₁ ○━━━━━━━━━●━━━ m₂
                    │
                    │
                    ○
```

### D.C.L. para $m_1$ (en la mesa)

```
        N
        ↑
  ──────○──────
  T →   │   ← f
        ↓
        W₁ = m₁g
```

$\sum F_x = T - f = m_1 a$

$\sum F_y = N - m_1 g = 0$

### D.C.L. para $m_2$ (cuelga)

```
  T ↑
  │
  ○
  │
  ↓ W₂ = m₂g
```

$\sum F_y = m_2 g - T = m_2 a$

### Solución del Sistema

Sumando ambas ecuaciones:
$$m_2 g - f = (m_1 + m_2)a$$
$$a = \frac{m_2 g - f}{m_1 + m_2}$$

---

## Diagrama: Proceso de Resolución

```mermaid
graph TD
    A["Problema Físico"] --> B["1. Identificar el cuerpo"]
    B --> C["2. Aislar el cuerpo"]
    C --> D["3. Dibujar D.C.L."]
    D --> E["4. Establecer ejes de coordenadas"]
    E --> F["5. Aplicar ΣF = ma"]
    F --> G["6. Resolver el sistema de ecuaciones"]
    G --> H["7. Verificar resultado"]
```

---

## Errores Comunes

> [!warning] Alertas
> 1. **Incluir fuerzas ficticias:** No incluir "fuerza de movimiento" o "fuerza de empuje". Solo fuerzas reales.
> 2. **Olvidar el peso:** Siempre dibujar $W = mg$ (excepto en gravedad cero).
> 3. **Dibujar fuerzas incorrectas:** La normal siempre es perpendicular; la fricción siempre es paralela.
> 4. **No aislar el cuerpo:** El D.C.L. debe mostrar SOLO las fuerzas sobre el cuerpo de interés.
> 5. **Confundir la dirección de la fricción:** Siempre se opone al movimiento (o al movimiento relativo).

---

## Referencias

### Libro: Serway 7ed Vol.1
- Capítulo 5: Aplicación de las leyes de Newton
- Secciones 5.1-5.2
- Páginas: 110-130

### Guías IUA
- [[03-Dinamica/Recursos/FUERZA - LEYES DE NEWTON - DCL - APLICACIONES - IUA.pdf|Guía 4: Fuerza y Leyes de Newton]]

---

## Enlaces Relacionados

- [[03-Dinamica/01-Leyes-de-Newton]] — Leyes fundamentales
- [[03-Dinamica/03-Friccion]] — Fuerza de fricción
- [[03-Dinamica/04-Movimiento-Circular]] — DCL en MCU
- [[03-Dinamica/05-Trabajo-y-Energia]] — Trabajo de fuerzas
