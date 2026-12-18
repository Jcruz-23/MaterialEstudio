---
tags:
  - bases_de_datos/transacciones
  - tipo/resumen
concepto_clave: "Resumen de transacciones y concurrencia"
tipo: concepto
dependencias: []
aplicaciones: []
referencia_bibliografica_especifica: "FUOC Capítulo 4, pp. 61-80"
dificultad: media
estado: pendiente
---

# Transacciones y Concurrencia

## Resumen

Una **transacción** (o unidad de trabajo - UT) es una secuencia de operaciones que se ejecutan como un todo indivisible.

### Ejemplo: Transferencia Bancaria

```sql
START TRANSACTION;

-- Débito en cuenta origen
UPDATE ctacte SET saldo = saldo - 100 WHERE IdCuenta = 102;

-- Crédito en cuenta destino
UPDATE ctacte SET saldo = saldo + 100 WHERE IdCuenta = 158;

-- Registro del movimiento
INSERT INTO movim (idMov, tipoMov, fecha, ctaOri, ctaDest, monto)
VALUES (10256, 8, CURRENT_DATE, 102, 258, 100);

COMMIT;  -- Si todo está bien
-- ROLLBACK;  -- Si hay error
```

### Ciclo de Vida de una Transacción

```
START TRANSACTION
    ↓
Operaciones SQL
    ↓
¿Éxito? ──SÍ──→ COMMIT
    │
    NO
    ↓
  ROLLBACK
```

---

## Tips y Puntos Clave

- Las transacciones son **atómicas**: todo o nada
- Si hay error, usa **ROLLBACK** para deshacer todos los cambios
- **COMMIT** hace permanentes los cambios
- Siempre usa transacciones para operaciones críticas

### Fuentes
- [FUOC: Capítulo 4 - Bases de datos en MySQL](../09%20-%20Referencias/Bases_de_datos_en_mySQL.pdf)
- [IUA: Slide 08.1 - Transacciones y niveles de aislamiento - Ing. Garcia Mattio](../09%20-%20Referencias/Slide%2008.1-Transacciones%20y%20niveles%20de%20aislamiento.pdf)

---

## 📝 Notas de Clase
> Espacio para agregar lo que diga el profe en clase.
