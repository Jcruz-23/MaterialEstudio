---
concepto_clave: "Choques"
tipo: concepto
tema: "fisica_i/dinamica"
subtema: "choques"
libro:
  autor: "Serway"
  edicion: "7ed"
  volumen: 1
  paginas: "225-250"
guias_iua:
  - "CANTIDAD DE MOVIMIENTO - IMPULSO - CONSERVACIÓN DE LA CANT. DE MOVIMIENTO - CHOQUES"
dependencias:
  - "[[03-Dinamica/06-Cantidad-de-Movimiento-e-Impulso]]"
  - "[[03-Dinamica/05-Trabajo-y-Energia]]"
aplicaciones:
  - "[[07-Centro-de-Masas/02-Movimiento-del-Centro-de-Masas]]"
dificultad: media-alta
estado: pendiente
tags:
  - fisica_i
  - fisica_i/dinamica
  - fisica_i/choques
  - fisica_i/colisiones
aliases:
  - "Choque Elástico"
  - "Choque Inelástico"
  - "Choque Perfectamente Inelástico"
  - "Colisión"
  - "Coeficiente de Restitución"
---

# Choques (Colisiones)

> [!tip] Concepto Central
> Un **choque** es una interacción breve entre dos cuerpos donde fuerzas internas grandes actúan por un tiempo corto. Se clasifican según se conserve o no la energía cinética.

---

## Clasificación de Choques

| Tipo | Momentum | Energía Cinética | Ejemplo |
|------|----------|------------------|---------|
| **Elástico** | ✅ Se conserva | ✅ Se conserva | Choques entre átomos, bolas de billar ideales |
| **Inelástico** | ✅ Se conserva | ❌ No se conserva (se pierde) | Choques cotidianos, autos |
| **Perfectamente inelástico** | ✅ Se conserva | ❌ Máxima pérdida | Los cuerpos se quedan juntos |

> [!note] Conservación
> En **todos** los choques se conserva la cantidad de movimiento (si no hay fuerzas externas). Solo en los elásticos se conserva la energía cinética.

---

## Choque Perfectamente Inelástico

Los cuerpos chocan y se quedan unidos (movimiento común final).

### Ecuación

$$m_1 v_{1i} + m_2 v_{2i} = (m_1 + m_2)v_f$$

$$v_f = \frac{m_1 v_{1i} + m_2 v_{2i}}{m_1 + m_2}$$

### Pérdida de Energía Cinética

$$\Delta K = K_f - K_i = \frac{1}{2}(m_1+m_2)v_f^2 - \frac{1}{2}m_1 v_{1i}^2 - \frac{1}{2}m_2 v_{2i}^2 < 0$$

> [!warning] Siempre hay pérdida
> En un choque perfectamente inelástico, siempre se pierde energía cinética (se transforma en calor, sonido, deformación).

---

## Choque Elástico (en 1 Dimensión)

Se conservan tanto el momentum como la energía cinética.

### Ecuaciones

**Conservación del momentum:**
$$m_1 v_{1i} + m_2 v_{2i} = m_1 v_{1f} + m_2 v_{2f}$$

**Conservación de la energía cinética:**
$$\frac{1}{2}m_1 v_{1i}^2 + \frac{1}{2}m_2 v_{2i}^2 = \frac{1}{2}m_1 v_{1f}^2 + \frac{1}{2}m_2 v_{2f}^2$$

### Solución General

$$v_{1f} = \frac{m_1 - m_2}{m_1 + m_2}v_{1i} + \frac{2m_2}{m_1 + m_2}v_{2i}$$

$$v_{2f} = \frac{2m_1}{m_1 + m_2}v_{1i} + \frac{m_2 - m_1}{m_1 + m_2}v_{2i}$$

### Casos Especiales

