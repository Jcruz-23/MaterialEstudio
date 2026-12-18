---
tags:
  - bases_de_datos/transacciones
concepto_clave: "Niveles de aislamiento"
tipo: concepto
dependencias: ["[[Resumen - Transacciones]]", "[[Anomalias por Concurrencia]]"]
aplicaciones: []
referencia_bibliografica_especifica: "FUOC Capítulo 4, pp. 61-80"
dificultad: alta
estado: pendiente
---

# Niveles de Aislamiento

## Resumen

Los **niveles de aislamiento** determinan cómo las transacciones interactúan entre sí.

### Niveles de Mayor a Menor Restricción

| Nivel | Anomalías Prevenidas | Rendimiento |
|-------|---------------------|-------------|
| **SERIALIZABLE** | Todas | Bajo |
| **REPEATABLE READ** | Lectura sucia + Lectura irrepetible | Medio |
| **READ COMMITTED** | Solo lectura sucia | Alto |
| **READ UNCOMMITTED** | Ninguna | Más alto |

### Comandos MySQL

```sql
-- Ver nivel actual
SHOW VARIABLES LIKE 'transaction_isolation';

-- Cambiar nivel (para la sesión)
SET @@session.transaction_isolation = 'SERIALIZABLE';

-- Ver autocommit
SHOW VARIABLES LIKE 'autocommit';

-- Desactivar autocommit
SET autocommit=0;
```

### Ejemplos por Nivel

#### READ UNCOMMITTED
```sql
SET autocommit=0;
SET @@session.transaction_isolation = 'READ-UNCOMMITTED';

START TRANSACTION;
INSERT INTO productos VALUES (999, 'No confirmado', 33.36, 6, 7);
-- SIN COMMIT
-- Otra sesión puede leer este registro no confirmado
```

#### READ COMMITTED
```sql
SET autocommit=0;
SET @@session.transaction_isolation = 'READ-COMMITTED';

START TRANSACTION;
UPDATE productos SET producto = 'Modificado' WHERE id = 1;
-- SIN COMMIT
-- Otra sesión NO puede ver el cambio hasta que se haga COMMIT
```

#### REPEATABLE READ
```sql
SET autocommit=0;
SET @@session.transaction_isolation = 'REPEATABLE-READ';

START TRANSACTION;
SELECT * FROM productos;  -- Primera lectura
-- Otros usuarios modifican datos
SELECT * FROM productos;  -- Segunda lectura = MISMA que la primera
COMMIT;
```

#### SERIALIZABLE
```sql
SET autocommit=0;
SET @@session.transaction_isolation = 'SERIALIZABLE';

START TRANSACTION;
SELECT * FROM productos WHERE id = 10;
-- Si otro usuario intenta UPDATE en la misma fila, se BLOQUEA
-- hasta que esta transacción termine
```

---

## Tips y Puntos Clave

- **READ COMMITTED** es el nivel por defecto en MySQL
- **SERIALIZABLE** es el más seguro pero más lento
- Usa **REPEATABLE READ** para la mayoría de los casos
- El **autocommit** está activado por defecto en MySQL

### Fuentes
- [FUOC: Capítulo 4 - Bases de datos en MySQL](../09%20-%20Referencias/Bases_de_datos_en_mySQL.pdf)
- [IUA: Slide 08.1 - Transacciones y niveles de aislamiento - Ing. Garcia Mattio](../09%20-%20Referencias/Slide%2008.1-Transacciones%20y%20niveles%20de%20aislamiento.pdf)

---

## 📝 Notas de Clase
> Espacio para agregar lo que diga el profe en clase.
