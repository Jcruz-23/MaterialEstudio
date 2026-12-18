---
title: PostgreSQL
aliases: [Postgres, BD Producción]
tags: [database, sql, produccion, persistencia, stack]
type: referencia
date: 2026-08-07
status: activo
project: habit-tracker
dependencies: [spring-boot]
---

# PostgreSQL

## Qué es

PostgreSQL es un sistema de base de datos relacional open source. Almacena datos en tablas con relaciones entre ellas, y soporta consultas SQL complejas, transacciones, e integridad referencial.

> [!info] En palabras simples
> PostgreSQL es como una "hoja de cálculo gigante" pero con reglas estrictas: cada columna tiene un tipo de dato, las filas se relacionan entre tablas, y no podés guardar basura.

## Para qué sirve en este proyecto

- **Almacenar usuarios** (registro, login)
- **Guardar hábitos** de cada usuario
- **Registrar completados** (qué hábito se completó en qué fecha)
- **Calcular rachas** con consultas SQL eficientes
- **Base de datos del servidor** en producción (cuando el proyecto esté online)

## Cómo se integra

| Componente | Integración |
|------------|-------------|
| [[01-Spring-Boot]] | Spring Data JPA se conecta a PostgreSQL mediante configuración |
| [[08-Docker]] | PostgreSQL corre como servicio en Docker Compose |
| [[09-Railway]] | Railway provee una instancia de PostgreSQL gestionada |
| [[07-H2]] | Se usa H2 en desarrollo para no necesitar PostgreSQL local |

```mermaid
graph LR
    SB[Spring Boot] -->|JPA/Hibernate| PG[(PostgreSQL)]
    D[Docker] -->|servicio| PG
    R[Railway] -->|proviene| PG
```

## Ejemplo Mínimo

### Configuración en `application-production.properties`

```properties
# PostgreSQL en producción
spring.datasource.url=jdbc:postgresql://localhost:5432/habitdb
spring.datasource.username=habit_user
spring.datasource.password=${DB_PASSWORD}

# JPA
spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=false
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
```

### Entidad JPA

```java
@Entity
@Table(name = "habits")
public class Habit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String description;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @OneToMany(mappedBy = "habit", cascade = CascadeType.ALL)
    private List<Completion> completions = new ArrayList<>();
}
```

### Docker Compose para desarrollo local

```yaml
services:
  postgres:
    image: postgres:16-alpine
    environment:
      POSTGRES_DB: habitdb
      POSTGRES_USER: habit_user
      POSTGRES_PASSWORD: password
    ports:
      - "5432:5432"
    volumes:
      - pgdata:/var/lib/postgresql/data

volumes:
  pgdata:
```

### Consulta JPA Repository

```java
public interface HabitRepository extends JpaRepository<Habit, Long> {

    // Encontrar todos los hábitos de un usuario
    List<Habit> findByUserId(Long userId);

    // Contar completados de un hábito
    @Query("SELECT COUNT(c) FROM Completion c WHERE c.habit.id = :habitId")
    long countCompletionsByHabitId(@Param("habitId") Long habitId);
}
```

> [!warning] Diferencia con H2
> En desarrollo usás [[07-H2]] (memoria). En producción usás PostgreSQL (disco persistente). La configuración se cambia con **perfiles de Spring**.

## Archivos Relacionados

- [[01-Spring-Boot]] → Framework que conecta a la BD
- [[07-H2]] → Base de datos alternativa para desarrollo
- [[08-Docker]] → Contenedor que ejecuta PostgreSQL
- [[09-Railway]] → Proveedor de PostgreSQL en la nube
- [[00-Stack-Tecnologico/00-Mapa-del-Stack|Volver al Mapa del Stack]]
