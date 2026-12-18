---
tags:
  - bases_de_datos/practico
concepto_clave: "TPA 5 - Caso Martilleros"
tipo: caso_uso
dependencias: ["[[TPA 4 - Cuentas Corrientes]]"]
aplicaciones: []
referencia_bibliografica_especifica: "IUA Prácticos Aula DER"
dificultad: alta
estado: pendiente
---

# TPA 5 - Caso Martilleros

## Resumen

**Contexto**: Firma legal con martilleros que manejan juicios.

### Requisitos

- **Martillero** maneja múltiples **juicios**
- Juicio: número, "Autos" (Actor vs. Demandado), fecha inicio, fecha archivado
- Cada juicio tiene un **abogado** del actor
- Juicio se lleva ante un **tribunal** (juez + secretario)
- Juicio inicia con un **monto capital**
- Juicio tiene **pasos**, cada paso genera un **documento**
- Documento: "No diligenciado", "Diligenciado Positivo/Negativo"
- Los documentos pueden reeditarse con diferentes fechas

### Entidades Identificadas

| Entidad | Atributos |
|---------|-----------|
| **MARTILLERO** | nombre |
| **JUICIO** | numero, autos, fecha_inicio, fecha_archivado, monto_capital |
| **ABOGADO** | nombre |
| **TRIBUNAL** | nombre |
| **JUEZ** | nombre |
| **SECRETRIO** | nombre |
| **PASO** | numero, descripcion |
| **DOCUMENTO** | estado, fecha_emision, fecha_diligenciamiento |

### Modelo Relacional

```sql
MARTILLERO(id, nombre)

JUICIO(id, numero, autos, fecha_inicio, fecha_archivado, monto_capital, martillero_id, abogado_id, tribunal_id)
-- FK: martillero_id → MARTILLERO(id)
-- FK: abogado_id → ABOGADO(id)
-- FK: tribunal_id → TRIBUNAL(id)

TRIBUNAL(id, juez_id, secretario_id)
-- FK: juez_id → JUEZ(id)
-- FK: secretario_id → SECRETRIO(id)

PASO(id, juicio_id, numero, descripcion)
-- FK: juicio_id → JUICIO(id)

DOCUMENTO(id, paso_id, estado, fecha_emision, fecha_diligenciamiento)
-- FK: paso_id → PASO(id)
-- estado: 'PENDIENTE', 'POSITIVO', 'NEGATIVO'
```

### Consejos

- **DOCUMENTO** es entidad débil de PASO
- Los **pasos** son 1:N con juicio
- Los **documentos** pueden reeditarse (versión)

---

## 📝 Notas de Clase
> Espacio para agregar lo que diga el profe en clase.
