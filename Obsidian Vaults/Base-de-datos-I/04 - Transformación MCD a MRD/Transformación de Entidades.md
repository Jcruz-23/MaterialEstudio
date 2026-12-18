---
tags:
  - bases_de_datos/transformacion
concepto_clave: "Transformación de entidades"
tipo: concepto
dependencias: ["[[Reglas de Transformación]]"]
aplicaciones: []
referencia_bibliografica_especifica: "IUA Slide 04"
dificultad: media
estado: pendiente
---

# Transformación de Entidades

## Resumen

### Regla General

Cada **entidad** del MCD se convierte en una **relación** (tabla) en el MRD.

### Ejemplo

**MCD:**
```
EMPLEADO
- DNI (clave)
- NSS
- nombre
- apellido
- sueldo
```

**MRD:**
```sql
CREATE TABLE EMPLEADO (
    DNI INT PRIMARY KEY,
    NSS VARCHAR(20) UNIQUE,
    nombre VARCHAR(50),
    apellido VARCHAR(50),
    sueldo DECIMAL(10,2)
);
```

### Entidades Débiles

```sql
-- Entidad fuerte
EDIFICIO(nombre, dirección)

-- Entidad débil (incluye clave de la fuerte)
DESPACHO(nombre_edificio, número, superficie)
-- FK: nombre_edificio → EDIFICIO(nombre)
```

---

## Tips y Puntos Clave

- Los atributos se convierten en columnas
- La clave primaria se mantiene como PRIMARY KEY
- Las entidades débiles incluyen la clave de la entidad fuerte

### Fuentes
- [FUOC: Capítulo 2 - Introducción al diseño de bases de datos](../09%20-%20Referencias/2-Introduccion_al_disenyo_de_bases_de_datos.pdf)
- [IUA: Slide 04 - Pasaje MCD a MRD - Ing. Garcia Mattio](../09%20-%20Referencias/Slide%2004-Pasaje%20MCD%20a%20MRD.pdf)

---

## 📝 Notas de Clase
> Espacio para agregar lo que diga el profe en clase.
