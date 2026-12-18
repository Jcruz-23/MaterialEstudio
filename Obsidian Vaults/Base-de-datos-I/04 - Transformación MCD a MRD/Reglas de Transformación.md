---
tags:
  - bases_de_datos/transformacion
concepto_clave: "Reglas de transformación MCD a MRD"
tipo: concepto
dependencias: []
aplicaciones: []
referencia_bibliografica_especifica: "IUA Slide 04"
dificultad: media
estado: pendiente
---

# Reglas de Transformación

## Resumen

### Reglas por Tipo de Relación

#### 1:1 (Uno a Uno)
```sql
-- Opción 1: FK en la primera relación
DELEGACION(nombre_del, ..., nombre_ciudad)
-- FK: nombre_ciudad → CIUDAD(nombre)

-- Opción 2: FK en la segunda relación
CIUDAD(nombre, ..., nombre_delegacion)
-- FK: nombre_delegacion → DELEGACION(nombre)
```

#### 1:N (Uno a Muchos)
```sql
-- FK siempre en el lado N
EMPLEADO(emp, ..., desp)
-- FK: desp → DESPACHOS(edificio)
```

#### M:N (Muchos a Muchos)
```sql
-- Nueva relación intermedia
EVALUACION(estudiante, asignatura, nota)
-- FK: estudiante → ESTUDIANTE(id)
-- FK: asignatura → ASIGNATURA(codigo)
```

---

## Tips y Puntos Clave

- En 1:1, la FK puede ir en cualquiera de los dos lados
- En 1:N, la FK SIEMPRE va en el lado N
- En M:N, SIEMPRE se crea una nueva tabla

### Fuentes
- [FUOC: Capítulo 2 - Introducción al diseño de bases de datos](../09%20-%20Referencias/2-Introduccion_al_disenyo_de_bases_de_datos.pdf)
- [IUA: Slide 04 - Pasaje MCD a MRD - Ing. Garcia Mattio](../09%20-%20Referencias/Slide%2004-Pasaje%20MCD%20a%20MRD.pdf)

---

## 📝 Notas de Clase
> Espacio para agregar lo que diga el profe en clase.
