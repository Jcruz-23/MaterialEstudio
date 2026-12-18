---
tags:
  - bases_de_datos/transacciones
concepto_clave: "Anomalías por concurrencia"
tipo: concepto
dependencias: ["[[Resumen - Transacciones]]"]
aplicaciones: []
referencia_bibliografica_especifica: "FUOC Capítulo 4, pp. 61-80"
dificultad: alta
estado: pendiente
---

# Anomalías por Concurrencia

## Resumen

Cuando múltiples transacciones acceden a los mismos datos simultáneamente, pueden ocurrir problemas.

### Tipos de Anomalías

| Anomalía | Descripción | Ejemplo |
|----------|-------------|---------|
| **Lectura Sucia** | Leer datos no confirmados | T2 lee lo que T1 modificó, pero T1 hace ROLLBACK |
| **Actualización Perdida** | Una actualización sobreescribe otra | T1 y T2 modifican lo mismo, solo queda la última |
| **Lectura Irrepetible** |两次 lecturas diferentes | T2 lee, T1 modifica y confirma, T2 vuelve a leer y cambió |
| **Lectura Fantasma** | Aparecen filas nuevas | T2 lee, T1 inserta filas que coinciden, T2 ve fantasmas |
| **Operación Inconsistente** | Sumas diferentes | T2 suma, T1 modifica, T2 vuelve a sumar y cambió |

### Ejemplo: Lectura Sucia

```
T1: UPDATE cuentas SET saldo = 100 WHERE id = 1;  (sin COMMIT)
T2: SELECT saldo FROM cuentas WHERE id = 1;  -- Lee 100
T1: ROLLBACK;  -- Se deshace
-- T2 tiene datos incorrectos (saldo real era otro)
```

### Solución: SAVEPOINT

```sql
START TRANSACTION;

INSERT INTO zonas VALUES (100, 'Zona 100');
SAVEPOINT zona_101;
INSERT INTO zonas VALUES (101, 'Zona 101');

ROLLBACK TO SAVEPOINT zona_101;  -- Solo deshace el segundo INSERT

COMMIT;  -- Guarda solo el primer INSERT
```

---

## Tips y Puntos Clave

- Usa **SAVEPOINT** para deshacer partes específicas
- Los **niveles de aislamiento** previenen estas anomalías
- El **ROLLBACK** deshace toda la transacción
- El **ROLLBACK TO SAVEPOINT** deshace hasta un punto específico

### Fuentes
- [FUOC: Capítulo 4 - Bases de datos en MySQL](../09%20-%20Referencias/Bases_de_datos_en_mySQL.pdf)
- [IUA: Slide 08.1 - Transacciones y niveles de aislamiento - Ing. Garcia Mattio](../09%20-%20Referencias/Slide%2008.1-Transacciones%20y%20niveles%20de%20aislamiento.pdf)

---

## 📝 Notas de Clase
> Espacio para agregar lo que diga el profe en clase.
