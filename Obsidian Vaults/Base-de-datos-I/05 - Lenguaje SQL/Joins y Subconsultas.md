---
tags:
  - bases_de_datos/sql
concepto_clave: "Joins y subconsultas"
tipo: concepto
dependencias: ["[[Consultas y Funciones de Agregación]]"]
aplicaciones: []
referencia_bibliografica_especifica: "FUOC Capítulo 4, pp. 61-80"
dificultad: alta
estado: pendiente
---

# Joins y Subconsultas

## Resumen

### Tipos de JOIN

| JOIN | Descripción |
|------|-------------|
| `INNER JOIN` | Solo filas que coinciden en ambas tablas |
| `LEFT JOIN` | Todas las filas de la izquierda + coincidencias |
| `RIGHT JOIN` | Todas las filas de la derecha + coincidencias |
| `FULL JOIN` | Todas las filas de ambas tablas |

### Ejemplos

```sql
-- INNER JOIN
SELECT e.nombre, e.apellido, d.nombre AS departamento
FROM empleados e
INNER JOIN departamentos d ON e.departamento = d.id;

-- LEFT JOIN
SELECT e.nombre, d.nombre AS departamento
FROM empleados e
LEFT JOIN departamentos d ON e.departamento = d.id;

-- JOIN múltiples tablas
SELECT e.nombre, d.nombre, p.nombre
FROM empleados e
INNER JOIN departamentos d ON e.departamento = d.id
INNER JOIN proyectos p ON e.proyecto = p.id;
```

### Subconsultas

```sql
-- Subconsulta en WHERE
SELECT nombre, sueldo
FROM empleados
WHERE sueldo > (SELECT AVG(sueldo) FROM empleados);

-- Subconsulta en FROM
SELECT d.nombre, prom.sueldo_promedio
FROM departamentos d
INNER JOIN (
    SELECT departamento, AVG(sueldo) AS sueldo_promedio
    FROM empleados
    GROUP BY departamento
) prom ON d.id = prom.departamento;

-- Subconsulta con IN
SELECT nombre
FROM empleados
WHERE departamento IN (
    SELECT id FROM departamentos WHERE ubicacion = 'Buenos Aires'
);
```

---

## Tips y Puntos Clave

- **INNER JOIN** es el más usado para combinar tablas
- Usa **alias** (e, d) para simplificar consultas
- Las subconsultas pueden ser lentas; considera usar JOINs

### Fuentes
- [FUOC: Capítulo 4 - Bases de datos en MySQL](../09%20-%20Referencias/Bases_de_datos_en_mySQL.pdf)
- [IUA: Slide 05 - El Lenguaje SQL - Ing. Garcia Mattio](../09%20-%20Referencias/Slide%2005-El%20Lenguaje%20SQL.pdf)

---

## 📝 Notas de Clase
> Espacio para agregar lo que diga el profe en clase.
