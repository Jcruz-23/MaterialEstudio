---
tags:
  - bases_de_datos/practico
concepto_clave: "TPA 1 - Reuniones"
tipo: caso_uso
dependencias: []
aplicaciones: []
referencia_bibliografica_especifica: "IUA Prácticos Aula DER"
dificultad: baja
estado: pendiente
---

# TPA 1 - Reuniones

## Resumen

**Contexto**: Un gerente de la empresa OLHB realiza reuniones con personal.

### Requisitos

- Fecha, tema, nombres de asistentes
- Solo una reunión por día
- ~20 temas recurrentes, algunos nuevos

### Entidades Identificadas

| Entidad | Atributos |
|---------|-----------|
| **REUNION** | fecha, tema |
| **ASISTENTE** | nombre |

### Modelo Relacional

```sql
REUNION(fecha, tema)
-- PK: fecha

ASISTENTE(nombre)
-- PK: nombre

ASISTIO(fecha_reunion, nombre_asistente)
-- FK: fecha_reunion → REUNION(fecha)
-- FK: nombre_asistente → ASISTENTE(nombre)
```

### Consejos

- La relación entre REUNION y ASISTENTE es **M:N** (muchos asistentes por reunión)
- Se crea una tabla intermedia **ASISTIO**

---

## 📝 Notas de Clase
> Espacio para agregar lo que diga el profe en clase.
