---
concepto_clave: "Caída Libre y Tiro Vertical"
tipo: concepto
tema: "fisica_i/cinematica"
subtema: "caida_libre"
libro:
  autor: "Serway"
  edicion: "7ed"
  volumen: 1
  paginas: "44-52"
guias_iua:
  - "CINEMÁTICA DEL PUNTO - VELOCIDAD Y ACELERACIÓN - M.R.U. - M.R.U.V. - APLICACIONES - C. LIBRE - T. VERTICAL"
dependencias:
  - "[[02-Cinematica/01-MRU-y-MRUV]]"
aplicaciones:
  - "[[02-Cinematica/03-Movimiento-de-Projectile]]"
  - "[[03-Dinamica/01-Leyes-de-Newton]]"
dificultad: media
estado: pendiente
tags:
  - fisica_i
  - fisica_i/cinematica
  - fisica_i/caida_libre
  - fisica_i/tiro_vertical
aliases:
  - "Caída Libre"
  - "Tiro Vertical"
  - "Tiro Vertical Ascendente"
  - "Gravedad"
  - "Aceleración de Gravedad"
---

# Caída Libre y Tiro Vertical

> [!tip] Concepto Central
> La **caída libre** es un caso particular del M.R.U.V. donde la única fuerza que actúa es la gravedad. El **tiro vertical** incluye un lanzamiento hacia arriba seguido de caída libre.

---

## Caída Libre

### Definición
Movimiento vertical de un cuerpo bajo la acción exclusiva de la gravedad, sin resistencia del aire.

### Condiciones
- La única fuerza es el peso: $\vec{W} = m\vec{g}$
- Aceleración constante: $g = 9.8$ m/s² (hacia abajo)
- Se toma el eje $y$ positivo hacia arriba

### Ecuaciones

| Ecuación | Fórmula |
|----------|---------|
| Velocidad | $v_y = v_{0y} - gt$ |
| Posición | $y = y_0 + v_{0y}t - \frac{1}{2}gt^2$ |
| Velocidad-Posición | $v_y^2 = v_{0y}^2 - 2g(y - y_0)$ |

> [!note] Convención
> El signo negativo aparece porque $g$ apunta hacia abajo (sentido negativo del eje $y$).

### Casos Particulares

#### Caída desde el Reposo ($v_0 = 0$)

$$v_y = -gt$$
$$y = y_0 - \frac{1}{2}gt^2$$
$$v_y^2 = -2g(y - y_0)$$

**Tiempo de caída desde altura $h$:**

$$t = \sqrt{\frac{2h}{g}}$$

**Velocidad al impactar:**

$$v = \sqrt{2gh}$$

> [!example] Ejemplo
> Una piedra se deja caer desde un edificio de 45 m. ¿Con qué velocidad impacta el suelo?
> $$v = \sqrt{2(9.8)(45)} = \sqrt{882} = 29.7 \text{ m/s}$$

---

## Tiro Vertical

### Definición
Lanzamiento de un cuerpo verticalmente hacia arriba con velocidad inicial $v_0$. El cuerpo sube, se detiene momentáneamente en el punto más alto, y luego cae libremente.

### Análisis del Movimiento

```
        y
        ↑
  y_max ●  (v = 0)
        │
        │    ↑ v₀ (lanzamiento)
        │    │
        │    │  Subida (a = -g)
        │    │
        │    ↓ 
        │  Bajada (a = -g)
        │
  y = 0 ●─────────→ t
        
        Tiempo de subida = Tiempo de bajada
```

### Ecuaciones

| Fase | Velocidad | Posición |
|------|-----------|----------|
| Subida | $v = v_0 - gt$ | $y = v_0 t - \frac{1}{2}gt^2$ |
| Bajada | $v = -g(t - t_{\text{subida}})$ | Misma ecuación |

### Momentos Clave

**Tiempo para alcanzar la altura máxima:**

$$t_{\text{max}} = \frac{v_0}{g}$$

**Altura máxima:**

$$y_{\text{max}} = \frac{v_0^2}{2g}$$

**Tiempo total de vuelo:**

$$t_{\text{total}} = \frac{2v_0}{g}$$

**Velocidad al volver al punto de lanzamiento:**

$$v_{\text{final}} = -v_0$$

> [!tip] Simetría
> El movimiento es simétrico: la velocidad al pasar por un punto en la subida tiene la misma magnitud pero sentido opuesto al pasar por el mismo punto en la bajada.

---

## Ejemplo Resuelto: Tiro Vertical

> [!example] Problema
> Un balón se lanza verticalmente hacia arriba con $v_0 = 30$ m/s desde el suelo. Calcule:
> a) Altura máxima
> b) Tiempo para alcanzarla
> c) Tiempo total de vuelo
> d) Velocidad al volver al suelo

**Solución:**

a) Altura máxima:
$$y_{\text{max}} = \frac{v_0^2}{2g} = \frac{(30)^2}{2(9.8)} = \frac{900}{19.6} = 45.9 \text{ m}$$

b) Tiempo de subida:
$$t_{\text{max}} = \frac{v_0}{g} = \frac{30}{9.8} = 3.06 \text{ s}$$

c) Tiempo total:
$$t_{\text{total}} = \frac{2v_0}{g} = \frac{60}{9.8} = 6.12 \text{ s}$$

d) Velocidad final:
$$v = -v_0 = -30 \text{ m/s}$$ (hacia abajo)

---

## Diagrama: Clasificación del Movimiento Vertical

```mermaid
graph TD
    A["Movimiento Vertical"] --> B{"Velocidad Inicial"}
    B -->|"v₀ = 0"| C["Caída Libre<br/>Solo cae"]
    B -->|"v₀ > 0 (hacia arriba)"| D["Tiro Vertical Ascendente<br/>Sube y luego cae"]
    B -->|"v₀ < 0 (hacia abajo)"| E["Tiro Vertical Descendente<br/>Se lanza hacia abajo"]
    
    C --> F["y = y₀ - ½gt²"]
    D --> G["Subida: v₀ - gt<br/>y_max = v₀²/2g"]
    E --> H["v₀t - ½gt²"]
```

---

## Errores Comunes

> [!warning] Alertas
> 1. **Olvidar el signo de $g$:** Si el eje positivo es hacia arriba, $g$ es negativo en las ecuaciones.
> 2. **Confundir velocidad con posición:** En el punto más alto, $v = 0$ pero $y \neq 0$.
> 3. **No considerar la dirección:** La velocidad es un vector; debe indicarse el sentido.
> 4. **Asumir que la velocidad es cero en el suelo:** Solo es cero si el objeto fue lanzado desde el suelo y regresa al mismo nivel.

---

## Referencias

### Libro: Serway 7ed Vol.1
- Capítulo 2: Movimiento a lo largo de una recta
- Sección 2.5: Caída libre
- Páginas: 44-52

### Guías IUA
- [[02-Cinematica/Recursos/CINEMÁTICA DEL PUNTO - VELOCIDAD Y ACELERACIÓN - M.R.U. - M.R.U.V. - APLICACIONES - C. LIBRE - T. VERTICAL - IUA.pdf|Guía 2: Cinemática del Punto]]

---

## Enlaces Relacionados

- [[02-Cinematica/01-MRU-y-MRUV]] — Ecuaciones del MRUV
- [[02-Cinematica/03-Movimiento-de-Projectile]] — Extensión a 2 dimensiones
- [[03-Dinamica/01-Leyes-de-Newton]] — Origen de la aceleración $g$
- [[05-Gravitacion/01-Ley-de-Gravitacion-Newton]] — Origen de $g$
