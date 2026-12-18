---
concepto_clave: "Sistemas de Medida"
tipo: concepto
tema: "fisica_i/introduccion"
subtema: "sistemas_de_medida"
libro:
  autor: "Serway"
  edicion: "7ed"
  volumen: 1
  paginas: "3-8"
guias_iua:
  - "LA MEDICIÓN Y LOS SISTEMAS DE MEDIDAS - MAGNITUDES ESCALARES Y VECTORIALES"
dependencias:
  - "[[01-Medicion-y-Unidades]]"
aplicaciones:
  - "[[02-Cinematica/01-MRU-y-MRUV]]"
dificultad: baja
estado: pendiente
tags:
  - fisica_i
  - fisica_i/introduccion
  - fisica_i/unidades
  - fisica_i/sistemas_medida
aliases:
  - "Sistema Internacional"
  - "Sistema CGS"
  - "Sistema MKS"
  - "Sistema English"
---

# Sistemas de Medida

> [!tip] Concepto Central
> Existen varios sistemas de unidades históricos y en uso. El **Sistema Internacional (SI)** es el estándar científico y de ingeniería en la mayoría de los países.

---

## Sistemas de Unidades Principales

| Sistema | Longitud | Masa | Tiempo | Uso Principal |
|---------|----------|------|--------|---------------|
| **SI (MKS)** | metro (m) | kilogramo (kg) | segundo (s) | Ciencia, ingeniería internacional |
| **CGS (Gauss)** | centímetro (cm) | gramo (g) | segundo (s) | Física teórica, electromagnetismo |
| **MKS** | metro (m) | kilogramo (kg) | segundo (s) | Base del SI |
| **FPS (British)** | pie (ft) | slug | segundo (s) | Ingeniería en EE.UU. (histórico) |
| **English (British)** | pie (ft) | lbm (libra-masa) | segundo (s) | Uso cotidiano en EE.UU. |

> [!note] El Sistema Internacional
> El SI es el sistema de unidades del Sistema Métrico Decimal, adoptado internacionalmente. Utiliza prefijos decimales para expresar múltiplos y submúltiplos de las unidades base.

---

## Conversión entre Sistemas

### Factores de Conversión Frecuentes

| De | A | Factor |
|----|---|--------|
| 1 pulgada | cm | 2.54 |
| 1 pie | m | 0.3048 |
| 1 yarda | m | 0.9144 |
| 1 milla | km | 1.609 |
| 1 lb (fuerza) | N | 4.448 |
| 1 slug | kg | 14.59 |
| 1 atm | Pa | 1.013 × 10⁵ |
| 1 caloría | J | 4.186 |

### Ejemplo de Conversión

Convertir 55 millas/hora a m/s:

$$55 \, \frac{\text{mi}}{\text{h}} \times \frac{1.609 \, \text{km}}{1 \, \text{mi}} \times \frac{1000 \, \text{m}}{1 \, \text{km}} \times \frac{1 \, \text{h}}{3600 \, \text{s}} = 24.6 \, \text{m/s}$$

---

## Unidades Derivadas del SI

| Magnitud | Unidad SI | Expresión en unidades base | Símbolo |
|----------|-----------|---------------------------|---------|
| Fuerza | newton | kg·m/s² | N |
| Energía | julio | kg·m²/s² | J |
| Potencia | vatio | kg·m²/s³ | W |
| Presión | pascal | kg/(m·s²) | Pa |
| Frecuencia | hertz | 1/s | Hz |
| Carga eléctrica | coulomb | A·s | C |
| Voltaje | volt | kg·m²/(A·s³) | V |
| Resistencia | ohm | kg·m²/(A²·s³) | Ω |

---

## El Factor de Conversión como "1"

La clave para convertir unidades es que un factor de conversión equivale a 1:

$$1 \, \text{km} = 1000 \, \text{m} \implies \frac{1 \, \text{km}}{1000 \, \text{m}} = 1$$

Por lo tanto, multiplicar por este factor **no cambia** el valor físico, solo la representación.

```
  Valor original  ×  Factor de conversión  =  Valor convertido
       ↓                    ↓                       ↓
  72 km/h    ×    (1000 m / 1 km)    ×   (1 h / 3600 s)   =   20 m/s
```

---

## Prefijos del SI (Repaso)

| Prefijo | Factor | Símbolo |
|---------|--------|---------|
| tera | $10^{12}$ | T |
| giga | $10^9$ | G |
| mega | $10^6$ | M |
| kilo | $10^3$ | k |
| **base** | $10^0$ | — |
| mili | $10^{-3}$ | m |
| micro | $10^{-6}$ | $\mu$ |
| nano | $10^{-9}$ | n |
| pico | $10^{-12}$ | p |

---

## Diagrama: Relación entre Sistemas

```mermaid
graph LR
    A["Sistema Métrico Decimal"] --> B["Sistema CGS"]
    A --> C["Sistema MKS"]
    C --> D["Sistema Internacional (SI)"]
    
    E["Sistema Imperial"] --> F["FPS"]
    E --> G["English Units"]
    
    D -.->|"estándar global"| H["Ciencia e Ingeniería"]
    F -.->|"uso histórico/EE.UU."| I["IngenieríaAmericana"]
```

---

## Errores Comunes al Usar Sistemas de Unidades

> [!warning] Alertas
> 1. **Confundir masa y peso:** La libra (lb) puede ser unidad de masa (lbm) o de fuerza (lbf). En el SI, la masa es el kg y la fuerza es el N.
> 2. **Usar prefijos incorrectos:** "kilo" es $10^3$, no $10^6$. "Mili" es $10^{-3}$, no $10^{-6}$.
> 3. **No verificar dimensionalmente:** Si las unidades no cancelan correctamente, hay un error en la conversión.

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

- [[01-Medicion-y-Unidades]] — Fundamentos de medición
- [[02-Magnitudes-Escalares-y-Vectoriales]] — Vectores y operaciones
- [[01-Programa-Analitico]] — Programa de la materia