| Condición | Resultado |
|-----------|-----------|
| $m_1 = m_2$ | Intercambian velocidades: $v_{1f} = v_{2i}$, $v_{2f} = v_{1i}$ |
| $m_1 \gg m_2$, $v_{2i} = 0$ | $v_{1f} \approx v_{1i}$, $v_{2f} \approx 2v_{1i}$ |
| $m_1 \ll m_2$, $v_{2i} = 0$ | $v_{1f} \approx -v_{1i}$ (rebota), $v_{2f} \approx 0$ |

---

## Coeficiente de Restitución

$$e = \frac{v_{2f} - v_{1f}}{v_{1i} - v_{2i}}$$

| Valor | Tipo de choque |
|-------|---------------|
| $e = 1$ | Perfectamente elástico |
| $0 < e < 1$ | Inelástico |
| $e = 0$ | Perfectamente inelástico |

---

## Ejemplo Resuelto: Choque Perfectamente Inelástico

> [!example] Problema
> Un auto de 1000 kg viaja a 20 m/s y choca contra otro de 2000 kg que está en reposo. Se unen después del choque. ¿Cuál es su velocidad final?

**Solución:**

$$v_f = \frac{m_1 v_{1i} + m_2 v_{2i}}{m_1 + m_2} = \frac{(1000)(20) + (2000)(0)}{1000 + 2000} = \frac{20000}{3000} = 6.67 \text{ m/s}$$

---

## Ejemplo Resuelto: Choque Elástico

> [!example] Problema
> Dos bolas de billar: bola A (0.15 kg) a 4 m/s choca contra bola B (0.15 kg) en reposo. Choque elástico. ¿Velocidades finales?

**Solución:**

Como $m_1 = m_2$: **intercambian velocidades**
$$v_{1f} = 0 \text{ m/s}$$
$$v_{2f} = 4 \text{ m/s}$$

La bola A se detiene y la bola B se mueve a 4 m/s.

---

## Diagrama: Clasificación de Choques

```mermaid
graph TD
    A["Choque (Colisión)"] --> B{"¿Conservación de K?"}
    B -->|"Sí"| C["Elástico<br/>Kf = Ki<br/>vf calculada con 2 ecuaciones"]
    B -->|"No"| D["Inelástico<br/>Kf < Ki"]
    D --> E{"¿Cuerpos se unen?"}
    E -->|"Sí"| F["Perfectamente Inelástico<br/>vf = (m₁v₁ + m₂v₂)/(m₁+m₂)<br/>Máxima pérdida de K"]
    E -->|"No"| G["Inelástico Parcial<br/>Se necesita e (coef. de restitution)"]
```

---

## Errores Comunes

> [!warning] Alertas
> 1. **No verificar si el choque es elástico:** No asumir que K se conserva sin justificación.
> 2. **Olvidar que el momentum SIEMPRE se conserva** (sin fuerzas externas), independientemente del tipo de choque.
> 3. **Confundir choque inelástico con perfectly inelástico:** En el inelástico parcial, los cuerpos pueden rebotar.
> 4. **No considerar direcciones:** El momentum es vectorial. Usar signos consistentes.

---

## Referencias

### Libro: Serway 7ed Vol.1
- Capítulo 8: Cantidad de movimiento y colisiones
- Secciones 8.4-8.5
- Páginas: 225-250

### Guías IUA
- [[03-Dinamica/Recursos/CANTIDAD DE MOVIMIENTO - IMPULSO - CONSERVACIÓN DE LA CANT. DE MOVIMIENTO - CHOQUES - IUA.pdf|Guía 7: Cantidad de Movimiento y Choques]]

---

## Enlaces Relacionados

- [[03-Dinamica/06-Cantidad-de-Movimiento-e-Impulso]] — Cantidad de movimiento
- [[03-Dinamica/05-Trabajo-y-Energia]] — Energía en choques
- [[07-Centro-de-Masas/02-Movimiento-del-Centro-de-Masas]] — Momentum del CM
- [[01-Introduccion/02-Magnitudes-Escalares-y-Vectoriales]] — Vectores
