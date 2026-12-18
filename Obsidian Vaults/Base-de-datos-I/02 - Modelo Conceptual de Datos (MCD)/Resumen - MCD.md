---
tags:
  - bases_de_datos/modelo_conceptual
  - tipo/resumen
concepto_clave: "Resumen de MCD"
tipo: concepto
dependencias: ["[[Entidades y Atributos]]", "[[Interrelaciones]]", "[[Conectividad 1:1, 1:N, M:N]]"]
aplicaciones: []
referencia_bibliografica_especifica: "FUOC Capítulo 2, pp. 21-40"
dificultad: media
estado: pendiente
---

# Modelo Conceptual de Datos (MCD)

## Resumen

El **Modelo Entidad-Relación (ER)** es un modelo conceptual que refleja los requisitos del mundo real para comunicarse con los usuarios finales.

### Etapas del Diseño

1. **Diseño Conceptual**: estructura de información, sin tecnología → Modelo ER
2. **Diseño Lógico**: ajustar al tipo de SGBD → Modelo Relacional
3. **Diseño Físico**: optimizar rendimiento → Estructuras físicas

### Componentes del MCD

```
┌─────────────┐
│   ENTIDAD   │ ← Rectángulo (MAYÚSCULAS)
├─────────────┤
│  • Atributo │ ← Elíptico (minúsculas)
│  • Clave    │ ← Subrayado
└─────────────┘
        │
        ▼
┌─────────────┐
│INTERRELACIÓN│ ← Rombo (MAYÚSCULAS)
└─────────────┘
```

---

## Tips y Puntos Clave

- El MCD se enfoca en **estructura de datos e integridad**, no en manipulación
- Los atributos deben ser **atómicos** (indivisibles)
- Cada entidad debe tener una **clave primaria**

### Fuentes
- [FUOC: Capítulo 2 - Introducción al diseño de bases de datos](../09%20-%20Referencias/2-Introduccion_al_disenyo_de_bases_de_datos.pdf)
- [IUA: Slide 02 - Modelo Conceptual de Datos - Ing. Garcia Mattio](../09%20-%20Referencias/Slide%2002-Modelo%20Conceptual%20de%20Datos.pdf)

---

## 📝 Notas de Clase
> Espacio para agregar lo que diga el profe en clase.
