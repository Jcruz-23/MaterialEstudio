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
  - "Gráficos Estadísticos"
  - "Tipos de Gráficos"
---

# Gráficos Estadísticos

> [!info] Fuentes
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=18|Walpole p.18-27 Sec.1.6 Diagnósticos gráficos]] — Sección 1.6: Modelado estadístico y diagnósticos gráficos
> - [[90-Recursos-Generales/Walpole-Referencias|Referencias Walpole]]
> - Clase IUA: INTERPRETACION_DE_GRAFICOS_Y_MEDIDAS.pdf

---

## Tipos de Gráficos

### Para Variables Cualitativas

| Gráfico | Uso | Características |
|---------|-----|-----------------|
| **Barras** | Comparar categorías | Barras separadas, altura = frecuencia |
| **Pareto** | Priorizar problemas | Ordenado de mayor a menor frecuencia — **regla del 80-20**: el 20% de las categorías explica el 80% del total |
| **Torta** | Proporciones | Porcentajes del total |

### Para Variables Cuantitativas

| Gráfico | Uso | Características |
|---------|-----|-----------------|
| **Histograma** | Distribución de datos | Barras contiguas, área = frecuencia |
| **Ojiva** | Frecuencia acumulada | Línea creciente |
| **Box-Plot** | Resumen y valores atípicos | Mediana, cuartiles, bigotes |

---

## Interpretación de Gráficos

### Simetría y Sesgo

```
Simétrica          Sesgo derecha       Sesgo izquierda
    ▄▄█▄▄              ▄▄▄█                █▄▄▄
   ▄█████▄            ▄█████              █████▄
  ▄███████▄          ▄███████            ███████▄
```

### Relación con Medidas

| Forma | Media vs Mediana | Asimetría |
|-------|------------------|-----------|
| Simétrica | Media ≈ Mediana | Coef ≈ 0 |
| Sesgo derecha | Media > Mediana | Coef > 0 |
| Sesgo izquierda | Media < Mediana | Coef < 0 |

---

## Indicios de Normalidad

> [!tip] ¿Los datos son normales?
> 1. Histograma con forma de campana
> 2. Box-plot simétrico
> 3. Media ≈ Mediana ≈ Moda
> 4. 68-95-99.7 de datos dentro de 1σ, 2σ, 3σ

---

## Ejemplo: Gráfico de Barras

```
Reclamos La Logística SA (n=40)

Llegada tarde  ████████████████  15
Modales        ████████████      12
Fluidez        █████              5
Otros          ███                3
Humedad        ██                 2
```

---

## Enlaces Relacionados

- [[01-Estadistica-Descriptiva/02-Tablas-de-Frecuencias]] - Datos para gráficos
- [[01-Estadistica-Descriptiva/04-Medidas-Resumen]] - Medidas resumen
- [[01-Estadistica-Descriptiva/05-Interpretacion-Graficos]] - Interpretación detallada
- [[00-MOC-Probabilidad-y-Estadistica]] - Volver al MOC