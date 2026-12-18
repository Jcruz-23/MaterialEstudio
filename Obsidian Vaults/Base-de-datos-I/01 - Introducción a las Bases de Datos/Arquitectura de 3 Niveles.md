---
tags:
  - bases_de_datos/introduccion
concepto_clave: "Arquitectura de 3 niveles"
tipo: concepto
dependencias: []
aplicaciones: []
referencia_bibliografica_especifica: "IUA Slide 01"
dificultad: media
estado: pendiente
---

# Arquitectura de 3 Niveles (ANSI/SPARC)

## Resumen

La arquitectura estándar define 3 niveles de abstracción:

```
┌─────────────────────────────────────┐
│  Nivel Externo (Esquema Externo)    │  → Vistas por usuario/aplicación
├─────────────────────────────────────┤
│  Nivel Conceptual (Esquema          │  → Entidades, atributos, relaciones
│  Conceptual)                        │
├─────────────────────────────────────┤
│  Nivel Interno (Esquema Interno)    │  → Organización física, índices
└─────────────────────────────────────┘
```

### Nivel Externo
- Cada usuario tiene su propia vista de la BD
- Puede ver solo parte de los datos
- Ejemplo: un gerente ve todos los datos, un empleado solo los suyos

### Nivel Conceptual
- Describe qué datos se almacenan y sus relaciones
- No depende de la implementación física
- Incluye entidades, atributos, claves, integridad

### Nivel Interno
- Cómo se almacenan físicamente los datos
- Índices, páginas, buffers
- Optimización de rendimiento

---

## Tips y Puntos Clave

- La **independencia física** se logra entre nivel interno y conceptual
- La **independencia lógica** se logra entre nivel externo y conceptual
- Los esquemas son las descripciones de la BD

### Fuentes
- [IUA: Slide 01 - Introducción - Ing. Garcia Mattio](../09%20-%20Referencias/Slide%2001-Introduccion-1.pdf)

---

## 📝 Notas de Clase
> Espacio para agregar lo que diga el profe en clase.
