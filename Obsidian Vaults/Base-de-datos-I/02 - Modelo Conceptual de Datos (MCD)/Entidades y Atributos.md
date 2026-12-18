---
tags:
  - bases_de_datos/modelo_conceptual
concepto_clave: "Entidades y atributos"
tipo: concepto
dependencias: []
aplicaciones: []
referencia_bibliografica_especifica: "FUOC Capítulo 2, pp. 21-40"
dificultad: media
estado: pendiente
---

# Entidades y Atributos

## Resumen

### Entidad
Objeto distinguible del mundo real (empleado, préstamo, producto).

### Atributo
Propiedades de las entidades (monto, fecha, tasa de interés).

### Notación

```
┌──────────────────┐
│     EMPLEADO     │  ← Entidad (rectángulo, MAYÚSCULAS)
├──────────────────┤
│  ___________     │  ← Clave primaria (subrayada)
│  nombre          │  ← Atributo (minúsculas)
│  apellido        │
│  sueldo          │
└──────────────────┘
```

### Tipos de Atributos

| Tipo | Descripción | Ejemplo |
|------|-------------|---------|
| **Simple** | No se puede dividir | nombre |
| **Compuesto** | Se puede dividir | nombre_completo → nombre + apellido |
| **Derivado** | Se calcula a partir de otros | edad (a partir de fecha_nacimiento) |
| **Multivalorado** | Puede tener múltiples valores | teléfonos |

### Claves

- **Clave de entidad**: conjunto de atributos que identifican únicamente cada entidad
- **Clave candidata**: puede ser clave primaria
- **Clave primaria**: la elegida (subrayada en el diagrama)
- **Clave alternativa**: candidatas no elegidas

---

## Tips y Puntos Clave

- Los atributos deben ser **atómicos** (NO: prod12-zona3)
- La clave primaria es **obligatoria** en cada entidad
- Una entidad puede tener múltiples claves candidatas

### Fuentes
- [FUOC: Capítulo 2 - Introducción al diseño de bases de datos](../09%20-%20Referencias/2-Introduccion_al_disenyo_de_bases_de_datos.pdf)
- [IUA: Slide 02 - Modelo Conceptual de Datos - Ing. Garcia Mattio](../09%20-%20Referencias/Slide%2002-Modelo%20Conceptual%20de%20Datos.pdf)

---

## 📝 Notas de Clase
> Espacio para agregar lo que diga el profe en clase.
