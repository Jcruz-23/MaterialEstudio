---
tags:
  - bases_de_datos/modelo_conceptual
concepto_clave: "Generalización y especialización"
tipo: concepto
dependencias: ["[[Entidades y Atributos]]"]
aplicaciones: []
referencia_bibliografica_especifica: "FUOC Capítulo 2, pp. 21-40"
dificultad: alta
estado: pendiente
---

# Generalización y Especialización

## Resumen

Permite modelar jerarquías de entidades donde una **superclase** se especializa en **subclases**.

### Ejemplo

```
        EMPLEADO
       /    |    \
  DIRECTIVO TECNICO ADMINISTRATIVO
```

### Tipos de Generalización

| Tipo | Descripción |
|------|-------------|
| **Disjoint (D)** | Una instancia NO puede pertenecer a más de una subclase |
| **Overlapping (S)** | Una instancia PUEDE pertenecer a múltiples subclases |
| **Total (T)** | TODAS las instancias de la superclase deben pertenecer a una subclase |
| **Parcial (P)** | Algunas instancias NO necesitan pertenecer a ninguna subclase |

### Herencia

Las subclases heredan todos los atributos de la superclase y pueden agregar los suyos:

```
EMPLEADO: DNI, nombre, dirección, teléfono
DIRECTIVO: DNI, coche_companya
TÉCNICO: DNI, título
ADMINISTRATIVO: DNI, antigüedad
```

---

## Tips y Puntos Clave

- Las subclases heredan la clave primaria de la superclase
- La generalización es útil para evitar redundancia
- Se usa cuando hay diferentes "tipos" de una misma entidad

### Fuentes
- [FUOC: Capítulo 2 - Introducción al diseño de bases de datos](../09%20-%20Referencias/2-Introduccion_al_disenyo_de_bases_de_datos.pdf)
- [IUA: Slide 02 - Modelo Conceptual de Datos - Ing. Garcia Mattio](../09%20-%20Referencias/Slide%2002-Modelo%20Conceptual%20de%20Datos.pdf)

---

## 📝 Notas de Clase
> Espacio para agregar lo que diga el profe en clase.
