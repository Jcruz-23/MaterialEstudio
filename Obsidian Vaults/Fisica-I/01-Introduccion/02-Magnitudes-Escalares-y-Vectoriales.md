---
concepto_clave: "Magnitudes Escalares y Vectoriales"
tipo: concepto
tema: "fisica_i/introduccion"
subtema: "vectores"
libro:
  autor: "Serway"
  edicion: "7ed"
  volumen: 1
  paginas: "8-20"
guias_iua:
  - "LA MEDICIÓN Y LOS SISTEMAS DE MEDIDAS - MAGNITUDES ESCALARES Y VECTORIALES"
dependencias:
  - "[[01-Medicion-y-Unidades]]"
aplicaciones:
  - "[[02-Cinematica/05-Cinematica-del-Punto]]"
  - "[[02-Cinematica/01-MRU-y-MRUV]]"
dificultad: media
estado: pendiente
tags:
  - fisica_i
  - fisica_i/introduccion
  - fisica_i/vectores
  - fisica_i/algebra_vectorial
aliases:
  - "Vectores"
  - "Operaciones Vectoriales"
  - "Producto Escalar"
  - "Producto Vectorial"
---

# Magnitudes Escalares y Vectoriales

> [!tip] Concepto Central
> Las magnitudes físicas se clasifican en **escalares** (solo magnitud) y **vectores** (magnitud + dirección + sentido). El manejo correcto de los vectores es la base de toda la mecánica.

---

## Definiciones

| Tipo | Definición | Ejemplos |
|------|-----------|----------|
| **Escalar** | Magnitud definida únicamente por su valor numérico y unidad | Masa, tiempo, temperatura, energía, longitud |
| **Vector** | Magnitud definida por su valor numérico, unidad, dirección y sentido | Velocidad, aceleración, fuerza, momento, campo eléctrico |

---

## Representación Gráfica de un Vector

Un vector se representa como una flecha:

```
    Punto inicial (origen)
        ●━━━━━━━━━━━━━━━━━━━▶ Q  Punto final (punta)
              ─────────────
                  |a| (magnitud)
        
        Dirección: línea recta que contiene al vector
        Sentido: de P hacia Q
        Magnitud: longitud de la flecha = |a|
```

**Notación:**
- Vector $\vec{a}$ (flecha sobre la letra)
- Magnitud del vector $|\vec{a}|$ o simplemente $a$

---

## Operaciones Vectoriales

### 1. Suma de Vectores

#### Método Gráfico: Regla del Paralelogramo

```
              B
             ╱│
            ╱ │
           ╱  │
          ╱   │
         A    │
              │
        A + B (diagonal del paralelogramo)
```

#### Método Gráfico: Regla del Polígono (Cabeza a Cola)

```
   A          B          A + B
   ●━━━━━━━━▶●━━━━━━━━▶●
   
   Se ubica el origen de B en la punta de A
   El resultante va del origen de A a la punta de B
```

#### Método Analítico (Componentes)

Si $\vec{A} = (A_x, A_y)$ y $\vec{B} = (B_x, B_y)$:

$$\vec{R} = \vec{A} + \vec{B} = (A_x + B_x, \; A_y + B_y)$$

La magnitud del resultante:

$$|\vec{R}| = \sqrt{R_x^2 + R_y^2}$$

El ángulo de dirección:

$$\theta = \arctan\left(\frac{R_y}{R_x}\right)$$

---

### 2. Resta de Vectores

La resta se define como la suma con el vector opuesto:

$$\vec{A} - \vec{B} = \vec{A} + (-\vec{B})$$

El vector $-\vec{B}$ tiene la misma magnitud que $\vec{B}$ pero sentido opuesto.

---

### 3. Multiplicación por un Escalar

Si $k$ es un escalar y $\vec{A}$ es un vector:

$$k\vec{A}$$

- Si $k > 0$: el vector mantiene dirección y sentido, la magnitud se multiplica por $k$.
- Si $k < 0$: el vector invierte sentido, la magnitud se multiplica por $|k|$.
- Si $k = 0$: el vector resultante es el vector nulo $\vec{0}$.

---

### 4. Producto Escalar (o Producto Punto)

$$\vec{A} \cdot \vec{B} = |\vec{A}| \cdot |\vec{B}| \cdot \cos\theta$$

donde $\theta$ es el ángulo entre ambos vectores.

