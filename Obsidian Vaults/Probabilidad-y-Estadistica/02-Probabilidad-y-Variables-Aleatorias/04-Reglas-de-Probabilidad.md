---
tags:
  - probabilidad_estadistica
  - tipo/concepto
  - materia/probabilidad
  - unidad/2
date: 2026-09-05
status: activo
tipo: concepto
aliases:
  - "Reglas de Probabilidad"
  - "Regla del Complemento"
  - "Regla de la Suma"
  - "Regla del Producto"
  - "Tablas Conjuntas"
  - "Árbol de Probabilidad"
---

# Reglas de Probabilidad

> [!info] Fuentes
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=56|Walpole p.53-58]] — Sección 2.5: Reglas aditivas
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=58|Walpole p.58-65]] — Sección 2.6: Probabilidad condicional
> - [[90-Recursos-Generales/Walpole-Referencias|Referencias Walpole]]

---

## Regla del Complemento

Se usa porque $P(\Omega)=1$:

$$P(A^c) = 1 - P(A)$$

**¿Cuándo usarla?** Cuando es más fácil calcular la probabilidad de que **NO** pase algo, que la de que sí pase.

**Ejemplo:** En una fábrica, el 92% de los productos son aceptables.
P(defectuoso) = 1 - 0.92 = **0.08**

---

## Regla de la Suma (Unión)

Para la probabilidad de que ocurra $A$ **o** $B$:

$$P(A \cup B) = P(A) + P(B) - P(A \cap B)$$

Se resta $P(A \cap B)$ para no contar dos veces la intersección.

### Caso excluyente

Si $A \cap B = \emptyset$:

$$P(A \cup B) = P(A) + P(B)$$

---

## Regla del Producto (Intersección)

Para la probabilidad de que ocurran $A$ **y** $B$ (probabilidad conjunta), usando probabilidad condicional:

$$P(A \cap B) = P(A|B) \cdot P(B) = P(B|A) \cdot P(A)$$

$P(B|A)$ se lee "probabilidad de B dado que A ya sucedió".

Para **n** eventos independientes:

$$P(A_1 \cap A_2 \cap \dots \cap A_n) = P(A_1) \cdot P(A_2) \cdot \dots \cdot P(A_n)$$

**¿Por qué se usa?** Porque muchas veces no directamente la probabilidad conjunta, pero sí sabemos la condicional. Por ejemplo: "¿qué tan probable es que llueva Y que se moje el piso?" → primero P(lluvia), luego P(se moja | llueve).

---

## Tipos de Probabilidad

Aparecen juntas en las tablas conjuntas:

| Tipo | Notación | Descripción | Ejemplo |
|------|----------|-------------|---------|
| **Conjunta** | $P(A \cap B)$ | Probabilidad de que ocurran A y B juntos | P(sabe inglés Y sabe francés) |
| **Condicional** | $P(A|B)$ | Probabilidad de A dado que B ya ocurrió | P(sabe inglés | sabe francés) |
| **Incondicional (marginal)** | $P(A)$ | Totales de fila/columna en una tabla | P(sabe inglés) |

---

## Tabla de Probabilidades Conjuntas

Se arma una tabla de doble entrada con los eventos de una variable en filas y los de otra en columnas. Cada celda es $P(A \cap B)$, y los totales de los márgenes son las probabilidades marginales (deben sumar 1).

### Ejemplo

|       | $B_1$ | $B_2$ | **Total** |
|-------|-------|-------|-----------|
| $A_1$ | 0.30  | 0.20  | **0.50**  |
| $A_2$ | 0.10  | 0.40  | **0.50**  |
| **Total** | **0.40** | **0.60** | **1.00** |

- $P(A_1 \cap B_1) = 0.30$ (conjunta)
- $P(A_1) = 0.50$ (marginal de fila)
- $P(B_1) = 0.40$ (marginal de columna)

### Tabla condicionada por fila

Se obtiene dividiendo cada celda por el total de su fila. Cada fila debe sumar 1.

|       | $B_1$ | $B_2$ |
|-------|-------|-------|
| $A_1$ | 0.60  | 0.40  |
| $A_2$ | 0.20  | 0.80  |

$P(B_1|A_1) = 0.30 / 0.50 = 0.60$

### Tabla condicionada por columna

Se obtiene dividiendo cada celda por el total de su columna. Cada columna debe sumar 1.

|       | $B_1$ | $B_2$ |
|-------|-------|-------|
| $A_1$ | 0.75  | 0.33  |
| $A_2$ | 0.25  | 0.67  |

