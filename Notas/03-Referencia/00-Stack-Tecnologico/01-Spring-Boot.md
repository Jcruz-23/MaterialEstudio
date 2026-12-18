---
title: Spring Boot
aliases: [SpringBoot, Spring Boot Framework]
tags: [backend, framework, java, spring, stack]
type: referencia
date: 2026-08-07
status: activo
project: habit-tracker
dependencies: []
---

# Spring Boot

## Qué es

Spring Boot es un framework de Java que simplifica la creación de aplicaciones web y APIs. Elimina la configuración manual de Spring y permite arrancar un servidor web embebido con una sola línea de comando.

> [!info] En palabras simples
> Spring Boot es como una "caja de herramientas" que te da todo listo para crear un servidor web en Java, sin configurar cada pieza por separado.

## Para qué sirve en este proyecto

- **API REST** para operaciones CRUD de hábitos
- **Lógica de negocio**: validar datos, calcular rachas, gestionar usuarios
- **Conexión a bases de datos**: H2 en desarrollo, PostgreSQL en producción
- **Servidor embebido**: Tomcat incluido, sin necesidad de instalar nada externo

## Cómo se integra

| Componente | Integración |
|------------|-------------|
| [[02-Thymeleaf]] | Spring Boot incluye soporte nativo para Thymeleaf como motor de plantillas |
| [[03-HTMX]] | Spring Boot sirve los endpoints que HTMX consume vía AJAX |
| [[07-H2]] / [[06-PostgreSQL]] | Spring Data JPA gestiona la conexión a ambas bases de datos |
| [[08-Docker]] | Spring Boot genera un JAR ejecutable que corre en el contenedor |

## Ejemplo Mínimo

### Estructura del proyecto

```
src/main/java/com/habittracker/
├── HabitTrackerApplication.java    ← Punto de entrada
├── controller/
│   └── HabitController.java        ← Endpoints HTTP
├── model/
│   └── Habit.java                  ← Entidad de datos
├── repository/
│   └── HabitRepository.java        ← Acceso a BD
└── service/
    └── HabitService.java           ← Lógica de negocio
```

### Archivo `pom.xml` (dependencias esenciales)

```xml
<dependencies>
    <!-- Web + Thymeleaf -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-web</artifactId>
    </dependency>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-thymeleaf</artifactId>
    </dependency>

    <!-- JPA + Base de datos -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-data-jpa</artifactId>
    </dependency>
    <dependency>
        <groupId>com.h2database</groupId>
        <artifactId>h2</artifactId>
        <scope>runtime</scope>
    </dependency>

    <!-- PostgreSQL (solo en perfil production) -->
    <dependency>
        <groupId>org.postgresql</groupId>
        <artifactId>postgresql</artifactId>
        <scope>runtime</scope>
    </dependency>
</dependencies>
```

### Controller básico

```java
@Controller
public class HabitController {

    private final HabitService habitService;

    public HabitController(HabitService habitService) {
        this.habitService = habitService;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("habits", habitService.findAll());
        return "index";
    }
}
```

### Configuración (`application.properties`)

```properties
# Puerto del servidor
server.port=8080

# Base de datos desarrollo (H2)
spring.datasource.url=jdbc:h2:mem:habitdb
spring.h2console.enabled=true
```

> [!tip] Consejo
> Spring Boot detecta automáticamente qué dependencias tenés en `pom.xml` y configura todo solo. No necesitás XML de configuración como en Spring tradicional.

## Archivos Relacionados

- [[02-Thymeleaf]] → Motor de plantillas que usa Spring Boot
- [[07-H2]] → Base de datos de desarrollo
- [[06-PostgreSQL]] → Base de datos de producción
- [[00-Stack-Tecnologico/00-Mapa-del-Stack|Volver al Mapa del Stack]]
