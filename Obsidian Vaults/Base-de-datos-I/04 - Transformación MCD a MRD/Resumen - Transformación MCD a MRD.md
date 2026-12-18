---
tags:
  - bases_de_datos/transformacion
  - tipo/resumen
concepto_clave: "Resumen de transformación MCD a MRD"
tipo: concepto
dependencias: ["[[Reglas de Transformación]]", "[[Transformación de Entidades]]"]
aplicaciones: []
referencia_bibliografica_especifica: "IUA Slide 04"
dificultad: media
estado: pendiente
---

# Transformación MCD a MRD

## Resumen

La transformación del Modelo Conceptual (MCD) a Relacional (MRD) sigue reglas específicas para cada constructo del ER.

### Reglas Generales

| Constructo ER | Transformación MRD |
|---------------|-------------------|
| Entidad | → Relación (tabla) |
| Relación 1:1 | → Clave foránea en cualquiera de los dos lados |
| Relación 1:N | → Clave foránea en el lado N |
| Relación M:N | → Nueva relación intermedia |
| Relaciones n-arias | → Nueva relación con clave compuesta |
| Entidad débile | → Incluir clave de entidad fuerte |
| Generalización | → Relación por superclase + relaciones por subclase |

---

## Tips y Puntos Clave

- La clave foránea siempre va en el lado que tiene la dependencia
- Las relaciones M:N siempre generan una nueva tabla
- Las generalizaciones pueden implementarse de varias formas

### Fuentes
- [FUOC: Capítulo 2 - Introducción al diseño de bases de datos](../09%20-%20Referencias/2-Introduccion_al_disenyo_de_bases_de_datos.pdf)
- [IUA: Slide 04 - Pasaje MCD a MRD - Ing. Garcia Mattio](../09%20-%20Referencias/Slide%2004-Pasaje%20MCD%20a%20MRD.pdf)

---

## 📝 Notas de Clase
> Espacio para agregar lo que diga el profe en clase.
