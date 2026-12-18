---
concepto_clave: "Centro de Masas"
tipo: concepto
tema: "fisica_i/centro_de_masas"
subtema: "centro_de_masas"
libro:
  autor: "Serway"
  edicion: "7ed"
  volumen: 1
  paginas: "200-220"
guias_iua:
  - "CENTRO DE MASAS - MOVIMIENTO DEL CENTRO DE MASAS - APLICACIONES"
dependencias:
  - "[[01-Introduccion/02-Magnitudes-Escalares-y-Vectoriales]]"
  - "[[03-Dinamica/01-Leyes-de-Newton]]"
aplicaciones:
  - "[[07-Centro-de-Masas/02-Movimiento-del-Centro-de-Masas]]"
  - "[[04-Rotacion/06-Equilibrio-Estatico]]"
dificultad: media
estado: pendiente
tags:
  - fisica_i
  - fisica_i/centro_de_masas
  - fisica_i/cm
  - fisica_i/equilibrio
aliases:
  - "Centro de Masa"
  - "CM"
  - "Centro de Gravedad"
  - "Posición del CM"
---

# Centro de Masas

> [!tip] Concepto Central
> El **centro de masa** (CM) es un punto ficticio donde se puede considerar concentrada toda la masa de un sistema para analizar su movimiento traslacional. Es la "posición promedio" de la masa.

---

## Definición

### Para un Sistema Discreto de Partículas

$$\vec{r}_{CM} = \frac{\sum_{i=1}^{n} m_i \vec{r}_i}{\sum_{i=1}^{n} m_i} = \frac{\sum m_i \vec{r}_i}{M}$$

donde $M = \sum m_i$ es la masa total del sistema.

### En Componentes

$$x_{CM} = \frac{\sum m_i x_i}{M}, \qquad y_{CM} = \frac{\sum m_i y_i}{M}$$

### Para un Cuerpo Continuo

$$\vec{r}_{CM} = \frac{1}{M}\int \vec{r} \, dm$$

---

## Centro de Masas de Formas Simples

| Forma | Centro de Masa |
|-------|---------------|
| Barra uniforme | Punto medio |
| Disco/Cilindro uniforme | Centro geométrico |
| Esfera uniforme | Centro geométrico |
| Anillo uniforme | Centro geométrico |
| Triángulo uniforme | Baricentro (intersección de medianas) |
| Cuadrilátero | Intersección de diagonales (si es paralelogramo) |

---

## Simetría y Centro de Masa

> [!info] Atajo Importante
> Si un cuerpo tiene un **plano de simetría**, el CM está en ese plano. Si tiene **eje de simetría**, el CM está en ese eje. Si tiene **centro de simetría**, el CM coincide con ese centro.

---

## Ejemplo Resuelto: Dos Partículas

> [!example] Problema
> Partícula A: 3 kg en $x = 0$ m
> Partícula B: 5 kg en $x = 8$ m
> ¿Dónde está el centro de masa?

**Solución:**

$$x_{CM} = \frac{m_A x_A + m_B x_B}{m_A + m_B} = \frac{(3)(0) + (5)(8)}{3 + 5} = \frac{40}{8} = 5 \text{ m}$$

El CM está a 5 m del origen, más cerca de B (la masa mayor).

---

## Ejemplo Resuelto: Cuerpo Compuesto

> [!example] Problema
> Un disco de masa $M_1$ y radio $R$ tiene un agujero circular de radio $R/2$ cortado de un lado. ¿Dónde está el centro de masa del disco con agujero?

**Solución:**

Método de masa negativa:
- Disco completo: masa $M_1$, centro en $(0, 0)$
- Disco retirado: masa $M_2 = M_1/4$ (área = 1/4 del total), centro en $(R/2, 0)$

$$x_{CM} = \frac{M_1(0) - M_2(R/2)}{M_1 - M_2} = \frac{-(M_1/4)(R/2)}{M_1 - M_1/4} = \frac{-M_1 R/8}{3M_1/4} = -\frac{R}{6}$$

El CM se desplaza hacia el lado opuesto al agujero.

---

## Diagrama: Centro de Masas

```mermaid
graph TD
    A["Centro de Masas"] --> B["Sistema Discreto"]
    A --> C["Cuerpo Continuo"]
    
    B --> B1["r_CM = Σmᵢrᵢ / M"]
    C --> C1["r_CM = (1/M)∫r dm"]
    
    D["Propiedades"] --> E["Punto ficticio"]
    D --> F["Depende de la distribución de masa"]
    D --> G["Usar simetría cuando sea posible"]
```

---

## Referencias

### Libro: Serway 7ed Vol.1
- Capítulo 8: Sistemas de partículas
- Secciones 8.1-8.3
- Páginas: 200-220

### Guías IUA
- [[07-Centro-de-Masas/Recursos/CENTRO DE MASAS - MOVIMIENTO DEL CENTRO DE MASAS - APLICACIONES - IUA.pdf|Guía 8: Centro de Masas]]

---

## Enlaces Relacionados

- [[07-Centro-de-Masas/02-Movimiento-del-Centro-de-Masas]] — Movimiento del CM
- [[04-Rotacion/06-Equilibrio-Estatico]] — CM en equilibrio
- [[01-Introduccion/02-Magnitudes-Escalares-y-Vectoriales]] — Vectores
- [[03-Dinamica/01-Leyes-de-Newton]] — Segunda ley de Newton
