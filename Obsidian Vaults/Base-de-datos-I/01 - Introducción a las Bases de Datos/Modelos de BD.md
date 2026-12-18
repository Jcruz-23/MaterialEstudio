---
tags:
  - bases_de_datos/introduccion
concepto_clave: "Modelos de bases de datos"
tipo: concepto
dependencias: []
aplicaciones: []
referencia_bibliografica_especifica: "FUOC Capítulo 1, pp. 1-20"
dificultad: baja
estado: pendiente
---

# Modelos de Bases de Datos

## Resumen

### Comparación de Modelos

| Modelo | Estructura | Ventajas | Desventajas |
|--------|-----------|----------|-------------|
| **Jerárquico** | Árbol (padre-hijo) | Rápido para consultas predefinidas | Inflexible, redundancia |
| **En Red** | Grafo | Soporta N:M | Complejo de programar |
| **Relacional** | Tablas | Simple, flexible, SQL | Rendimiento con grandes volúmenes |
| **Objeto-Relacional** | Objetos + tablas | Herencia, tipos complejos | Complejo de implementar |

### Modelo Relacional (el más usado)

- **Relación** = tabla
- **Tupla** = fila
- **Atributo** = columna
- **Dominio** = conjunto de valores permitidos

```
EMPLEADOS
┌─────┬────────┬─────────┬────────┐
│ DNI │ Nombre │ Apellido │ Sueldo │
├─────┼────────┼─────────┼────────┤
│ 1   │ Juan   │ Pérez   │ 50000  │
│ 2   │ María  │ López   │ 60000  │
└─────┴────────┴─────────┴────────┘
```

---

## Tips y Puntos Clave

- El modelo relacional es el más utilizado y el que se estudia en esta materia
- SQL es el lenguaje estándar para el modelo relacional
- Las relaciones se representan como tablas

### Fuentes
- [FUOC: Capítulo 1 - Introducción a las bases de datos](../09%20-%20Referencias/1-Introduccion_a_las_bases_de_datos.pdf)
- [IUA: Slide 01 - Introducción - Ing. Garcia Mattio](../09%20-%20Referencias/Slide%2001-Introduccion-1.pdf)

---

## 📝 Notas de Clase
> Espacio para agregar lo que diga el profe en clase.
