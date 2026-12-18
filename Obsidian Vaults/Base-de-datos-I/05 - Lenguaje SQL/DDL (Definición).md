---
tags:
  - bases_de_datos/sql
concepto_clave: "DDL - Definición de datos"
tipo: concepto
dependencias: ["[[Resumen - SQL]]"]
aplicaciones: []
referencia_bibliografica_especifica: "FUOC Capítulo 4, pp. 61-80"
dificultad: baja
estado: pendiente
---

# DDL (Definición de Datos)

## Resumen

Las sentencias **DDL** permiten crear y modificar la estructura de la base de datos.

### CREATE TABLE

```sql
CREATE TABLE empleados (
    DNI INT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    apellido VARCHAR(50) NOT NULL,
    sueldo DECIMAL(10,2),
    departamento INT,
    FOREIGN KEY (departamento) REFERENCES departamentos(id)
);
```

### Tipos de Datos Comunes

| Tipo | Descripción |
|------|-------------|
| `INT` | Número entero |
| `VARCHAR(n)` | Cadena de longitud variable |
| `CHAR(n)` | Cadena de longitud fija |
| `DECIMAL(p,s)` | Número decimal |
| `DATE` | Fecha |
| `TEXT` | Texto largo |

### Restricciones

| Restricción | Descripción |
|-------------|-------------|
| `NOT NULL` | No permite valores NULL |
| `UNIQUE` | Valores únicos |
| `PRIMARY KEY` | Clave primaria (NOT NULL + UNIQUE) |
| `FOREIGN KEY` | Clave foránea |
| `CHECK` | Condición personalizada |
| `DEFAULT` | Valor por defecto |

### ALTER TABLE

```sql
-- Agregar columna
ALTER TABLE empleados ADD email VARCHAR(100);

-- Modificar columna
ALTER TABLE empleados MODIFY sueldo DECIMAL(12,2);

-- Eliminar columna
ALTER TABLE empleados DROP COLUMN email;
```

### DROP TABLE

```sql
DROP TABLE empleados;  -- Elimina la tabla
```

### CREATE VIEW

```sql
CREATE VIEW vista_empleados AS
SELECT nombre, apellido, sueldo
FROM empleados
WHERE sueldo > 50000;
```

---

## Tips y Puntos Clave

- Siempre define una **PRIMARY KEY** en cada tabla
- Usa **FOREIGN KEY** para mantener la integridad referencial
- **VARCHAR** es más flexible que **CHAR**

### Fuentes
- [FUOC: Capítulo 4 - Bases de datos en MySQL](../09%20-%20Referencias/Bases_de_datos_en_mySQL.pdf)
- [IUA: Slide 05 - El Lenguaje SQL - Ing. Garcia Mattio](../09%20-%20Referencias/Slide%2005-El%20Lenguaje%20SQL.pdf)

---

## 📝 Notas de Clase
> Espacio para agregar lo que diga el profe en clase.
