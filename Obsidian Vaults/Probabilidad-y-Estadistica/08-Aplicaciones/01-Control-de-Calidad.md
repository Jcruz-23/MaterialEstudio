---
tags:
  - probabilidad_estadistica
  - tipo/concepto
  - materia/probabilidad
  - unidad/8
date: 2026-08-12
status: activo
tipo: concepto
aliases:
  - "Control de Calidad"
  - "Gráficas de Control"
---

# Control de Calidad

> [!info] Fuentes
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=681|Walpole p.681-708]] — Cap. 17: Control estadístico de la calidad
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=695|Walpole p.695-700]] — Sección 17.4: Gráficas de control para variables
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=700|Walpole p.700-705]] — Sección 17.5: Gráficas de control para atributos
> - [[90-Recursos-Generales/Walpole-Referencias|Referencias Walpole]]
> - Clase IUA: Control de calidad.pdf

---

## Concepto

> [!definition] Control Estadístico de Calidad
> Uso de técnicas estadísticas para monitorear y controlar un proceso, asegurando que funcione a su máximo potencial.

---

## Tipos de Control

| Tipo | Descripción |
|------|-------------|
| **Variables** | Medidas numéricas (peso, longitud, etc.) |
| **Atributos** | Clasificación (conforme/no conforme) |

---

## Cartas de Control para Variables

### Carta X̄ (Media)

$$LC = \bar{\bar{X}} \pm A_2 \bar{R}$$

### Carta R (Rango)

$$LC = D_4 \bar{R}, \quad LC = D_3 \bar{R}$$

---

## Cartas de Control para Atributos

### Carta p (proporción)
$$LC = \bar{p} \pm 3\sqrt{\frac{\bar{p}(1-\bar{p})}{n}}$$

### Carta np (número de defectuosos)
$$LC = n\bar{p} \pm 3\sqrt{n\bar{p}(1-\bar{p})}$$

---

## Interpretación

> [!tip] Señales de proceso fuera de control
> 1. Punto fuera de los límites
> 2. 7 puntos consecutivos del mismo lado
> 3. Tendencia ascendente/descendente
> 4. Patrones cíclicos

---

## Enlaces Relacionados

- [[08-Aplicaciones/02-Cartas-de-Control]] - Cartas de control
- [[06-Pruebas-de-Hipotesis/01-Conceptos-y-Procedimiento]] - Conceptos
- [[00-MOC-Probabilidad-y-Estadistica]] - Volver al MOC