$P(A_1|B_1) = 0.30 / 0.40 = 0.75$

---

## Árbol de Probabilidad

En cada "ramita" se aplica la regla del producto. Sirve para calcular todas las intersecciones posibles paso a paso cuando hay eventos secuenciales.

### Ejemplo

```
                    ┌── P(A₁∩B₁) = P(A₁)·P(B₁|A₁)
         ┌─ A₁ ────┤
         │          └── P(A₁∩B₂) = P(A₁)·P(B₂|A₁)
Inicio ──┤
         │          ┌── P(A₂∩B₁) = P(A₂)·P(B₁|A₂)
         └─ A₂ ────┤
                    └── P(A₂∩B₂) = P(A₂)·P(B₂|A₂)
```

### ¿Cómo leer el árbol?

1. **Primera ramificación:** eventos A₁ y A₂ con sus probabilidades iniciales P(A₁) y P(A₂)
2. **Segunda ramificación:** desde cada Aᵢ, se bifurcan los Bⱼ con sus condicionales P(Bⱼ|Aᵢ)
3. **Cada rama final:** es una intersección. Se multiplican las probabilidades a lo largo de la rama
4. **Verificación:** todas las ramas finales deben sumar 1

---

## Ejemplo Resuelto: Árbol

> [!example] Control de calidad
> Una fábrica tiene 3 líneas:
> - L1 produce 30% y tiene 5% defectuosos
> - L2 produce 50% y tiene 3% defectuosos
> - L3 produce 20% y tiene 8% defectuosos
>
> **a) ¿P(defectuoso)?**
>
> ```
>              ┌── L1∩D = 0.30 × 0.05 = 0.015
>    ┌─ L1 ───┤
>    │         └── L1∩D' = 0.30 × 0.95 = 0.285
> ───┤
>    │         ┌── L2∩D = 0.50 × 0.03 = 0.015
>    ├─ L2 ───┤
>    │         └── L2∩D' = 0.50 × 0.97 = 0.485
>    │
>    │         ┌── L3∩D = 0.20 × 0.08 = 0.016
>    └─ L3 ───┤
>              └── L3∩D' = 0.20 × 0.92 = 0.184
> ```
>
> P(D) = 0.015 + 0.015 + 0.016 = **0.046** (4.6%)
>
> **b) Si sale defectuoso, ¿de qué línea es más probable?**
>
> P(L1|D) = 0.015/0.046 = 0.326
> P(L2|D) = 0.015/0.046 = 0.326
> P(L3|D) = 0.016/0.046 = 0.348
>
> **L3** es la más probable, a pesar de producir menos.

---

## Ejemplo Resuelto: Tabla Conjunta

> [!example] Preferencias de clientes
> Una encuesta a 200 clientes da:
> - 120 prefieren producto A, 80 prefieren B
> - De los que prefieren A, 90 son hombres
> - De los que prefieren B, 30 son mujeres
>
> **Armar la tabla y calcular:**
>
> |       | Hombres | Mujeres | Total |
> |-------|---------|---------|-------|
> | A     | 90      | 30      | 120   |
> | B     | 50      | 30      | 80    |
> | Total | 140     | 60      | 200   |
>
> - P(A) = 120/200 = 0.60
> - P(Hombre) = 140/200 = 0.70
> - P(A ∩ Hombre) = 90/200 = 0.45
> - P(A | Hombre) = 90/140 = 0.643
> - P(Hombre | A) = 90/120 = 0.75

---

## Resumen: ¿Qué regla usar?

| Situación | Regla | Fórmula |
|-----------|-------|---------|
| P(A **no** pasa) | Complemento | P(A') = 1 - P(A) |
| P(A **o** B pasa) | Suma/Unión | P(A∪B) = P(A) + P(B) - P(A∩B) |
| P(A **y** B pasan) | Producto | P(A∩B) = P(A|B)·P(B) |
| P(A \| B ya pasó) | Definición | P(A|B) = P(A∩B) / P(B) |

---

## Enlaces Relacionados

- [[02-Probabilidad-y-Variables-Aleatorias/02-Probabilidad]] - Probabilidad básica
- [[02-Probabilidad-y-Variables-Aleatorias/03-Tecnicas-de-Conteo]] - Técnicas de conteo
- [[02-Probabilidad-y-Variables-Aleatorias/05-Independencia-y-Total]] - Independencia y probabilidad total
- [[00-MOC-Probabilidad-y-Estadistica]] - Volver al MOC
