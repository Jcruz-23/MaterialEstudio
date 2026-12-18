---
tags:
  - bases_de_datos/modelo_conceptual
concepto_clave: "Entidades asociativas"
tipo: concepto
dependencias: ["[[Interrelaciones]]", "[[Conectividad 1:1, 1:N, M:N]]"]
aplicaciones: []
referencia_bibliografica_especifica: "FUOC Capítulo 2, pp. 21-40"
dificultad: alta
estado: pendiente
---

# Entidades Asociativas

## Resumen

Una **entidad asociativa** es una interrelación tratada como una entidad自身, lo que permite escalar el modelo.

### Cuándo usar

- Cuando una relación necesita conectarse con otras entidades
- Cuando la relación tiene atributos propios que necesitan ser expandidos

### Ejemplo

```
TRANSPORTE:
CIUDAD ──── RECORRIDO ──── VIAJE
              │
              ▼
         RECORRIDO (como entidad)
              │
              ▼
         REPARTO ──── CLIENTE
```

### Transformación a MRD

```sql
RECORRIDO(ciudad, viaje)  -- FK: ciudad → CIUDAD, viaje → VIAJE
REPARTO(ciudad, viaje, cliente, paquetes_cargados, paquetes_descargados)
-- FK: (ciudad, viaje) → RECORRIDO, cliente → CLIENTE
```

---

## Tips y Puntos Clave

- Las entidades asociativas son útiles para modelar relaciones complejas
- Permiten agregar atributos a la relación original
- Se crean cuando una relación N:M necesita conectarse con otra entidad

### Fuentes
- [FUOC: Capítulo 2 - Introducción al diseño de bases de datos](../09%20-%20Referencias/2-Introduccion_al_disenyo_de_bases_de_datos.pdf)
- [IUA: Slide 02 - Modelo Conceptual de Datos - Ing. Garcia Mattio](../09%20-%20Referencias/Slide%2002-Modelo%20Conceptual%20de%20Datos.pdf)

---

## 📝 Notas de Clase
> Espacio para agregar lo que diga el profe en clase.
