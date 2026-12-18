---
tags:
  - bases_de_datos/modelo_relacional
concepto_clave: "Reglas de integridad"
tipo: concepto
dependencias: ["[[Claves (Primaria, Foránea, Candidata, Alternativa]]"]
aplicaciones: []
referencia_bibliografica_especifica: "FUOC Capítulo 3, pp. 41-60"
dificultad: media
estado: pendiente
---

# Reglas de Integridad

## Resumen

### Las 3 Reglas de Integridad

| Regla | Descripción | Ejemplo |
|-------|-------------|---------|
| **Entidad** | La clave primaria NO puede ser NULL | `DNI NOT NULL` |
| **Referencial** | La clave foránea debe existir en la relación referenciada | `dep` debe existir en DEPARTAMENTOS |
| **Dominio** | Los valores deben pertenecer al dominio definido | `sueldo > 0` |

### Integridad Referencial - Acciones

| Acción | Descripción |
|--------|-------------|
| **RESTRICT** | Impedir eliminación/actualización si hay dependientes |
| **CASCADE** | Eliminar/actualizar dependientes automáticamente |
| **SET NULL** | Poner en NULL las claves foráneas dependientes |

### Ejemplo SQL

```sql
CREATE TABLE EMPLEADOS (
    DNI INT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    dep INT,
    FOREIGN KEY (dep) REFERENCES DEPARTAMENTOS(id)
        ON DELETE SET NULL
        ON UPDATE CASCADE
);
```

---

## Tips y Puntos Clave

- **RESTRICT** es el más seguro (no permite cambios)
- **CASCADE** es útil para mantener consistencia
- **SET NULL** solo funciona si la columna permite NULL

### Fuentes
- [FUOC: Capítulo 3 - Modelo y Álgebra relacional](../09%20-%20Referencias/3-Modelo_y_Algebra_relacional.pdf)
- [IUA: Slide 05 - El Lenguaje SQL - Ing. Garcia Mattio](../09%20-%20Referencias/Slide%2005-El%20Lenguaje%20SQL.pdf)

---

## 📝 Notas de Clase
> Espacio para agregar lo que diga el profe en clase.
