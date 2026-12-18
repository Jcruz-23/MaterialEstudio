---
tags:
  - bases_de_datos/transacciones
concepto_clave: "Propiedades ACID"
tipo: concepto
dependencias: ["[[Resumen - Transacciones]]"]
aplicaciones: []
referencia_bibliografica_especifica: "FUOC Capítulo 4, pp. 61-80"
dificultad: media
estado: pendiente
---

# Propiedades ACID

## Resumen

Las propiedades **ACID** garantizan la confiabilidad de las transacciones.

| Propiedad | Descripción | Ejemplo |
|-----------|-------------|---------|
| **Atomicidad** | Todo o nada | Si falla una parte, se deshace todo |
| **Consistencia** | Solo operaciones válidas | No se violan reglas de integridad |
| **Aislamiento** | Transacciones independientes | Una transacción no afecta a otra |
| **Durabilidad** | Los cambios persisten | Después de COMMIT, los datos permanecen |

### Ejemplo Completo

```sql
-- Transacción ACID
START TRANSACTION;

-- Atomicidad: si falla uno, se deshace todo
UPDATE cuentas SET saldo = saldo - 100 WHERE id = 1;
UPDATE cuentas SET saldo = saldo + 100 WHERE id = 2;

-- Consistencia: se verifica que saldos no sean negativos
-- (esto se hace con triggers o constraints)

-- Aislamiento: otra transacción no ve cambios parciales
-- Durabilidad: después de COMMIT, los cambios son permanentes

COMMIT;
```

---

## Tips y Puntos Clave

- **Atomicidad** = todo o nada
- **Consistencia** = reglas de integridad siempre válidas
- **Aislamiento** = transacciones no se interfieren
- **Durabilidad** = cambios permanentes después de COMMIT

### Fuentes
- [FUOC: Capítulo 4 - Bases de datos en MySQL](../09%20-%20Referencias/Bases_de_datos_en_mySQL.pdf)
- [IUA: Slide 08.1 - Transacciones y niveles de aislamiento - Ing. Garcia Mattio](../09%20-%20Referencias/Slide%2008.1-Transacciones%20y%20niveles%20de%20aislamiento.pdf)

---

## 📝 Notas de Clase
> Espacio para agregar lo que diga el profe en clase.
