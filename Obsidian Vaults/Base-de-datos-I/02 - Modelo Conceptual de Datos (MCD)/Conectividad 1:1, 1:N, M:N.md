---
tags:
  - bases_de_datos/modelo_conceptual
concepto_clave: "Conectividad 1:1, 1:N, M:N"
tipo: concepto
dependencias: ["[[Interrelaciones]]"]
aplicaciones: []
referencia_bibliografica_especifica: "FUOC Capítulo 2, pp. 21-40"
dificultad: media
estado: pendiente
---

# Conectividad 1:1, 1:N, M:N

## Resumen

La **conectividad** indica cuántas instancias de una entidad se relacionan con cuántas de otra.

### Tipos de Conectividad

| Tipo | Descripción | Ejemplo |
|------|-------------|---------|
| **1:1** | Una entidad se relaciona con una sola de otra | DELEGACIÓN - CIUDAD |
| **1:N** | Una entidad se relaciona con muchas de otra | EMPLEADO - DESPACHO |
| **M:N** | Muchas entidades se relacionan con muchas | ESTUDIANTE - ASIGNATURA |

### Ejemplos

```
1:1
DELEGACIÓN ──── PERTENECE ──── CIUDAD
(1 delegación en 1 ciudad, 1 ciudad tiene 1 delegación)

1:N
EMPLEADO ──── OCUPA ──── DESPACHO
(1 empleado tiene 1 despacho, 1 despacho tiene muchos empleados)

M:N
ESTUDIANTE ──── CURSA ──── ASIGNATURA
(1 estudiante cursa muchas asignaturas, 1 asignatura tiene muchos estudiantes)
```

---

## Tips y Puntos Clave

- **1:1**: la clave foránea puede ir en cualquiera de los dos lados
- **1:N**: la clave foránea va en el lado N
- **M:N**: se crea una nueva tabla intermedia

### Fuentes
- [FUOC: Capítulo 2 - Introducción al diseño de bases de datos](../09%20-%20Referencias/2-Introduccion_al_disenyo_de_bases_de_datos.pdf)
- [IUA: Slide 02 - Modelo Conceptual de Datos - Ing. Garcia Mattio](../09%20-%20Referencias/Slide%2002-Modelo%20Conceptual%20de%20Datos.pdf)

---

## 📝 Notas de Clase
> Espacio para agregar lo que diga el profe en clase.
