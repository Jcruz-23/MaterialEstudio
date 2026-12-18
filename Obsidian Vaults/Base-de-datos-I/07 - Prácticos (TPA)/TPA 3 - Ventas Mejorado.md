---
tags:
  - bases_de_datos/practico
concepto_clave: "TPA 3 - Ventas Mejorado"
tipo: caso_uso
dependencias: ["[[TPA 2 - Ventas]]"]
aplicaciones: []
referencia_bibliografica_especifica: "IUA Prácticos Aula DER"
dificultad: media
estado: pendiente
---

# TPA 3 - Ventas Mejorado

## Resumen

**Contexto**: Extensión del TPA 2 con más entidades.

### Nuevos Requisitos

- Productos categorizados por **rubro** (artículos de oficina, computación)
- Múltiples **proveedores** por producto
- **Vendedores** con comisión por porcentaje
- **Clientes** organizados por zona

### Nuevas Entidades

| Entidad | Atributos |
|---------|-----------|
| **RUBRO** | descripcion |
| **PROVEEDOR** | razon_social |
| **VENDEDOR** | nombre, porcentaje_comision |
| **ZONA** | nombre |

### Modelo Relacional

```sql
RUBRO(id, descripcion)
-- PK: id

PROVEEDOR(id, razon_social)
-- PK: id

PRODUCTO(id, descripcion, precio, stock, rubro_id)
-- PK: id
-- FK: rubro_id → RUBRO(id)

PRODUCTO_PROVEEDOR(producto_id, proveedor_id)
-- PK: (producto_id, proveedor_id)
-- FK: producto_id → PRODUCTO(id)
-- FK: proveedor_id → PROVEEDOR(id)

VENDEDOR(id, nombre, porcentaje_comision)
-- PK: id

ZONA(id, nombre)
-- PK: id

CLIENTE(id, razon_social, ..., zona_id)
-- FK: zona_id → ZONA(id)
```

### Consejos

- **PRODUCTO_PROVEEDOR** es M:N (un producto tiene muchos proveedores, un proveedor tiene muchos productos)
- La **comisión** es un atributo derivado (se calcula sobre las ventas)

---

## 📝 Notas de Clase
> Espacio para agregar lo que diga el profe en clase.