**Propiedades:**
- Conmutativo: $\vec{A} \cdot \vec{B} = \vec{B} \cdot \vec{A}$
- El resultado es un **escalar** (no un vector).
- $\vec{A} \cdot \vec{B} = 0$ si y solo si los vectores son perpendiculares ($\theta = 90°$).

**En componentes:**

$$\vec{A} \cdot \vec{B} = A_x B_x + A_y B_y + A_z B_z$$

> [!example] Ejemplo
> $\vec{A} = 3\hat{i} + 4\hat{j}$ y $\vec{B} = 2\hat{i} - \hat{j}$
> $\vec{A} \cdot \vec{B} = (3)(2) + (4)(-1) = 6 - 4 = 2$

---

### 5. Producto Vectorial (o Producto Cruz)

$$\vec{A} \times \vec{B} = |\vec{A}| \cdot |\vec{B}| \cdot \sin\theta \; \hat{n}$$

donde $\hat{n}$ es un vector unitario perpendicular al plano formado por $\vec{A}$ y $\vec{B}$, dado por la **regla de la mano derecha**.

**Propiedades:**
- Anticommutativo: $\vec{A} \times \vec{B} = -(\vec{B} \times \vec{A})$
- El resultado es un **vector** perpendicular a ambos vectores originales.
- $\vec{A} \times \vec{B} = \vec{0}$ si los vectores son paralelos ($\theta = 0°$ o $180°$).

**En componentes (determinante):**

$$\vec{A} \times \vec{B} = \begin{vmatrix} \hat{i} & \hat{j} & \hat{k} \\ A_x & A_y & A_z \\ B_x & B_y & B_z \end{vmatrix}$$

---

## Componentes de un Vector

Un vector en 2D puede descomponerse en sus componentes ortogonales:

$$\vec{A} = A_x \hat{i} + A_y \hat{j}$$

donde:

$$A_x = |\vec{A}| \cos\theta \qquad A_y = |\vec{A}| \sin\theta$$

Y la magnitud:

$$|\vec{A}| = \sqrt{A_x^2 + A_y^2}$$

```
            y
            ↑    
            │   /  A (vector)
            │  /
            │ / θ
            │/────────→ x
            
     Ax = A cos θ    (componente horizontal)
     Ay = A sin θ    (componente vertical)
```

---

## Base Ortonormal

Los vectores unitarios $\hat{i}$, $\hat{j}$, $\hat{k}$ forman una **base ortonormal** (mutuamente perpendiculares y de magnitud 1):

$$\hat{i} \cdot \hat{i} = \hat{j} \cdot \hat{j} = \hat{k} \cdot \hat{k} = 1$$
$$\hat{i} \cdot \hat{j} = \hat{i} \cdot \hat{k} = \hat{j} \cdot \hat{k} = 0$$

---

## Resumen de Propiedades

| Propiedad | Suma | Resta | Producto Escalar | Producto Cruz |
|-----------|------|-------|------------------|---------------|
| Resultado | Vector | Vector | **Escalar** | **Vector** |
| Conmutativa | ✅ | ✅ | ✅ | ❌ |
| Asociativa | ✅ | ✅ | ✅ | ❌ |
| Distributiva | ✅ | ✅ | ✅ | ✅ |

---

## Diagrama: Clasificación de Magnitudes

```mermaid
graph TD
    A["Magnitudes Físicas"] --> B["Escalares"]
    A --> C["Vectoriales"]
    
    B --> B1["Masa (kg)"]
    B --> B2["Tiempo (s)"]
    B --> B3["Temperatura (K)"]
    B --> B4["Energía (J)"]
    
    C --> C1["Velocidad (m/s)"]
    C --> C2["Aceleración (m/s²)"]
    C --> C3["Fuerza (N)"]
    C --> C4["Cantidad de movimiento (kg·m/s)"]
```

---

## Referencias

### Libro: Serway 7ed Vol.1
- Capítulo 1: Movimiento a lo largo de una recta
- Sección 1.2: Componentes de un vector
- Páginas: 8-20

### Guías IUA
- [[01-Introduccion/Recursos/LA MEDICIÓN Y LOS SISTEMAS DE MEDIDAS - MAGNITUDES ESCALARES Y VECTORIALES.pdf|Guía 1: Medición y Sistemas de Medida]]

---

## Enlaces Relacionados

- [[01-Medicion-y-Unidades]] — Tema anterior
- [[03-Sistemas-de-Medida]] — Sistemas de medida
- [[02-Cinematica/05-Cinematica-del-Punto]] — Aplicación en cinemática
- [[02-Cinematica/01-MRU-y-MRUV]] — Movimiento rectilíneo
