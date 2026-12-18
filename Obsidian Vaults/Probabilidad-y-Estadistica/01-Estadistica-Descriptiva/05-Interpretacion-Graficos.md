---
tags:
  - probabilidad_estadistica
  - tipo/concepto
  - materia/probabilidad
  - unidad/1
date: 2026-08-12
status: activo
tipo: concepto
aliases:
  - "Interpretación de Gráficos"
  - "Diagnósticos Gráficos"
---

# Interpretación de Gráficos

> [!info] Fuentes
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=18|Walpole p.18-22]] — Sección 1.6: Modelado estadístico y diagnósticos gráficos
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=27|Walpole p.22-26]] — Inspección científica
> - [[90-Recursos-Generales/Walpole-Referencias|Referencias Walpole]]
> - Clase IUA: INTERPRETACION_DE_GRAFICOS_Y_MEDIDAS.pdf

---

## Simetría y Sesgo

### Identificación Visual

```
       SIMÉTRRICA              SESGO DERECHA          SESGO IZQUIERDA
           ▄▄█▄▄                   ▄▄▄█                     █▄▄▄
          ▄█████▄                 ▄█████                   █████▄
         ▄███████▄               ▄███████                 ███████▄
        ▄█████████▄             ▄█████████               █████████▄
```

### Relación con Medidas

| Forma | Media | Mediana | Moda | Coef. Asimetría |
|-------|-------|---------|------|-----------------|
| **Simétrica** | = Mediana | = Media | Centro | ≈ 0 |
| **Sesgo derecha** | > Mediana | < Media | Izquierda | > 0 |
| **Sesgo izquierda** | < Mediana | > Media | Derecha | < 0 |

---

## Detección de Normalidad

> [!tip] Indicios de Distribución Normal
> 1. **Histograma:** forma de campana (unimodal, simétrico)
> 2. **Box-plot:** mediana centrada, bigotes simétricos
> 3. **Medidas:** Media ≈ Mediana ≈ Moda
> 4. **Regla empírica:** 68-95-99.7

### Regla Empírica (Normal)

```
         34.1%  34.1%
       ┌──────┬──────┐
       │      │      │
  13.6%│      │      │13.6%
┌──────┤      │      ├──────┐
│      │      │      │      │
│ 2.1% │      │      │      │ 2.1%
├──────┼──────┼──────┼──────┤
μ-3σ  μ-2σ    μ    μ+2σ  μ+3σ
```

| Rango | Porcentaje |
|-------|------------|
| μ ± 1σ | 68.2% |
| μ ± 2σ | 95.4% |
| μ ± 3σ | 99.7% |

---

## Box-Plot (Diagrama de Caja)

```
         Bigote inferior          Bigote superior
              │                        │
              ▼                        ▼
    ──────────┼────────────────────────┼──────────
              │      ┌────────┐       │
              │      │████████│       │
              │      │█ Q2 █│       │
              │      └────────┘       │
             Q1     Mediana           Q3

    Q1 = Percentil 25
    Q2 = Mediana (Percentil 50)
    Q3 = Percentil 75
    IQR = Q3 - Q1 (Rango intercuartílico)
```

### Valores Atípicos (Outliers)
- **Inferiores:** < Q1 - 1.5 × IQR
- **Superiores:** > Q3 + 1.5 × IQR

---

## Ejemplo: Empresa La Logística

| Categoría | Frecuencia | Análisis |
|-----------|------------|----------|
| Llegada tarde | 15 (37.5%) | **Problema principal** → Pareto |
| Modales | 12 (30%) | Segundo problema |
| Fluidez | 5 (12.5%) | Tercero |
| Otros | 3 (7.5%) | Menor prioridad |
| Humedad | 2 (5%) | Mínimo impacto |

> [!note] Conclusión
> El gráfico de Pareto permite priorizar: **Llegada tarde** y **Modales** representan el 67.5% de los reclamos.

---

## Enlaces Relacionados

- [[01-Estadistica-Descriptiva/03-Graficos]] - Tipos de gráficos
- [[01-Estadistica-Descriptiva/04-Medidas-Resumen]] - Medidas resumen
- [[00-MOC-Probabilidad-y-Estadistica]] - Volver al MOC