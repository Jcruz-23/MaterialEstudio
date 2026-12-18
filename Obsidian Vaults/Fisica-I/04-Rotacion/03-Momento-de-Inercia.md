---
concepto_clave: "Momento de Inercia"
tipo: concepto
tema: "fisica_i/rotacion"
subtema: "momento_inercia"
libro:
  autor: "Serway"
  edicion: "7ed"
  volumen: 1
  paginas: "260-280"
guias_iua:
  - "CINEMÁTICA DEL SÓLIDO - VARIABLES ROTACIONALES - M.C.U.V. - ENERGÍA CINÉTICA ROTACIONAL Y MOMENTO DE INERCIA"
dependencias:
  - "[[04-Rotacion/01-Cinematica-Rotacional]]"
aplicaciones:
  - "[[04-Rotacion/02-Dinamica-Rotacional]]"
  - "[[04-Rotacion/04-Momento-Angular]]"
  - "[[04-Rotacion/05-Rototraslacion]]"
dificultad: media
estado: pendiente
tags:
  - fisica_i
  - fisica_i/rotacion
  - fisica_i/momento_inercia
  - fisica_i/ejes_paralelos
aliases:
  - "Momento de Inercia"
  - "Inercia Rotacional"
  - "Teorema de ejes paralelos"
  - "Energía Cinética Rotacional"
---

# Momento de Inercia

> [!tip] Concepto Central
> El **momento de inercia** ($I$) mide la resistencia de un cuerpo a cambiar su estado de rotación. Es el equivalente rotacional de la masa. Depende no solo de la masa, sino de **cómo se distribuye** respecto al eje de rotación.

---

## Definición General

Para un sistema de $n$ partículas:

$$I = \sum_{i=1}^{n} m_i r_i^2$$

Para un cuerpo continuo:

$$I = \int r^2 \, dm$$

donde $r_i$ es la distancia de cada partícula al eje de rotación.

### Unidad

$$1 \text{ kg·m}^2$$

---

## Momentos de Inercia Comunes

| Cuerpo | Eje | Momento de Inercia |
|--------|-----|-------------------|
| Anillo (aro) | Eje central, en el plano | $I = MR^2$ |
| Disco/Cilindro sólido | Eje central | $I = \frac{1}{2}MR^2$ |
| Esfera sólida | Eje central | $I = \frac{2}{5}MR^2$ |
| Esfera hueca | Eje central | $I = \frac{2}{3}MR^2$ |
| Barra delgada | Eje perpendicular, por el centro | $I = \frac{1}{12}ML^2$ |
| Barra delgada | Eje perpendicular, por un extremo | $I = \frac{1}{3}ML^2$ |

> [!note] Observación
> A mayor concentración de masa lejos del eje, mayor momento de inercia. Un anillo tiene mayor $I$ que un disco de igual masa y radio.

---

## Teorema de los Ejes Paralelos

Si se conoce el momento de inercia $I_{CM}$ respecto al centro de masa:

$$I = I_{CM} + Md^2$$

donde:
- $M$: masa total del cuerpo
- $d$: distancia entre el centro de masa y el nuevo eje

> [!info] Utilidad
> Este teorema permite calcular $I$ respecto a cualquier eje paralelo al que pasa por el CM.

---

## Energía Cinética Rotacional

Un cuerpo que rota tiene energía cinética rotacional:

$$K_{\text{rot}} = \frac{1}{2}I\omega^2$$

### Analogía

| Traslación | Rotación |
|------------|----------|
| $K = \frac{1}{2}mv^2$ | $K_{\text{rot}} = \frac{1}{2}I\omega^2$ |
| $m$ (masa) | $I$ (momento de inercia) |
| $v$ (velocidad) | $\omega$ (velocidad angular) |

---

## Ejemplo Resuelto

> [!example] Problema
> Un disco de 2 kg y radio 0.3 m gira a 10 rad/s. Calcule:
> a) Su momento de inercia
> b) Su energía cinética rotacional

**Solución:**

a) Momento de inercia del disco:
$$I = \frac{1}{2}MR^2 = \frac{1}{2}(2)(0.3)^2 = 0.09 \text{ kg·m}^2$$

b) Energía cinética rotacional:
$$K_{\text{rot}} = \frac{1}{2}I\omega^2 = \frac{1}{2}(0.09)(10)^2 = 4.5 \text{ J}$$

---

## Ejemplo: Teorema de Ejes Paralelos

> [!example] Problema
> Calcule el momento de inercia de un disco de masa $M$ y radio $R$ respecto a un eje tangente a su borde.

**Solución:**

$$I = I_{CM} + Md^2 = \frac{1}{2}MR^2 + MR^2 = \frac{3}{2}MR^2$$

---

## Diagrama: Comparación de Momentos de Inercia

```mermaid
graph TD
    A["Momento de Inercia (I)"] --> B["Depende de la distribución de masa"]
    B --> C["Más masa lejos del eje → Mayor I"]
    B --> D["Más masa cerca del eje → Menor I"]
    
    C --> C1["Anillo: I = MR²"]
    D --> D1["Disco: I = ½MR²"]
    D --> D2["Esfera: I = ⅖MR²"]
    
    E["Teorema de Ejes Paralelos"] --> F["I = I_CM + Md²"]
    F --> G["Permite calcular I respecto a cualquier eje"]
```

---

## Errores Comunes

> [!warning] Alertas
> 1. **Usar la masa en lugar del momento de inercia en rotación:** En $\tau = I\alpha$, se usa $I$, no $m$.
> 2. **Confundir el eje de rotación:** $I$ depende del eje elegido. Siempre especificar.
> 3. **No usar tablas de momentos de inercia:** No calcular $I$ desde cero si ya está tabulado.
> 4. **Olvidar el teorema de ejes paralelos:** Es una herramienta poderosa para ejes no centrales.

---

## Referencias

### Libro: Serway 7ed Vol.1
- Capítulo 10: Rotación de un cuerpo rígido
- Sección 10.2: Momento de inercia
- Páginas: 260-280

### Guías IUA
- [[04-Rotacion/Recursos/CINEMÁTICA DEL SÓLIDO - VARIABLES ROTACIONALES - M.C.U.V. - ENERGÍA CINÉTICA ROTACIONAL Y MOMENTO DE INERCIA - IUA.pdf|Guía 9: Cinemática del Sólido]]

---

## Enlaces Relacionados

- [[04-Rotacion/01-Cinematica-Rotacional]] — Variables rotacionales
- [[04-Rotacion/02-Dinamica-Rotacional]] — Segunda ley rotacional ($\tau = I\alpha$)
- [[04-Rotacion/04-Momento-Angular]] — $L = I\omega$
- [[04-Rotacion/05-Rototraslacion]] — Movimiento combinado
