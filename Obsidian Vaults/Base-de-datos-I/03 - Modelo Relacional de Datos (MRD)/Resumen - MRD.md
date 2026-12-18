---
tags:
  - bases_de_datos/modelo_relacional
  - tipo/resumen
concepto_clave: "Resumen de MRD"
tipo: concepto
dependencias: ["[[Claves (Primaria, Foránea, Candidata, Alternativa]]", "[[Algebra Relacional]]"]
aplicaciones: []
referencia_bibliografica_especifica: "FUOC Capítulo 3, pp. 41-60"
dificultad: media
estado: pendiente
---

# Modelo Relacional de Datos (MRD)

## Resumen

El **Modelo Relacional** fue propuesto por el Dr. E.F. Codd (IBM) en 1970. Representa la información como **relaciones** (tablas).

### Tres Componentes del Modelo

| Componente | Descripción |
|------------|-------------|
| **Estructura** | Representar información del mundo real |
| **Manipulación** | Operaciones de actualización y consulta |
| **Integridad** | Condiciones que los datos deben satisfacer |

### Terminología

| Relacional | Equivalente en BD |
|------------|-------------------|
| Relación | Tabla |
| Tupla | Fila |
| Atributo | Columna |
| Dominio | Conjunto de valores permitidos |

### Ejemplo

```sql
EMPLEADOS(DNI, NSS, nombre, apellido, sueldo)
DESPACHOS(edificio, número, superficie)
```

---

## Tips y Puntos Clave

- Las relaciones son **conjuntos** (no tienen orden)
- Cada tupla es **única** (no hay duplicados)
- Los valores de dominio son **atómicos** (un solo valor por celda)

### Fuentes
- [FUOC: Capítulo 3 - Modelo y Álgebra relacional](../09%20-%20Referencias/3-Modelo_y_Algebra_relacional.pdf)
- [IUA: Slide 03 - Modelo Relacional de Datos - Ing. Garcia Mattio](../09%20-%20Referencias/Slide%2003-Modelo%20Relacional%20de%20Datos.pdf)

---

## 📝 Notas de Clase
> Espacio para agregar lo que diga el profe en clase.
