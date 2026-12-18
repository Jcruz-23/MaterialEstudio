---
tags:
  - bases_de_datos/sql
concepto_clave: "Consultas y funciones de agregación"
tipo: concepto
dependencias: ["[[Resumen - SQL]]"]
aplicaciones: []
referencia_bibliografica_especifica: "FUOC Capítulo 4, pp. 61-80"
dificultad: media
estado: pendiente
---

# Consultas y Funciones de Agregación

## Resumen

### SELECT - Consultas Básicas

```sql
-- Seleccionar todas las columnas
SELECT * FROM empleados;

-- Seleccionar columnas específicas
SELECT nombre, apellido FROM empleados;

-- Con condición WHERE
SELECT * FROM empleados WHERE sueldo > 50000;

-- Ordenar resultados
SELECT * FROM empleados ORDER BY apellido ASC;

-- Eliminar duplicados
SELECT DISTINCT departamento FROM empleados;
```

### Operadores WHERE

| Operador | Descripción | Ejemplo |
|----------|-------------|---------|
| `=` | Igual | `WHERE sueldo = 50000` |
| `<>` o `!=` | Diferente | `WHERE sueldo != 50000` |
| `>` `<` `>=` `<=` | Comparación | `WHERE sueldo > 50000` |
| `BETWEEN` | Rango | `WHERE sueldo BETWEEN 40000 AND 60000` |
| `IN` | Lista de valores | `WHERE dept IN (1, 2, 3)` |
| `LIKE` | Patrón | `WHERE nombre LIKE 'J%'` |
| `IS NULL` | Es NULL | `WHERE email IS NULL` |

### Funciones de Agregación

| Función | Descripción |
|---------|-------------|
| `COUNT(*)` | Cuenta filas |
| `COUNT(columna)` | Cuenta valores no NULL |
| `SUM(columna)` | Suma valores |
| `AVG(columna)` | Promedio |
| `MIN(columna)` | Valor mínimo |
| `MAX(columna)` | Valor máximo |

```sql
-- Ejemplo
SELECT COUNT(*), AVG(sueldo), MAX(sueldo)
FROM empleados
WHERE departamento = 1;
```

### GROUP BY y HAVING

```sql
-- Agrupar por departamento
SELECT departamento, COUNT(*), AVG(sueldo)
FROM empleados
GROUP BY departamento;

-- Filtrar grupos (HAVING)
SELECT departamento, AVG(sueldo)
FROM empleados
GROUP BY departamento
HAVING AVG(sueldo) > 50000;
```

### UNION

```sql
-- Unir resultados de dos consultas
SELECT nombre FROM empleados
UNION
SELECT nombre FROM proveedores;
```

---

## Tips y Puntos Clave

- **WHERE** filtra filas antes de agrupar
- **HAVING** filtra grupos después de agrupar
- **ORDER BY** siempre va al final de la consulta

### Fuentes
- [FUOC: Capítulo 4 - Bases de datos en MySQL](../09%20-%20Referencias/Bases_de_datos_en_mySQL.pdf)
- [IUA: Slide 05 - El Lenguaje SQL - Ing. Garcia Mattio](../09%20-%20Referencias/Slide%2005-El%20Lenguaje%20SQL.pdf)

---

## 📝 Notas de Clase
> Espacio para agregar lo que diga el profe en clase.
