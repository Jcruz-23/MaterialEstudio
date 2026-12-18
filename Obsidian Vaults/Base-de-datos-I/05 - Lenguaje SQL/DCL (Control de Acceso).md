---
tags:
  - bases_de_datos/sql
concepto_clave: "DCL - Control de acceso"
tipo: concepto
dependencias: ["[[Resumen - SQL]]"]
aplicaciones: []
referencia_bibliografica_especifica: "FUOC Capítulo 4, pp. 61-80"
dificultad: media
estado: pendiente
---

# DCL (Control de Acceso)

## Resumen

Las sentencias **DCL** controlan los permisos de acceso a los datos.

### GRANT - Conceder Permisos

```sql
-- Conceder permiso SELECT
GRANT SELECT ON empleados TO usuario1;

-- Conceder múltiples permisos
GRANT SELECT, INSERT, UPDATE ON empleados TO usuario1;

-- Conceder todos los permisos
GRANT ALL PRIVILEGES ON empleados TO usuario1;

-- Conceder permiso con opción de delegar
GRANT SELECT ON empleados TO usuario1 WITH GRANT OPTION;

-- Conceder permiso a todos los usuarios
GRANT SELECT ON empleados TO PUBLIC;
```

### REVOKE - Revocar Permisos

```sql
-- Revocar permiso específico
REVOKE INSERT ON empleados FROM usuario1;

-- Revocar todos los permisos
REVOKE ALL PRIVILEGES ON empleados FROM usuario1;

-- Revocar con cascade (revoca también los que delegó)
REVOKE SELECT ON empleados FROM usuario1 CASCADE;

-- Revocar con restrict (no permite si hay delegados)
REVOKE SELECT ON empleados FROM usuario1 RESTRICT;
```

### Niveles de Permisos

| Nivel | Permisos |
|-------|----------|
| **BD** | CREATE, ALTER, DROP, INSERT, UPDATE, DELETE |
| **Tabla** | SELECT, INSERT, UPDATE, DELETE |
| **Columna** | SELECT, UPDATE |

---

## Tips y Puntos Clave

- **GRANT OPTION** permite delegar permisos
- **CASCADE** revoca permisos en cascada
- **RESTRICT** impide revocar si hay permisos delegados
- Siempre concede el **mínimo necesario** (principio de menor privilegio)

### Fuentes
- [FUOC: Capítulo 4 - Bases de datos en MySQL](../09%20-%20Referencias/Bases_de_datos_en_mySQL.pdf)
- [IUA: Slide 05 - El Lenguaje SQL - Ing. Garcia Mattio](../09%20-%20Referencias/Slide%2005-El%20Lenguaje%20SQL.pdf)

---

## 📝 Notas de Clase
> Espacio para agregar lo que diga el profe en clase.
