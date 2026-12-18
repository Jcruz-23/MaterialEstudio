---
concepto_clave: "Energía Potencial Gravitatoria"
tipo: concepto
tema: "fisica_i/gravitacion"
subtema: "energia_potencial_gravitatoria"
libro:
  autor: "Serway"
  edicion: "7ed"
  volumen: 1
  paginas: "390-410"
guias_iua:
  - "GRAVITACIÓN - LEY DE NEWTON PARA LA GRAVITACIÓN - FUERZA GRAVITACIONAL- ENERGÍA POT. GRAVITATORIA"
dependencias:
  - "[[05-Gravitacion/01-Ley-de-Gravitacion-Newton]]"
  - "[[03-Dinamica/05-Trabajo-y-Energia]]"
aplicaciones:
  - "[[03-Dinamica/05-Trabajo-y-Energia]]"
  - "[[06-Oscilaciones/01-Movimiento-Oscilatorio-Simple]]"
dificultad: media-alta
estado: pendiente
tags:
  - fisica_i
  - fisica_i/gravitacion
  - fisica_i/energia_potencial
  - fisica_i/energia_mecanica
aliases:
  - "Energía Potencial Gravitatoria Universal"
  - "Conservación de Energía Gravitatoria"
  - "Pozos de Potencial"
---

# Energía Potencial Gravitatoria

> [!tip] Concepto Central
> La **energia potencial gravitatoria** es la energía asociada a la posición de un cuerpo en un campo gravitatorio. A diferencia de la fórmula $U = mgh$ (válida cerca de la superficie), la expresión general incluye la dependencia con la distancia al centro del cuerpo.

---

## Energía Potencial Gravitatoria General

$$U = -G\frac{m_1 m_2}{r}$$

donde:
- $G$: constante gravitacional
- $m_1, m_2$: masas de los dos cuerpos
- $r$: distancia entre los centros de masa

> [!note] Signo Negativo
> El signo negativo indica que la energía potencial es **menor** (más negativa) cuando los cuerpos están más cerca. Se define $U = 0$ cuando $r \to \infty$.

---

## Cerca de la Superficie Terrestre

Cuando $h \ll R_T$:

$$U = mgh$$

donde $g = GM_T/R_T^2$ es la aceleración de gravedad local.

### Derivación

$$U(r) - U(R_T) = -\int_{R_T}^{r} F \, dr = -\int_{R_T}^{R_T+h} \left(-\frac{GMm}{r^2}\right) dr$$

$$\Delta U = GMm\left(\frac{1}{R_T} - \frac{1}{R_T+h}\right) \approx mgh$$

---

## Energía Mecánica en Órbita

Para un satélite en órbita circular:

$$E = K + U = \frac{1}{2}mv^2 - \frac{GMm}{r}$$

Sustituyendo $v^2 = GM/r$:

$$E = \frac{GMm}{2r} - \frac{GMm}{r} = -\frac{GMm}{2r}$$

> [!info] Energía Negativa
> La energía total es negativa, lo que indica que el satélite está **ligado** al planeta. Para escapar, necesitaría $E \geq 0$.

---

## Trayectorias en Gravitación

| Energía Total | Trayectoria |
|---------------|-------------|
| $E < 0$ | **Elipse** (órbita cerrada, satélite) |
| $E = 0$ | **Parábola** (velocidad de escape exacta) |
| $E > 0$ | **Hipérbola** (trayectoria abierta, cometa) |

---

## Ejemplo Resuelto

> [!example] Problema
> Un satélite de 100 kg está en órbita a 500 km sobre la superficie terrestre. Calcule:
> a) Su energía potencial gravitatoria
> b) Su energía cinética
> c) Su energía total

**Solución:**

$r = R_T + h = 6.37 \times 10^6 + 500 \times 10^3 = 6.87 \times 10^6$ m

a) Energía potencial:
$$U = -\frac{GMm}{r} = -\frac{(6.674 \times 10^{-11})(5.97 \times 10^{24})(100)}{6.87 \times 10^6} = -5.81 \times 10^9 \text{ J}$$

b) Energía cinética:
$$K = \frac{GMm}{2r} = \frac{5.81 \times 10^9}{2} = 2.90 \times 10^9 \text{ J}$$

c) Energía total:
$$E = K + U = -2.90 \times 10^9 \text{ J}$$

---

## Diagrama: Energía en Función de la Distancia

```mermaid
graph LR
    A["r = R_T (superficie)"] -->|"U = -GMm/R_T"| B["U mínimo (más negativo)"]
    C["r → ∞"] -->|"U → 0"| D["U = 0"]
    B -->|"Aumenta r"| E["U aumenta (menos negativo)"]
    E -->|"r → ∞"| F["U → 0"]
```

```
U(r)
  ↑
  │                     ╱ U = 0
  │                   ╱
  │                 ╱
  │               ╱
  │             ╱
  │           ╱
  │     ●───╱───  U = -GMm/r
  │    ╱
  │   ╱
  │──╱───────────────→ r
  │ ╱
  │╱
```

---

## Referencias

### Libro: Serway 7ed Vol.1
- Capítulo 13: Gravitación universal
- Sección 13.5: Energía potencial gravitatoria
- Páginas: 390-410

### Guías IUA
- [[05-Gravitacion/Recursos/GRAVITACIÓN - LEY DE NEWTON PARA LA GRAVITACIÓN - FUERZA GRAVITACIONAL- ENERGÍA POT. GRAVITATORIA - IUA.pdf|Guía 12: Gravitación]]

---

## Enlaces Relacionados

- [[05-Gravitacion/01-Ley-de-Gravitacion-Newton]] — Ley de gravitación
- [[03-Dinamica/05-Trabajo-y-Energia]] — Energía mecánica
- [[02-Cinematica/04-MCU-y-MCUniformemente-Acelerado]] — Movimiento circular
- [[06-Oscilaciones/01-Movimiento-Oscilatorio-Simple]] — Oscilaciones
