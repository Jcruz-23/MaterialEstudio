---
tags:
  - bases_de_datos/introduccion
  - tipo/moc
concepto_clave: "Índice de Base de datos I"
tipo: moc
dependencias: []
aplicaciones: []
referencia_bibliografica_especifica: ""
dificultad: baja
estado: completado
---

# Base de datos I - Índice

## Temas de las Presentaciones

### [[Slide 01 - Introducción a las Bases de Datos]]
- Historia y evolución de los SGBD
- Objetivos y servicios del SGBD
- Arquitectura de 3 niveles (ANSI/SPARC)
- Modelos de bases de datos
- Ciclo de vida de una BD

### [[Slide 02 - Modelo Conceptual de Datos (MCD)]]
- Entidades y atributos
- Interrelaciones (binarias, n-arias, recursivas)
- Conectividad: 1:1, 1:N, M:N
- Dependencias de existencia
- Entidades débiles
- Generalización y especialización
- Entidades asociativas

### [[Slide 03 - Modelo Relacional de Datos (MRD)]]
- Estructura del modelo relacional
- Claves: superkey, candidata, primaria, foránea
- Operaciones del modelo relacional
- Álgebra relacional vs. cálculo relacional

### [[Slide 04 - Pasaje MCD a MRD]]
- Reglas de transformación de entidades
- Transformación de relaciones 1:1, 1:N, M:N
- Transformación de relaciones n-arias
- Transformación de entidades débiles
- Transformación de generalizaciones

### [[Slide 05 - El Lenguaje SQL]]
- DDL: CREATE, ALTER, DROP
- DML: INSERT, UPDATE, DELETE
- Consultas: SELECT, WHERE, ORDER BY, GROUP BY
- Funciones de agregación
- Joins y subconsultas
- DCL: GRANT, REVOKE

### [[Slide 08.1 - Transacciones y Niveles de Aislamiento]]
- Concepto de transacción
- Propiedades ACID
- Anomalias por concurrencia
- Niveles de aislamiento
- SAVEPOINT y autocommit

---

## Prácticos (TPA)

### [[Índice de Prácticos]]
- [[TPA 1 - Reuniones]] - Modelado básico de entidades
- [[TPA 2 - Ventas]] - Clientes, productos, facturas
- [[TPA 3 - Ventas Mejorado]] - Proveedores, vendedores, zonas
- [[TPA 4 - Cuentas Corrientes]] - Cuentas, listas de precios
- [[TPA 5 - Caso Martilleros]] - Sistema legal, documentos
- [[TPA 6 - Turnos]] - Sistema de turnos clínica
- [[TPA 7 - Componentes de Seguridad]] - Usuarios, roles, permisos

---

## Material de Apoyo

### [[Glosario SQL]] - Sentencias y funciones SQL explicadas

---

## Fuentes

- **FUOC** - Universitat Oberta de Catalunya (capítulos de libro)
- **IUA** - Instituto Universitario Aeronáutico (presentaciones del Ing. Garcia Mattio)
