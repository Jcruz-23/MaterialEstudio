---
tags:
  - bases_de_datos/sql
concepto_clave: "DML - Manipulación de datos"
tipo: concepto
dependencias: ["[[Resumen - SQL]]"]
aplicaciones: []
referencia_bibliografica_especifica: "FUOC Capítulo 4, pp. 61-80"
dificultad: baja
estado: pendiente
---

# DML (Manipulación de Datos)

## Resumen

Las sentencias **DML** permiten insertar, actualizar y eliminar datos.

### INSERT INTO

```sql
-- Insertar una fila
INSERT INTO empleados (DNI, nombre, apellido, sueldo)
VALUES (12345678, 'Juan', 'Pérez', 50000);

-- Insertar múltiples filas
INSERT INTO empleados (DNI, nombre, apellido, sueldo)
VALUES
    (11111111, 'María', 'López', 60000),
    (22222222, 'Carlos', 'García', 55000);
```

### UPDATE

```sql
-- Actualizar una fila
UPDATE empleados
SET sueldo = 55000
WHERE DNI = 12345678;

-- Actualizar múltiples filas
UPDATE empleados
SET sueldo = sueldo * 1.10  -- Aumento del 10%
WHERE departamento = 1;
```

### DELETE

```sql
-- Eliminar una fila
DELETE FROM empleados
WHERE DNI = 12345678;

-- Eliminar todas las filas
DELETE FROM empleados;
```

---

## Tips y Puntos Clave

- **Siempre usa WHERE** en UPDATE y DELETE para evitar cambios masivos
- Si no hay WHERE, se aplican todos los registros
- Usa **TRANSACTION** antes de cambios importantes para poder deshacer

### Fuentes
- [FUOC: Capítulo 4 - Bases de datos en MySQL](../09%20-%20Referencias/Bases_de_datos_en_mySQL.pdf)
- [IUA: Slide 05 - El Lenguaje SQL - Ing. Garcia Mattio](../09%20-%20Referencias/Slide%2005-El%20Lenguaje%20SQL.pdf)

---

## 📝 Notas de Clase
> Espacio para agregar lo que diga el profe en clase.
