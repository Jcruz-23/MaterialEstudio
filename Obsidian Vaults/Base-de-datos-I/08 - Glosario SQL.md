---
tags:
  - bases_de_datos/sql
  - tipo/referencia
concepto_clave: "Glosario SQL"
tipo: referencia
dependencias: []
aplicaciones: []
referencia_bibliografica_especifica: "FUOC Capítulo 4, pp. 61-80"
dificultad: baja
estado: pendiente
---

# Glosario SQL

## Resumen

Glosario de sentencias y funciones SQL más importantes.

---

## DDL (Definición de Datos)

| Sentencia | Descripción | Ejemplo |
|-----------|-------------|---------|
| `CREATE TABLE` | Crea una tabla | `CREATE TABLE emp (id INT PRIMARY KEY);` |
| `ALTER TABLE` | Modifica una tabla | `ALTER TABLE emp ADD email VARCHAR(100);` |
| `DROP TABLE` | Elimina una tabla | `DROP TABLE emp;` |
| `CREATE VIEW` | Crea una vista | `CREATE VIEW vista AS SELECT * FROM emp;` |
| `CREATE INDEX` | Crea un índice | `CREATE INDEX idx ON emp(nombre);` |

---

## DML (Manipulación de Datos)

| Sentencia     | Descripción     | Ejemplo                                       |
| ------------- | --------------- | --------------------------------------------- |
| `INSERT INTO` | Inserta datos   | `INSERT INTO emp VALUES (1, 'Juan');`         |
| `UPDATE`      | Actualiza datos | `UPDATE emp SET nombre = 'Ana' WHERE id = 1;` |
| `DELETE`      | Elimina datos   | `DELETE FROM emp WHERE id = 1;`               |

---

## Consultas (SELECT)

| Cláusula     | Descripción          | Ejemplo                                |
| ------------ | -------------------- | -------------------------------------- |
| `SELECT`     | Selecciona columnas  | `SELECT nombre, apellido FROM emp;`    |
| `FROM`       | Tabla origen         | `FROM empleados`                       |
| `WHERE`      | Filtro               | `WHERE sueldo > 50000`                 |
| `AND` / `OR` | Combinar condiciones | `WHERE dept = 1 AND sueldo > 50000`    |
| `IN`         | Lista de valores     | `WHERE dept IN (1, 2, 3)`              |
| `BETWEEN`    | Rango                | `WHERE sueldo BETWEEN 40000 AND 60000` |
| `LIKE`       | Patrón               | `WHERE nombre LIKE 'J%'`               |
| `IS NULL`    | Es NULL              | `WHERE email IS NULL`                  |
| `ORDER BY`   | Ordenar              | `ORDER BY apellido ASC`                |
| `GROUP BY`   | Agrupar              | `GROUP BY departamento`                |
| `HAVING`     | Filtrar grupos       | `HAVING AVG(sueldo) > 50000`           |
| `LIMIT`      | Limitar resultados   | `LIMIT 10`                             |
| `DISTINCT`   | Valores únicos       | `SELECT DISTINCT dept FROM emp;`       |

---

## Funciones de Agregación

| Función      | Descripción    | Ejemplo                         |
| ------------ | -------------- | ------------------------------- |
| `COUNT(*)`   | Cuenta filas   | `SELECT COUNT(*) FROM emp;`     |
| `COUNT(col)` | Cuenta no NULL | `SELECT COUNT(email) FROM emp;` |
| `SUM(col)`   | Suma           | `SELECT SUM(sueldo) FROM emp;`  |
| `AVG(col)`   | Promedio       | `SELECT AVG(sueldo) FROM emp;`  |
| `MIN(col)`   | Mínimo         | `SELECT MIN(sueldo) FROM emp;`  |
| `MAX(col)`   | Máximo         | `SELECT MAX(sueldo) FROM emp;`  |

---

## JOINs

| Tipo         | Descripción         | Sintaxis                        |
| ------------ | ------------------- | ------------------------------- |
| `INNER JOIN` | Solo coincidencias  | `A INNER JOIN B ON A.id = B.id` |
| `LEFT JOIN`  | Todas las de A      | `A LEFT JOIN B ON A.id = B.id`  |
| `RIGHT JOIN` | Todas las de B      | `A RIGHT JOIN B ON A.id = B.id` |
| `FULL JOIN`  | Todas               | `A FULL JOIN B ON A.id = B.id`  |
| `CROSS JOIN` | Producto cartesiano | `A CROSS JOIN B`                |

---

## Transacciones

| Sentencia | Descripción |
|-----------|-------------|
| `START TRANSACTION` | Inicia transacción |
| `COMMIT` | Confirma cambios |
| `ROLLBACK` | Deshace cambios |
| `SAVEPOINT nombre` | Punto de guardado |
| `ROLLBACK TO SAVEPOINT nombre` | Retrocede a punto |

---

## Seguridad (DCL)

| Sentencia | Descripción | Ejemplo |
|-----------|-------------|---------|
| `GRANT` | Concede permisos | `GRANT SELECT ON emp TO user1;` |
| `REVOKE` | Revoca permisos | `REVOKE INSERT ON emp FROM user1;` |
| `WITH GRANT OPTION` | Permite delegar | `GRANT SELECT ON emp TO user1 WITH GRANT OPTION;` |

---

## Tipos de Datos Comunes

| Tipo | Descripción |
|------|-------------|
| `INT` | Entero |
| `VARCHAR(n)` | Cadena variable |
| `CHAR(n)` | Cadena fija |
| `DECIMAL(p,s)` | Decimal |
| `DATE` | Fecha |
| `TEXT` | Texto largo |
| `BOOLEAN` | Verdadero/Falso |
| `TIMESTAMP` | Fecha y hora |

---

## Restricciones

| Restricción | Descripción |
|-------------|-------------|
| `PRIMARY KEY` | Clave primaria |
| `FOREIGN KEY` | Clave foránea |
| `NOT NULL` | No permite NULL |
| `UNIQUE` | Valores únicos |
| `CHECK` | Condición personalizada |
| `DEFAULT` | Valor por defecto |

---

## 📝 Notas de Clase
> Espacio para agregar funciones adicionales que mencione el profe.
