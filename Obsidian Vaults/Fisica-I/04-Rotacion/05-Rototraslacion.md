---
concepto_clave: "Rototraslación"
tipo: concepto
tema: "fisica_i/rotacion"
subtema: "rototraslacion"
libro:
  autor: "Serway"
  edicion: "7ed"
  volumen: 1
  paginas: "330-350"
guias_iua:
  - "DINAMICA DEL SOLIDO - OTRA FORMA DE EXPRESAR LA SEG. LEY DE NEWTON – RELACION ENTRE Io, Lo y w –ROTOTRASLACION – EQUILIBRIO ESTÁTICO"
dependencias:
  - "[[04-Rotacion/01-Cinematica-Rotacional]]"
  - "[[04-Rotacion/03-Momento-de-Inercia]]"
  - "[[03-Dinamica/01-Leyes-de-Newton]]"
aplicaciones:
  - "[[04-Rotacion/06-Equilibrio-Estatico]]"
  - "[[07-Centro-de-Masas/02-Movimiento-del-Centro-de-Masas]]"
dificultad: media-alta
estado: pendiente
tags:
  - fisica_i
  - fisica_i/rotacion
  - fisica_i/rototraslacion
  - fisica_i/rodadura
aliases:
  - "Rodadura"
  - "Movimiento de Rodadura"
  - "Sin Deslizamiento"
  - "v = rω"
---

# Rototraslación

> [!tip] Concepto Central
> La **rototraslación** es el movimiento combinado de **traslación** y **rotación**. Es el caso más general del movimiento de un sólido rígido. Un ejemplo clásico es una rueda que rueda sin deslizar.

---

## Condición de Rodadura Sin Deslizamiento

$$v_{CM} = R\omega$$

donde:
- $v_{CM}$: velocidad del centro de masa
- $R$: radio del cuerpo que rueda
- $\omega$: velocidad angular

> [!note] Interpretación
> En cada instante, el punto de contacto con el suelo está en reposo momentáneo (respecto al suelo). La velocidad del CM es igual a la velocidad de un punto del borde respecto al CM.

---

## Energía Cinética en Rototraslación

$$K_{\text{total}} = K_{\text{traslación}} + K_{\text{rotación}}$$

$$K_{\text{total}} = \frac{1}{2}Mv_{CM}^2 + \frac{1}{2}I_{CM}\omega^2$$

Sustituyendo $v_{CM} = R\omega$:

$$K_{\text{total}} = \frac{1}{2}\left(MR^2 + I_{CM}\right)\omega^2$$

O bien:

$$K_{\text{total}} = \frac{1}{2}Mv_{CM}^2\left(1 + \frac{I_{CM}}{MR^2}\right)$$

---

## Momento de Inercia Efectivo

Se define el **momento de inercia efectivo**:

$$I_{\text{efectivo}} = MR^2 + I_{CM}$$

$$K_{\text{total}} = \frac{1}{2}I_{\text{efectivo}}\omega^2$$

---

## Ejemplo Resuelto: Disco Rodando

> [!example] Problema
> Un disco sólido de 5 kg y radio 0.2 m rueda sin deslizar a una velocidad angular de 10 rad/s. Calcule:
> a) Velocidad del centro de masa
> b) Energía cinética total
> c) Energía cinética de traslación vs. rotación

**Solución:**

a) Velocidad del CM:
$$v_{CM} = R\omega = (0.2)(10) = 2 \text{ m/s}$$

b) Energía cinética total:
$$K = \frac{1}{2}Mv_{CM}^2 + \frac{1}{2}I_{CM}\omega^2$$
$$I_{CM} = \frac{1}{2}MR^2 = \frac{1}{2}(5)(0.2)^2 = 0.1 \text{ kg·m}^2$$
$$K = \frac{1}{2}(5)(4) + \frac{1}{2}(0.1)(100) = 10 + 5 = 15 \text{ J}$$

c) Distribución:
- Traslación: $K_{\text{tras}} = 10$ J (66.7%)
- Rotación: $K_{\text{rot}} = 5$ J (33.3%)

> [!info] Proporción para un disco
> Para un disco sólido que rueda sin deslizar, $K_{\text{rot}} = \frac{1}{3}K_{\text{total}}$ siempre.

