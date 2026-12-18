---
tags:
  - bases_de_datos/introduccion
concepto_clave: "Objetivos y servicios del SGBD"
tipo: concepto
dependencias: []
aplicaciones: []
referencia_bibliografica_especifica: "FUOC Capítulo 1, pp. 1-20"
dificultad: baja
estado: pendiente
---

# Objetivos y Servicios del SGBD

## Resumen

### Objetivos Principales

1. **Consultas ad-hoc complejas**: SQL como lenguaje de solución
2. **Flexibilidad e independencia**: física y lógica
3. **Control de redundancia**: datos no duplicados
4. **Integridad de datos**: calidad contra fallos de programa/hardware
5. **Control de concurrencia**: múltiples procesos accediendo simultáneamente
6. **Seguridad**: confidencialidad, autenticación, autorización

### Servicios del SGBD

```
┌─────────────────────────────────────────┐
│              SGBD                       │
├─────────────────────────────────────────┤
│  • Definición de datos (DDL)            │
│  • Manipulación de datos (DML)          │
│  • Control de concurrencia              │
│  • Control de integridad                │
│  • Recuperación de datos                │
│  • Seguridad                            │
│  • Administración                       │
└─────────────────────────────────────────┘
```

---

## Tips y Puntos Clave

- **Atomicidad**: una operación se ejecuta completamente o no se ejecuta
- **Los locks (bloqueos)** aíslan transacciones para evitar conflictos
- **El deadlock (interbloqueo)** es cuando dos transacciones esperan una de la otra

### Fuentes
- [FUOC: Capítulo 1 - Introducción a las bases de datos](../09%20-%20Referencias/1-Introduccion_a_las_bases_de_datos.pdf)
- [IUA: Slide 01 - Introducción - Ing. Garcia Mattio](../09%20-%20Referencias/Slide%2001-Introduccion-1.pdf)

---

## 📝 Notas de Clase
> Espacio para agregar lo que diga el profe en clase.
