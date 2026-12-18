---
concepto_clave: "Medición y Unidades"
tipo: concepto
tema: "fisica_i/introduccion"
subtema: "medicion"
libro:
  autor: "Serway"
  edicion: "7ed"
  volumen: 1
  paginas: "3-20"
guias_iua:
  - "LA MEDICIÓN Y LOS SISTEMAS DE MEDIDAS - MAGNITUDES ESCALARES Y VECTORIALES"
dependencias: []
aplicaciones:
  - "[[02-Magnitudes-Escalares-y-Vectoriales]]"
  - "[[03-Sistemas-de-Medida]]"
dificultad: baja
estado: pendiente
tags:
  - fisica_i
  - fisica_i/introduccion
  - fisica_i/medicion
  - fisica_i/unidades
aliases:
  - "Unidades"
  - "Sistema Internacional"
  - "Prefijos SI"
---

# Medición y Unidades

> [!tip] Concepto Central
> La física es una ciencia experimental: **sin medición no hay física**. Toda medición es aproximada y depende de la precisión del instrumento utilizado.

---

## Definiciones Fundamentales

- **Magnitud física:** Propiedad de un cuerpo o fenómeno que puede ser medida (masa, longitud, tiempo, etc.)
- **Medición:** Proceso de comparar una magnitud física con una unidad de medida convencional.
- **Unidad de medida:** Magnitud física arbitraria que se toma como referencia para comparar.
- **Escala de medición:** Conjunto de unidades relacionadas entre sí para medir diferentes magnitudes.
- **Valor de una magnitud:** Resultado de una medición, compuesto por un **número** y una **unidad**.

---

## Sistema Internacional de Unidades (SI)

El SI establece **7 unidades base** a partir de las cuales se derivan todas las demás:

| Magnitud | Símbolo | Unidad | Símbolo |
|----------|---------|--------|---------|
| Longitud | $L$ | metro | m |
| Masa | $M$ | kilogramo | kg |
| Tiempo | $T$ | segundo | s |
| Corriente eléctrica | $I$ | ampere | A |
| Temperatura | $\theta$ | kelvin | K |
| Cantidad de sustancia | $n$ | mol | mol |
| Intensidad luminosa | $I_v$ | candela | cd |

> [!note] Unidades Derivadas
> Las unidades derivadas se forman a partir de las unidades base mediante multiplicación y división.
> Ejemplos: Newton (N = kg·m/s²), Julio (J = N·m = kg·m²/s²), Watt (W = J/s = kg·m²/s³)

---

## Prefijos del SI

Los prefijos permiten expresar cantidades muy grandes o muy pequeñas sin usar notación científica:

| Prefijo | Símbolo | Factor | Ejemplo |
|---------|---------|--------|---------|
| tera | T | $10^{12}$ | 1 TB = $10^{12}$ bytes |
| giga | G | $10^{9}$ | 1 GHz = $10^9$ Hz |
| mega | M | $10^{6}$ | 1 MW = $10^6$ W |
| kilo | k | $10^{3}$ | 1 km = $10^3$ m |
| hecto | h | $10^{2}$ | — |
| deca | da | $10^{1}$ | — |
| **base** | — | $10^{0}$ | 1 m |
| deci | d | $10^{-1}$ | 1 dm = 0.1 m |
| centi | c | $10^{-2}$ | 1 cm = 0.01 m |
| mili | m | $10^{-3}$ | 1 mm = $10^{-3}$ m |
| micro | $\mu$ | $10^{-6}$ | 1 $\mu$m = $10^{-6}$ m |
| nano | n | $10^{-9}$ | 1 nm = $10^{-9}$ m |
| pico | p | $10^{-12}$ | 1 pm = $10^{-12}$ m |

---

## Notación Científica

Cualquier número real puede expresarse como:

$$a \times 10^n$$

donde $1 \leq |a| < 10$ y $n$ es un entero.

**Ejemplo:** La velocidad de la luz $c = 299\,792\,458$ m/s se escribe como $3.00 \times 10^8$ m/s.

---

## Conversión de Unidades

Para convertir entre unidades, se multiplica por **factores de conversión** equivalentes a 1.

### Método del Factor de Conversión

```
valor en unidad nueva = valor en unidad original × (factor de conversión)
```

**Ejemplo:** Convertir 72 km/h a m/s

$$72 \, \frac{\text{km}}{\text{h}} \times \frac{1000 \, \text{m}}{1 \, \text{km}} \times \frac{1 \, \text{h}}{3600 \, \text{s}} = 20 \, \text{m/s}$$

> [!warning] Errores Comunes
> - Confundir **masa** (kg) con **peso** (N). El peso es una fuerza: $W = mg$.
> - Olvidar que el kilogramo es la unidad base, no el gramo.
> - No verificar que las unidades cancelen correctamente en una conversión.

---

## Precisión y Significantos

- **Cifras significativas:** Todas las cifras de un número medido que son confiables, incluyendo una cifra estimada.
- **Regla de operaciones:**
  - Multiplicación/División: el resultado tiene tantas cifras significativas como el dato con menos cifras significativas.
  - Suma/Resta: el resultado tiene la misma cantidad de decimales que el dato con menos decimales.

---

## Diagrama: Estructura del Sistema de Unidades

```mermaid
graph TD
    A["Sistema Internacional (SI)"] --> B["Unidades Base (7)"]
    A --> C["Unidades Derivadas"]
    
    B --> B1["metro (m) — Longitud"]
    B --> B2["kilogramo (kg) — Masa"]
    B --> B3["segundo (s) — Tiempo"]
    B --> B4["ampere (A) — Corriente"]
    B --> B5["kelvin (K) — Temperatura"]
    B --> B6["mol — Sustancia"]
    B --> B7["candela (cd) — Luz"]
    
    C --> C1["newton (N = kg·m/s²)"]
    C --> C2["julio (J = N·m)"]
    C --> C3["watt (W = J/s)"]
    C --> C4["pascal (Pa = N/m²)"]
    C --> C5["hertz (Hz = 1/s)"]
```

---

## Referencias

### Libro: Serway 7ed Vol.1
- Capítulo 1: Movimiento a lo largo de una recta
- Sección 1.1: El sistema internacional de unidades
- Páginas: 3-8

### Guías IUA
- [[01-Introduccion/Recursos/LA MEDICIÓN Y LOS SISTEMAS DE MEDIDAS - MAGNITUDES ESCALARES Y VECTORIALES.pdf|Guía 1: Medición y Sistemas de Medida]]

---

## Enlaces Relacionados

- [[02-Magnitudes-Escalares-y-Vectoriales]] — Siguiente tema
- [[03-Sistemas-de-Medida]] — Sistemas alternativos
- [[01-Programa-Analitico]] — Programa de la materia
- [[08-Ejercicios/Guia-de-Ejercicios]] — Ejercicios de práctica