---

## Comparación: Diferentes Cuerpos Rodando

| Cuerpo | $I_{CM}$ | $K_{\text{rot}}/K_{\text{total}}$ | $v_{CM}$ en el fondo de un plano inclinado |
|--------|----------|-------------------------------------|------------------------------------------|
| Anillo | $MR^2$ | 1/2 | $\sqrt{gh}$ |
| Disco | $\frac{1}{2}MR^2$ | 1/3 | $\sqrt{\frac{4gh}{3}}$ |
| Esfera sólida | $\frac{2}{5}MR^2$ | 2/7 | $\sqrt{\frac{10gh}{7}}$ |
| Esfera hueca | $\frac{2}{3}MR^2$ | 2/5 | $\sqrt{\frac{6gh}{5}}$ |
| Deslizando (sin rotar) | 0 | 0 | $\sqrt{2gh}$ |

> [!tip] ¿Quién llega primero?
> El que desliza sin rotar llega primero (mayor $v$). Entre los que ruedan, la esfera sólida es la más rápida porque tiene menor $I_{CM}$ relativo.

---

## Diagrama: Rodadura Sin Deslizamiento

```mermaid
graph TD
    A["Rototraslación"] --> B["Traslación del CM"]
    A --> C["Rotación alrededor del CM"]
    
    B --> B1["v_CM = Rω"]
    C --> C1["ω = v_CM / R"]
    
    D["Energía Cinética"] --> E["K_tras = ½Mv²_CM"]
    D --> F["K_rot = ½I_CM·ω²"]
    D --> G["K_total = K_tras + K_rot"]
```

---

## Referencias

### Libro: Serway 7ed Vol.1
- Capítulo 10: Rotación de un cuerpo rígido
- Secciones 10.7-10.8
- Páginas: 330-350

### Guías IUA
- [[04-Rotacion/Recursos/DINAMICA DEL SOLIDO - OTRA FORMA DE EXPRESAR LA SEG. LEY DE NEWTON – RELACION ENTRE Io, Lo y w –ROTOTRASLACION – EQUILIBRIO ESTÁTICO - IUA.pdf|Guía 11: Rototraslación y Equilibrio]]

---

## Enlaces Relacionados

- [[04-Rotacion/01-Cinematica-Rotacional]] — Variables rotacionales
- [[04-Rotacion/03-Momento-de-Inercia]] — $I_{CM}$ de diferentes cuerpos
- [[04-Rotacion/02-Dinamica-Rotacional]] — Torque
- [[03-Dinamica/05-Trabajo-y-Energia]] — Energía cinética
- [[07-Centro-de-Masas/02-Movimiento-del-Centro-de-Masas]] — Movimiento del CM


## Tabla ANOVA en Regresión Lineal Simple

> [!definition] Definición  
> La **tabla ANOVA** permite determinar si el modelo de regresión es estadísticamente significativo, comparando la variación explicada con la variación no explicada.

### Tabla ANOVA

|Fuente|GL|SC|CM|F|
|---|---|---|---|---|
|Regresión|1|SSR|SSR / 1|MSR / MSE|
|Error|n - 2|SSE|SSE / (n - 2)|—|
|Total|n - 1|SST|—|—|

Donde:

- **GL:** grados de libertad.
    
- **SC:** suma de cuadrados.
    
- **CM:** cuadrado medio (SC / GL).
    
- **F:** estadístico que compara la variación explicada con la no explicada.
    

### Prueba de hipótesis

- **H₀:** β₁ = 0 → No existe relación lineal.
    
- **H₁:** β₁ ≠ 0 → Existe relación lineal.
    

**Estadístico:**

$$  
F=\frac{MSR}{MSE}  
$$

**Regla de decisión:**

- Si F calculado > F crítico → **Rechazar H₀**.
    
- Si F calculado ≤ F crítico → **No rechazar H₀**.
    

> [!tip] Para recordar
> 
> - **F grande:** el modelo explica una variación importante respecto del error.
>     
> - **F pequeño:** no hay evidencia suficiente de que el modelo sea significativo.
>     
> 
> En Regresión Lineal Simple, la prueba F es equivalente a la prueba t bilateral de la pendiente: **F = t²**.