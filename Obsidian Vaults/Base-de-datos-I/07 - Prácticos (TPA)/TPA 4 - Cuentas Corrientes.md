---
tags:
  - bases_de_datos/practico
concepto_clave: "TPA 4 - Cuentas Corrientes"
tipo: caso_uso
dependencias: ["[[TPA 3 - Ventas Mejorado]]"]
aplicaciones: []
referencia_bibliografica_especifica: "IUA Prácticos Aula DER"
dificultad: media
estado: pendiente
---

# TPA 4 - Cuentas Corrientes

## Resumen

**Contexto**: Extensión del TPA 3 con cuentas y listas de precios.

### Requisitos

- **Cuentas corrientes** para clientes, proveedores y vendedores
- Asientos **debe/haber** cronológicos
- Registro de **facturas** en cuentas de clientes
- Registro de **pagos**
- **Listas de precios** con fecha de creación, vencimiento, observaciones

### Entidades Identificadas

| Entidad | Atributos |
|---------|-----------|
| **CUENTA_CORRIENTE** | tipo (cliente/proveedor/vendedor) |
| **ASIENTO** | fecha, monto, tipo (debe/haber), descripcion |
| **LISTA_PRECIO** | fecha_creacion, vencimiento, observaciones |

### Modelo Relacional

```sql
CUENTA_CORRIENTE(id, tipo, entidad_id)
-- PK: id
-- tipo: 'CLIENTE', 'PROVEEDOR', 'VENDEDOR'
-- entidad_id: referencia a la tabla correspondiente

ASIENTO(id, cuenta_id, fecha, monto, tipo, descripcion)
-- PK: id
-- FK: cuenta_id → CUENTA_CORRIENTE(id)
-- tipo: 'DEBE', 'HABER'

LISTA_PRECIO(id, fecha_creacion, vencimiento, observaciones)
-- PK: id

PRODUCTO_LISTA_PRECIO(producto_id, lista_id, precio)
-- PK: (producto_id, lista_id)
-- FK: producto_id → PRODUCTO(id)
-- FK: lista_id → LISTA_PRECIO(id)
```

### Consejos

- Las **cuentas corrientes** pueden usar herencia o un discriminator de tipo
- Los **asientos** son 1:N con la cuenta
- Las **listas de precios** son M:N con productos (con precio propio)

---

## 📝 Notas de Clase
> Espacio para agregar lo que diga el profe en clase.
