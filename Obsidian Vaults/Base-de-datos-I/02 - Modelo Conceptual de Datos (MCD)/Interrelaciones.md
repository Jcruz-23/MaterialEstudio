---
tags:
  - bases_de_datos/modelo_conceptual
concepto_clave: "Interrelaciones"
tipo: concepto
dependencias: ["[[Entidades y Atributos]]"]
aplicaciones: []
referencia_bibliografica_especifica: "FUOC Capítulo 2, pp. 21-40"
dificultad: media
estado: pendiente
---

# Interrelaciones

## Resumen

Las **interrelaciones** (o relaciones) conectan entidades entre sí.

### Notación

```
┌──────────┐         ┌──────────┐
│ESTUDIANTE│─── EVALUACIÓN ───│ASIGNATURA│
└──────────┘    (nota)    └──────────┘
```

- **Rombo**: nombre de la interrelación (MAYÚSCULAS)
- Las interrelaciones pueden tener sus propios atributos

### Grado de las Relaciones

| Tipo | Descripción | Ejemplo |
|------|-------------|---------|
| **Binaria** | Asocia 2 entidades | ESTUDIANTE - ASIGNATURA |
| **N-aria** | Asocia más de 2 entidades | Proveedor - Producto - Tienda |
| **Recursiva** | Asocia instancias de la misma entidad | EMPLEADO - JEFE |

### Ejemplo de Relación con Atributo

```
ESTUDIANTE ──── EVALUACIÓN ──── ASIGNATURA
                    │
                  nota  ← Atributo de la relación
```

---

## Tips y Puntos Clave

- Las interrelaciones pueden tener atributos propios
- El grado indica cuántas entidades participan
- Las relaciones recursivas son útiles para jerarquías

### Fuentes
- [FUOC: Capítulo 2 - Introducción al diseño de bases de datos](../09%20-%20Referencias/2-Introduccion_al_disenyo_de_bases_de_datos.pdf)
- [IUA: Slide 02 - Modelo Conceptual de Datos - Ing. Garcia Mattio](../09%20-%20Referencias/Slide%2002-Modelo%20Conceptual%20de%20Datos.pdf)

---

## 📝 Notas de Clase
> Espacio para agregar lo que diga el profe en clase.
