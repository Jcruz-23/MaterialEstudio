---
tags:
  - bases_de_datos/practico
concepto_clave: "TPA 2 - Ventas"
tipo: caso_uso
dependencias: ["[[TPA 1 - Reuniones]]"]
aplicaciones: []
referencia_bibliografica_especifica: "IUA Prácticos Aula DER"
dificultad: media
estado: pendiente
---

# TPA 2 - Ventas

## Resumen

**Contexto**: Empresa SSCLVHH vende productos a clientes.

### Requisitos

**Cliente**: razón social, domicilio, teléfono, email, tipo cliente (1-5), flag deshabilitado

**Producto**: descripción, precio, stock actual

**Factura**: fecha, anulada, líneas con cantidad y precio, cliente, total, sucursal, número

### Entidades Identificadas

| Entidad | Atributos |
|---------|-----------|
| **CLIENTE** | razon_social, domicilio, telefono, email, tipo_cliente, deshabilitado |
| **PRODUCTO** | descripcion, precio, stock |
| **FACTURA** | fecha, anulada, numero, sucursal, total |
| **LINEA_FACTURA** | cantidad, precio |

### Modelo Relacional

```sql
CLIENTE(id, razon_social, domicilio, telefono, email, tipo_cliente, deshabilitado)
-- PK: id

PRODUCTO(id, descripcion, precio, stock)
-- PK: id

FACTURA(id, fecha, anulada, numero, sucursal, total, cliente_id)
-- PK: id
-- FK: cliente_id → CLIENTE(id)

LINEA_FACTURA(factura_id, producto_id, cantidad, precio)
-- PK: (factura_id, producto_id)
-- FK: factura_id → FACTURA(id)
-- FK: producto_id → PRODUCTO(id)
```

### Consejos

- **LINEA_FACTURA** es una entidad asociativa (M:N entre FACTURA y PRODUCTO)
- El **tipo_cliente** es un dominio (1=excelente, 5=malo)

---

## 📝 Notas de Clase
> Espacio para agregar lo que diga el profe en clase.
