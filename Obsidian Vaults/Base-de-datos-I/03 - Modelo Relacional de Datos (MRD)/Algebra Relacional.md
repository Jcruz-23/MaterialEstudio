---
tags:
  - bases_de_datos/modelo_relacional
concepto_clave: "Álgebra relacional"
tipo: concepto
dependencias: ["[[Claves (Primaria, Foránea, Candidata, Alternativa]]"]
aplicaciones: []
referencia_bibliografica_especifica: "FUOC Capítulo 3, pp. 41-60"
dificultad: alta
estado: pendiente
---

# Álgebra Relacional

## Resumen

El **álgebra relacional** es un lenguaje procedural basado en teoría de conjuntos para manipular relaciones.

### Operaciones Básicas

| Operación | Descripción | Sintaxis |
|-----------|-------------|----------|
| **SELECCIÓN** | Filtra tuplas por condición | `σ(condición)(relación)` |
| **PROYECCIÓN** | Selecciona columnas | `π(atributos)(relación)` |
| **UNIÓN** | Combina dos relaciones (mismos atributos) | `R ∪ S` |
| **INTERSECCIÓN** | Tuplas comunes | `R ∩ S` |
| **DIFERENCIA** | Tuplas en R pero no en S | `R - S` |
| **PRODUCTO CARTESIANO** | Combinación de todas las tuplas | `R × S` |
| **JOIN** | Combina por condición | `R ⋈(condición) S` |

### Ejemplos

```sql
-- SELECCIÓN: empleados con sueldo > 50000
σ(sueldo > 50000)(EMPLEADOS)

-- PROYECCIÓN: nombre y apellido de empleados
π(nombre, apellido)(EMPLEADOS)

-- JOIN: empleados con su despacho
EMPLEADOS ⋈(desp = edificio) DESPACHOS
```

### SQL como combinación

SQL combina álgebra relacional (procedural) y cálculo relacional (declarativo):

```sql
SELECT nombre, apellido  -- PROYECCIÓN
FROM EMPLEADOS           -- RELACIÓN
WHERE sueldo > 50000     -- SELECCIÓN
```

---

## Tips y Puntos Clave

- El álgebra relacional es **procedural** (define cómo obtener el resultado)
- SQL es **declarativo** (define qué se quiere, no cómo)
- El **JOIN** es la operación más utilizada

### Fuentes
- [FUOC: Capítulo 3 - Modelo y Álgebra relacional](../09%20-%20Referencias/3-Modelo_y_Algebra_relacional.pdf)
- [IUA: Slide 03 - Modelo Relacional de Datos - Ing. Garcia Mattio](../09%20-%20Referencias/Slide%2003-Modelo%20Relacional%20de%20Datos.pdf)

---

## 📝 Notas de Clase
> Espacio para agregar lo que diga el profe en clase.
