---
tags:
  - bases_de_datos/modelo_conceptual
concepto_clave: "Entidades débiles"
tipo: concepto
dependencias: ["[[Entidades y Atributos]]"]
aplicaciones: []
referencia_bibliografica_especifica: "FUOC Capítulo 2, pp. 21-40"
dificultad: media
estado: pendiente
---

# Entidades Débiles

## Resumen

Una **entidad débil** es aquella cuyos atributos no la identifican completamente; debe participar en una relación para ser identificada.

### Características

- Sus atributos no forman una clave primaria completa
- Debe estar en una relación **1:N binaria**, en el lado **N**
- Hereda parte de su identidad de la entidad fuerte

### Ejemplo

```
┌──────────┐         ┌──────────┐
│ EDIFICIO │─── CONTIENE ───│ DESPACHO │
└──────────┘         └──────────┘
  (fuerte)              (débil)
```

**DESPACHO** es débil porque no se identifica solo por su número, necesita el nombre del edificio.

### Transformación a MRD

```sql
EDIFICIO(nombre, dirección)
DESPACHO(nombre_edificio, número, superficie)
-- FK: nombre_edificio → EDIFICIO(nombre)
```

---

## Tips y Puntos Clave

- Las entidades débiles siempre dependen de una entidad fuerte
- En el diagrama, se representan con un rectángulo de doble borde
- La clave primaria de la entidad débil incluye la clave de la fuerte

### Fuentes
- [FUOC: Capítulo 2 - Introducción al diseño de bases de datos](../09%20-%20Referencias/2-Introduccion_al_disenyo_de_bases_de_datos.pdf)
- [IUA: Slide 02 - Modelo Conceptual de Datos - Ing. Garcia Mattio](../09%20-%20Referencias/Slide%2002-Modelo%20Conceptual%20de%20Datos.pdf)

---

## 📝 Notas de Clase
> Espacio para agregar lo que diga el profe en clase.
