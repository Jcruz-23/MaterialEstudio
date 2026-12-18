---
tags:
  - bases_de_datos/transformacion
concepto_clave: "Transformación de relaciones"
tipo: concepto
dependencias: ["[[Reglas de Transformación]]"]
aplicaciones: []
referencia_bibliografica_especifica: "IUA Slide 04"
dificultad: alta
estado: pendiente
---

# Transformación de Relaciones

## Resumen

### Relaciones Binarias

| Tipo | Transformación | Ejemplo |
|------|---------------|---------|
| **1:1** | FK en cualquiera de los dos lados | DELEGACION → CIUDAD |
| **1:N** | FK en el lado N | EMPLEADO → DESPACHO |
| **M:N** | Nueva relación intermedia | EVALUACION |

### Relaciones N-arias

| Conectividad | Clave Primaria |
|--------------|----------------|
| **M:N:P** | Todas las claves de las entidades |
| **M:N:1** | Claves de las entidades con "muchos" |
| **N:1:1** | Clave de la entidad con "muchos" |
| **1:1:1** | Cualquiera de las claves |

### Ejemplos

```sql
-- M:N:P
EVALUACION_SEMESTRAL(estudiante, asignatura, semestre, nota)
-- PK: (estudiante, asignatura, semestre)

-- M:N:1
DESTINO(codigo_maestro, codigo_curso, codigo_escuela)
-- PK: (codigo_maestro, codigo_curso)

-- N:1:1
CLASE(codigo_hora, asignatura, codigo_aula, duracion)
-- PK: (codigo_hora, asignatura)
```

### Relaciones Recursivas

```sql
-- 1:1 recursiva
LUCHADOR(codigo, ..., cod_rival)
-- FK: cod_rival → LUCHADOR(codigo)

-- M:N recursiva
HISTORICO(luchador1, luchador2, fecha, resultado)
-- FK: luchador1 → LUCHADOR(codigo)
-- FK: luchador2 → LUCHADOR(codigo)
```

---

## Tips y Puntos Clave

- En n-arias, si una entidad conecta con "1", su clave NO va en la PK
- Las relaciones recursivas usan la misma tabla dos veces
- Las relaciones M:N siempre crean una nueva tabla

### Fuentes
- [FUOC: Capítulo 2 - Introducción al diseño de bases de datos](../09%20-%20Referencias/2-Introduccion_al_disenyo_de_bases_de_datos.pdf)
- [IUA: Slide 04 - Pasaje MCD a MRD - Ing. Garcia Mattio](../09%20-%20Referencias/Slide%2004-Pasaje%20MCD%20a%20MRD.pdf)

---

## 📝 Notas de Clase
> Espacio para agregar lo que diga el profe en clase.
