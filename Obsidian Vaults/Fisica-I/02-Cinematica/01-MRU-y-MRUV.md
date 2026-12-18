---
concepto_clave: "Movimiento Rectilíneo Uniforme y Uniformemente Acelerado"
tipo: concepto
tema: "fisica_i/cinematica"
subtema: "mru_mruv"
libro:
  autor: "Serway"
  edicion: "7ed"
  volumen: 1
  paginas: "21-50"
guias_iua:
  - "CINEMÁTICA DEL PUNTO - VELOCIDAD Y ACELERACIÓN - M.R.U. - M.R.U.V. - APLICACIONES - C. LIBRE - T. VERTICAL"
dependencias:
  - "[[01-Introduccion/01-Medicion-y-Unidades]]"
  - "[[01-Introduccion/02-Magnitudes-Escalares-y-Vectoriales]]"
aplicaciones:
  - "[[02-Cinematica/02-Caida-Libre-y-Tiro-Vertical]]"
  - "[[02-Cinematica/03-Movimiento-de-Projectile]]"
dificultad: media
estado: pendiente
tags:
  - fisica_i
  - fisica_i/cinematica
  - fisica_i/mru
  - fisica_i/mruv
aliases:
  - "MRU"
  - "MRUV"
  - "Movimiento Uniforme"
  - "Movimiento Uniformemente Acelerado"
  - "Ecuaciones de Movimiento"
---

# Movimiento Rectilíneo Uniforme y Uniformemente Acelerado

> [!tip] Concepto Central
> El **M.R.U.** describe movimiento con velocidad constante (aceleración cero). El **M.R.U.V.** describe movimiento con aceleración constante. Son los dos modelos fundamentales de la cinemática.

---

## Movimiento Rectilíneo Uniforme (M.R.U.)

### Definición
Movimiento en línea recta con **velocidad constante** (magnitud y dirección).

### Características
- $a = 0$ (aceleración nula)
- $v = \text{constante}$
- La posición varía linealmente con el tiempo

### Ecuación de Posición

$$x(t) = x_0 + v \cdot t$$

donde:
- $x_0$: posición inicial
- $v$: velocidad constante
- $t$: tiempo transcurrido

### Representación Gráfica

```
x(t)
 ↑    
 │      ╱  (pendiente = v)
 │     ╱
 │    ╱
 │   ╱
 │  ╱
 │ ╱
 ●─────────→ t
 x₀
```

> [!info] Interpretación Gráfica
> En un gráfico posición vs. tiempo, el M.R.U. es una **recta** cuya pendiente es la velocidad.

---

## Movimiento Rectilíneo Uniformemente Acelerado (M.R.U.V.)

### Definición
Movimiento en línea recta con **aceleración constante**.

### Características
- $a = \text{constante} \neq 0$
- La velocidad cambia linealmente con el tiempo
- El desplazamiento depende del tiempo al cuadrado

### Ecuaciones Fundamentales

| Ecuación | Fórmula | Relación |
|----------|---------|----------|
| Velocidad | $v = v_0 + at$ | $v \leftrightarrow t$ |
| Posición | $x = x_0 + v_0 t + \frac{1}{2}at^2$ | $x \leftrightarrow t$ |
| Velocidad-Posición | $v^2 = v_0^2 + 2a(x - x_0)$ | $v \leftrightarrow x$ |
| Posición (promedio) | $x = x_0 + \frac{v_0 + v}{2} \cdot t$ | $x \leftrightarrow v$ |

> [!note] Ecuación Clave
> Las 4 ecuaciones contienen 5 variables: $x$, $x_0$, $v_0$, $v$, $a$, $t$. Conociendo 3, se pueden hallar las otras 2.

### Representación Gráfica

```
v(t)                              x(t)
 ↑                                  ↑
 │        ╱ (pendiente = a)         │      ╱╱ (parábola)
 │       ╱                          │    ╱╱
 │      ╱                           │  ╱╱
 │     ╱                            │╱╱
 │    ╱                             ●
 ●─────────→ t                   x₀─────────→ t
v₀                                 
```

> [!tip] Regla Práctica
> La pendiente del gráfico $v$ vs. $t$ es la **aceleración**. La pendiente del gráfico $x$ vs. $t$ es la **velocidad**.

---

## Resolución de Problemas M.R.U.V.

### Método Pasos a Seguir

1. **Identificar** las variables conocidas y la incógnita.
2. **Elegir** la ecuación que relacione las variables conocidas con la incógnita.
3. **Sustituir** valores con sus unidades.
4. **Resolver** algebraicamente.
5. **Verificar** dimensionalmente y con sentido físico.

> [!warning] Convención de Signos
> - Definir un **eje positivo** (generalmente la dirección del movimiento inicial).
> - Si la aceleración tiene el mismo sentido que la velocidad → el cuerpo **aumenta** de velocidad.
> - Si la aceleración tiene sentido contrario → el cuerpo **frena**.

---

## Ejemplo Resuelto

> [!example] Problema
> Un auto parte del reposo y acelera uniformemente a 3 m/s². ¿Qué distancia recorre en 5 segundos?

**Datos:**
- $v_0 = 0$ (parte del reposo)
- $a = 3$ m/s²
- $t = 5$ s
- Incógnita: $x - x_0 = ?$

**Solución:**
$$x - x_0 = v_0 t + \frac{1}{2}at^2 = 0 + \frac{1}{2}(3)(5)^2 = \frac{1}{2}(3)(25) = 37.5 \text{ m}$$

**Verificación:** Las unidades son correctas (m/s² × s² = m).

---

## Diagrama: Relación entre MRU y MRUV

```mermaid
graph TD
    A["Movimiento Rectilíneo"] --> B{"¿Aceleración?"}
    B -->|"a = 0"| C["M.R.U.<br/>v = constante<br/>x = x₀ + vt"]
    B -->|"a = const ≠ 0"| D["M.R.U.V.<br/>v = v₀ + at<br/>x = x₀ + v₀t + ½at²"]
    B -->|"a = f(t)"| E["Movimiento variable<br/>(cálculo diferencial)"]
```

---

## Referencias

### Libro: Serway 7ed Vol.1
- Capítulo 2: Movimiento a lo largo de una recta
- Secciones 2.1-2.6
- Páginas: 21-50

### Guías IUA
- [[02-Cinematica/Recursos/CINEMÁTICA DEL PUNTO - VELOCIDAD Y ACELERACIÓN - M.R.U. - M.R.U.V. - APLICACIONES - C. LIBRE - T. VERTICAL - IUA.pdf|Guía 2: Cinemática del Punto]]

---

## Enlaces Relacionados

- [[02-Cinematica/02-Caida-Libre-y-Tiro-Vertical]] — Aplicación del MRUV
- [[02-Cinematica/05-Cinematica-del-Punto]] — Definiciones formales
- [[03-Dinamica/01-Leyes-de-Newton]] — Causa de la aceleración (siguiente unidad)
- [[01-Introduccion/02-Magnitudes-Escalares-y-Vectoriales]] — Vectores
