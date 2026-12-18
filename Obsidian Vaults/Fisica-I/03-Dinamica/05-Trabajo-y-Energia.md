---
concepto_clave: "Trabajo y Energía Mecánica"
tipo: concepto
tema: "fisica_i/dinamica"
subtema: "trabajo_energia"
libro:
  autor: "Serway"
  edicion: "7ed"
  volumen: 1
  paginas: "161-200"
guias_iua:
  - "TRABAJO Y ENERGÍA MECÁNICA - T.T.K."
dependencias:
  - "[[03-Dinamica/01-Leyes-de-Newton]]"
  - "[[03-Dinamica/02-Diagrama-de-Cuerpo-Libre]]"
aplicaciones:
  - "[[03-Dinamica/06-Cantidad-de-Movimiento-e-Impulso]]"
  - "[[06-Oscilaciones/02-Sistema-Masa-Resorte]]"
dificultad: media-alta
estado: pendiente
tags:
  - fisica_i
  - fisica_i/dinamica
  - fisica_i/trabajo
  - fisica_i/energia
  - fisica_i/ttk
aliases:
  - "Trabajo"
  - "Energía Cinética"
  - "Energía Potencial"
  - "Energía Mecánica"
  - "Teorema Trabajo-Kinética"
  - "Conservación de la Energía"
  - "T.T.K."
---

# Trabajo y Energía Mecánica

> [!tip] Concepto Central
> El **trabajo** es la transferencia de energía por medio de fuerzas. La **energía** es la capacidad de realizar trabajo. El **Teorema Trabajo-Kinética** relaciona el trabajo neto con el cambio de energía cinética.

---

## Trabajo

### Definición

El trabajo $W$ de una fuerza constante $\vec{F}$ sobre un cuerpo que se desplaza $\Delta\vec{r}$ es:

$$W = \vec{F} \cdot \Delta\vec{r} = F \Delta r \cos\theta$$

donde $\theta$ es el ángulo entre la fuerza y el desplazamiento.

### Unidad

$$1 \text{ J (Julio)} = 1 \text{ N·m} = 1 \text{ kg·m²/s²}$$

### Significado del Ángulo

| Ángulo | $\cos\theta$ | Trabajo |
|--------|-------------|---------|
| $\theta = 0°$ | +1 | **Positivo** (la fuerza favorece el movimiento) |
| $\theta = 90°$ | 0 | **Nulo** (la fuerza es perpendicular al movimiento) |
| $\theta = 180°$ | -1 | **Negativo** (la fuerza se opone al movimiento) |

> [!note] Trabajo de Fuerzas Comunes
> - **Peso:** $W = mg\Delta h \cos\theta$ (positivo si baja, negativo si sube)
> - **Normal:** $W = 0$ (siempre perpendicular al desplazamiento)
> - **Fricción:** $W = -f_k d$ (siempre negativa)
> - **Tensión:** $W = 0$ (si la cuerda es inextensible y el cuerpo se mueve perpendicular a ella)

---

## Energía Cinética

### Definición

$$K = \frac{1}{2}mv^2$$

- Es una magnitud **escalar** y siempre **positiva**.
- Depende de la masa y la rapidez del cuerpo.

---

## Energía Potencial

### Energía Potencial Gravitatoria

$$U_g = mgh$$

donde $h$ es la altura sobre un nivel de referencia (se elige arbitrariamente).

### Energía Potencial Elástica (Resorte)

$$U_s = \frac{1}{2}kx^2$$

donde:
- $k$: constante del resorte (N/m)
- $x$: deformación del resorte desde su longitud de equilibrio

> [!info] Nivel de Referencia
> La energía potencial depende del punto donde se mida la altura. Solo importan los **cambios** de energía potencial, no los valores absolutos.

---

## Energía Mecánica

$$E = K + U$$

### Conservación de la Energía Mecánica

> [!quote] Principio
> Si solo actúan fuerzas conservativas (peso, fuerza elástica), la energía mecánica total se conserva:

$$E_i = E_f$$
$$K_i + U_i = K_f + U_f$$

> [!warning] Fuerzas No Conservativas
> Si hay fricción u otras fuerzas disipativas, la energía mecánica **no** se conserva:
> $$E_f = E_i + W_{\text{nc}}$$
> donde $W_{\text{nc}}$ es el trabajo de las fuerzas no conservativas (generalmente negativo).

---

## Teorema Trabajo-Kinética (T.T.K.)

> [!quote] Teorema
> El trabajo neto realizado sobre un cuerpo es igual al cambio de su energía cinética:

