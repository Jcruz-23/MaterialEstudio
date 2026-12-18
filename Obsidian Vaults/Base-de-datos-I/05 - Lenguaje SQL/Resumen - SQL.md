---
tags:
  - bases_de_datos/sql
  - tipo/resumen
concepto_clave: "Resumen de SQL"
tipo: concepto
dependencias: []
aplicaciones: []
referencia_bibliografica_especifica: "FUOC Capítulo 4, pp. 61-80"
dificultad: media
estado: pendiente
---

# Lenguaje SQL

## Resumen

**SQL (Structured Query Language)** es el lenguaje estándar para interactuar con bases de datos relacionales.

### Componentes de SQL

| Componente | Siglas | Función | Palabras clave |
|------------|--------|---------|----------------|
| **Definición de Datos** | DDL | Crear/modificar estructuras | CREATE, ALTER, DROP |
| **Manipulación de Datos** | DML | Insertar/actualizar/eliminar | INSERT, UPDATE, DELETE |
| **Consulta de Datos** | DQL | Recuperar información | SELECT |
| **Control de Datos** | DCL | Seguridad y permisos | GRANT, REVOKE |
| **Control de Transacciones** | TCL | Transacciones | COMMIT, ROLLBACK |

### Jerarquía de Objetos

```
BASE DE DATOS
    └── ESQUEMA
        └── TABLA
            └── COLUMNA
```

---

## Tips y Puntos Clave

- SQL es **declarativo**: defines QUÉ quieres, no CÓMO obtenerlo
- Las palabras clave van en **MAYÚSCULAS** (convención)
- Las sentencias terminan con **punto y coma (;)**

### Fuentes
- [FUOC: Capítulo 4 - Bases de datos en MySQL](../09%20-%20Referencias/Bases_de_datos_en_mySQL.pdf)
- [IUA: Slide 05 - El Lenguaje SQL - Ing. Garcia Mattio](../09%20-%20Referencias/Slide%2005-El%20Lenguaje%20SQL.pdf)

---

## 📝 Notas de Clase
> Espacio para agregar lo que diga el profe en clase.
