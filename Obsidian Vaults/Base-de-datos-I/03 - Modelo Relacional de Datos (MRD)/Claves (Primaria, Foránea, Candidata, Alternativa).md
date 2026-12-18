---
tags:
  - bases_de_datos/modelo_relacional
concepto_clave: "Claves primaria, foránea, candidata, alternativa"
tipo: concepto
dependencias: []
aplicaciones: []
referencia_bibliografica_especifica: "FUOC Capítulo 3, pp. 41-60"
dificultad: media
estado: pendiente
---

# Claves (Primaria, Foránea, Candidata, Alternativa)

## Resumen

### Tipos de Claves

| Tipo | Descripción | Ejemplo |
|------|-------------|---------|
| **Superkey** | Subconjunto de atributos que identifica cada fila | {DNI, NSS} |
| **Clave Candidata** | Superkey mínima (sin subconjunto que sea superkey) | DNI, NSS |
| **Clave Primaria** | Candidata elegida para identificar tuplas | DNI |
| **Clave Alternativa** | Candidatas no elegidas | NSS |
| **Clave Foránea** | Establece conexión entre tuplas de diferentes relaciones | desp → DESPACHOS(edificio) |

### Ejemplo

```sql
EMPLEADOS(DNI, NSS, nombre, apellido, sueldo)
-- DNI: clave primaria (subrayada)
-- NSS: clave candidata (alternativa)

DESPACHOS(edificio, número, superficie)
-- (edificio, número): clave primaria compuesta

EMPLEADOS(DNI, ..., desp)
-- desp: clave foránea → DESPACHOS(edificio)
```

### Reglas de Integridad

1. **Integridad de entidad**: la clave primaria no puede ser NULL
2. **Integridad referencial**: la clave foránea debe existir en la relación referenciada
3. **Integridad de dominio**: los valores deben pertenecer al dominio

---

## Tips y Puntos Clave

- La clave primaria es **obligatoria** y **única**
- La clave foránea puede ser NULL si la relación es opcional
- Las claves compuestas usan múltiples atributos

### Fuentes
- [FUOC: Capítulo 3 - Modelo y Álgebra relacional](../09%20-%20Referencias/3-Modelo_y_Algebra_relacional.pdf)
- [IUA: Slide 03 - Modelo Relacional de Datos - Ing. Garcia Mattio](../09%20-%20Referencias/Slide%2003-Modelo%20Relacional%20de%20Datos.pdf)

---

## 📝 Notas de Clase
> Espacio para agregar lo que diga el profe en clase.