$$W_{\text{net}} = \Delta K = K_f - K_i$$
$$W_{\text{net}} = \frac{1}{2}mv_f^2 - \frac{1}{2}mv_i^2$$

> [!info] Relación con la Segunda Ley
> El T.T.K. es una reformulación de la segunda ley de Newton integrada en el espacio. Es útil cuando se conocen fuerzas y se quiere hallar velocidad, o viceversa.

---

## Resumen de Fórmulas

| Concepto | Fórmula | Unidad |
|----------|---------|--------|
| Trabajo | $W = F\Delta r\cos\theta$ | J |
| Energía cinética | $K = \frac{1}{2}mv^2$ | J |
| Energía potencial gravitatoria | $U_g = mgh$ | J |
| Energía potencial elástica | $U_s = \frac{1}{2}kx^2$ | J |
| Energía mecánica | $E = K + U$ | J |
| T.T.K. | $W_{\text{net}} = \Delta K$ | J |
| Conservación | $E_i = E_f$ | J |

---

## Ejemplo Resuelto: Conservación de Energía

> [!example] Problema
> Un bloque de 2 kg se desliza desde el reposo desde una altura de 5 m por un plano sin fricción. ¿Cuál es su velocidad al llegar al fondo?

**Solución:**

Por conservación de la energía mecánica:
$$K_i + U_i = K_f + U_f$$
$$0 + mgh = \frac{1}{2}mv_f^2 + 0$$
$$v_f = \sqrt{2gh} = \sqrt{2(9.8)(5)} = \sqrt{98} = 9.9 \text{ m/s}$$

> [!tip] Ventaja
> Este método no requiere conocer la forma del plano ni la distancia recorrida. Solo importa la diferencia de altura.

---

## Ejemplo Resuelto: TTK con Fricción

> [!example] Problema
> Un bloque de 5 kg se desplaza 10 m sobre una superficie horizontal con fricción ($\mu_k = 0.3$). Si parte del reposo, ¿cuál es su velocidad final?

**Solución:**

El trabajo de la fricción:
$$W_f = -f_k d = -\mu_k mgd = -(0.3)(5)(9.8)(10) = -147 \text{ J}$$

Por el TTK:
$$W_{\text{net}} = \Delta K$$
$$-147 = \frac{1}{2}(5)v_f^2 - 0$$
$$v_f^2 = \frac{-147 \times 2}{5} = -58.8$$

> [!warning] Resultado
> $v_f^2 < 0$ es imposible. Esto significa que el bloque **se detiene antes** de recorrer los 10 m. La fricción consume toda la energía cinética antes.

---

## Diagrama: Transformaciones de Energía

```mermaid
graph TD
    A["Energía Mecánica (E)"] --> B["Energía Cinética (K)"]
    A --> C["Energía Potencial (U)"]
    
    B --> B1["K = ½mv²"]
    C --> C1["U_g = mgh"]
    C --> C2["U_s = ½kx²"]
    
    D["Fuerzas Conservativas<br/>(peso, elástica)"] -->|"conservan E"| E["Ki + Ui = Kf + Uf"]
    F["Fuerzas No Conservativas<br/>(fricción)"] -->|"modifican E"| G["Ef = Ei + W_nc"]
```

---

## Errores Comunes

> [!warning] Alertas
> 1. **Confundir trabajo con energía:** El trabajo es una **transferencia** de energía; la energía es una **propiedad** del sistema.
> 2. **Olvidar el ángulo en el trabajo:** $W = Fd\cos\theta$, no simplemente $W = Fd$.
> 3. **No definir el nivel de referencia:** Para $U_g = mgh$, siempre elegir un nivel donde $h = 0$.
> 4. **Asumir conservación siempre:** Solo se conserva si no hay fuerzas disipativas.

---

## Referencias

### Libro: Serway 7ed Vol.1
- Capítulo 7: Trabajo y energía
- Secciones 7.1-7.6
- Páginas: 161-200

### Guías IUA
- [[03-Dinamica/Recursos/TRABAJO Y ENERGÍA MECÁNICA - T.T.K. - IUA.pdf|Guía 6: Trabajo y Energía Mecánica]]

---

## Enlaces Relacionados

- [[03-Dinamica/01-Leyes-de-Newton]] — Segunda ley de Newton
- [[03-Dinamica/03-Friccion]] — Fuerza disipativa
- [[03-Dinamica/06-Cantidad-de-Movimiento-e-Impulso]] — Cantidad de movimiento
- [[06-Oscilaciones/02-Sistema-Masa-Resorte]] — Energía en oscilaciones
- [[05-Gravitacion/02-Energia-Potencial-Gravitatoria]] — Energía potencial gravitatoria
