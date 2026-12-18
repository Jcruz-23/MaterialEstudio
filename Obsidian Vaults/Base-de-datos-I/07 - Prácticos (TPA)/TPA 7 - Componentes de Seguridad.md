---
tags:
  - bases_de_datos/practico
concepto_clave: "TPA 7 - Componentes de Seguridad"
tipo: caso_uso
dependencias: ["[[TPA 6 - Turnos]]"]
aplicaciones: []
referencia_bibliografica_especifica: "IUA Prácticos Aula DER"
dificultad: alta
estado: pendiente
---

# TPA 7 - Componentes de Seguridad

## Resumen

**Contexto**: Subsistema de seguridad para control de acceso.

### Requisitos

**Usuarios**: cuenta única, contraseña, nombre completo, email, teléfono

**Grupos**: nombre, descripción (nombres únicos), usuarios pertenecen a 0+ grupos

**Roles**: nombre, descripción (nombres únicos), usuarios pertenecen a 0+ roles

**Recursos**: nombre, identificador, categoría (dispositivos de almacenamiento, archivos, procesadores)

**Permisos**: valores predefinidos (ej: "eliminar", "modificar") asignados a roles, usuarios y grupos

**Permisos efectivos** = explícitos (directos) + implícitos (heredados de grupos/roles)

**Autorizaciones**: acciones generales ("conectar", "activar", "desactivar"), calculadas igual que permisos

### Entidades Identificadas

| Entidad | Atributos |
|---------|-----------|
| **USUARIO** | cuenta, contraseña, nombre, email, telefono |
| **GRUPO** | nombre, descripcion |
| **ROL** | nombre, descripcion |
| **RECURSO** | nombre, identificador, categoria |
| **PERMISO** | valor (eliminar, modificar, etc.) |
| **AUTORIZACION** | valor (conectar, activar, etc.) |

### Modelo Relacional

```sql
USUARIO(cuenta, contraseña, nombre, email, telefono)
-- PK: cuenta

GRUPO(nombre, descripcion)
-- PK: nombre

ROL(nombre, descripcion)
-- PK: nombre

RECURSO(nombre, identificador, categoria)
-- PK: nombre

USUARIO_GRUPO(usuario_cuenta, grupo_nombre)
-- FK: usuario_cuenta → USUARIO(cuenta)
-- FK: grupo_nombre → GRUPO(nombre)

USUARIO_ROL(usuario_cuenta, rol_nombre)
-- FK: usuario_cuenta → USUARIO(cuenta)
-- FK: rol_nombre → ROL(nombre)

PERMISO(valor)
-- PK: valor

ROL_PERMISO(rol_nombre, permiso_valor, recurso_nombre)
-- FK: rol_nombre → ROL(nombre)
-- FK: permiso_valor → PERMISO(valor)
-- FK: recurso_nombre → RECURSO(nombre)

USUARIO_PERMISO(usuario_cuenta, permiso_valor, recurso_nombre)
-- FK: usuario_cuenta → USUARIO(cuenta)
-- FK: permiso_valor → PERMISO(valor)
-- FK: recurso_nombre → RECURSO(nombre)

AUTORIZACION(valor)
-- PK: valor

ROL_AUTORIZACION(rol_nombre, autorizacion_valor)
-- FK: rol_nombre → ROL(nombre)
-- FK: autorizacion_valor → AUTORIZACION(valor)
```

### Consejos

- Los **permisos efectivos** se calculan sumando explícitos + implícitos
- Los **roles** agrupan permisos para simplificar la gestión
- Los **grupos** permiten asignar roles a múltiples usuarios

---

## 📝 Notas de Clase
> Espacio para agregar lo que diga el profe en clase.
