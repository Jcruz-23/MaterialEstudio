---
tags:
  - bases_de_datos/transformacion
concepto_clave: "Transformación de generalizaciones"
tipo: concepto
dependencias: ["[[Reglas de Transformación]]"]
aplicaciones: []
referencia_bibliografica_especifica: "IUA Slide 04"
dificultad: alta
estado: pendiente
---

# Transformación de Generalizaciones

## Resumen

### Regla General

Crear una relación por la **superclase** y relaciones por cada **subclase**.

### Ejemplo

**MCD:**
```
        EMPLEADO (superclase)
       /    |    \
  DIRECTIVO TECNICO ADMINISTRATIVO
```

**MRD:**
```sql
-- Superclase
EMPLEADO(DNI, nombre, dirección, teléfono)

-- Subclases (heredan la PK como FK)
DIRECTIVO(DNI, coche_companya)
-- FK: DNI → EMPLEADO(DNI)

TÉCNICO(DNI, título)
-- FK: DNI → EMPLEADO(DNI)

ADMINISTRATIVO(DNI, antigüedad)
-- FK: DNI → EMPLEADO(DNI)
```

### Otras Formas de Implementación

| Método | Descripción | Ventajas | Desventajas |
|--------|-------------|----------|-------------|
| **Una tabla por subclase** | Ejemplo anterior | Normalización | Múltiples JOINs |
| **Una sola tabla** | Todo en EMPLEADO con NULLs | Simple | Muchos NULLs |
| **Tabla con discriminator** | Columna extra que indica el tipo | Equilibrado | Complejidad |

---

## Tips y Puntos Clave

- El método más común es una tabla por subclase
- Cada subclase hereda la clave primaria de la superclase
- Las subclases pueden tener atributos propios

### Fuentes
- [FUOC: Capítulo 2 - Introducción al diseño de bases de datos](../09%20-%20Referencias/2-Introduccion_al_disenyo_de_bases_de_datos.pdf)
- [IUA: Slide 04 - Pasaje MCD a MRD - Ing. Garcia Mattio](../09%20-%20Referencias/Slide%2004-Pasaje%20MCD%20a%20MRD.pdf)

---

## 📝 Notas de Clase
> Espacio para agregar lo que diga el profe en clase.
