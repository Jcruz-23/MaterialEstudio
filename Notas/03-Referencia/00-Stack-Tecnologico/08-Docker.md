---
title: Docker
aliases: [Contenedores, Docker Compose, Containers]
tags: [infraestructura, contenedores, devops, docker, stack]
type: referencia
date: 2026-08-07
status: activo
project: habit-tracker
dependencies: [spring-boot]
---

# Docker

## Qué es

Docker es una plataforma que empaqueta aplicaciones en "contenedores": unidades estandarizadas que incluyen todo lo necesario para ejecutar el código (código, dependencias, sistema operativo). Funciona igual en cualquier computadora.

> [!info] En palabras simples
> Docker es como una "caja" que contiene tu aplicación y todo lo que necesita. Si funciona en tu máquina, funciona en cualquier otra.

## Para qué sirve en este proyecto

- **Entorno de desarrollo uniforme**: todos los desarrolladores usan la misma configuración
- **Ejecutar PostgreSQL** sin instalarlo en tu máquina
- **Deploy consistente**: el contenedor que corre local es el mismo que en producción
- **Docker Compose**: orquestar múltiples servicios (app + BD) con un solo comando

## Cómo se integra

| Componente | Integración |
|------------|-------------|
| [[01-Spring-Boot]] | Se genera un JAR que se ejecuta dentro del contenedor |
| [[06-PostgreSQL]] | PostgreSQL corre como servicio en Docker Compose |
| [[09-Railway]] | Railway construye el contenedor desde el Dockerfile |

```mermaid
graph TB
    subgraph "Docker Compose"
        subgraph "Contenedor 1"
            SB[Spring Boot App]
        end
        subgraph "Contenedor 2"
            PG[(PostgreSQL)]
        end
    end
    SB --> PG
```

## Ejemplo Mínimo

### Dockerfile para Spring Boot

```dockerfile
# Build stage
FROM eclipse-temurin:21-jdk AS build
WORKDIR /app
COPY . .
RUN ./mvnw clean package -DskipTests

# Runtime stage
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
```

### docker-compose.yml

```yaml
version: '3.8'

services:
  app:
    build: .
    ports:
      - "8080:8080"
    environment:
      - SPRING_PROFILES_ACTIVE=production
      - DB_URL=jdbc:postgresql://postgres:5432/habitdb
      - DB_USERNAME=habit_user
      - DB_PASSWORD=password
    depends_on:
      - postgres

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

### Comandos esenciales

```bash
# Arrancar todo (app + BD)
docker compose up

# Arrancar en background
docker compose up -d

# Ver logs
docker compose logs -f app

# Parar todo
docker compose down

# Reconstruir después de cambios
docker compose up --build

# Entrar al contenedor de la app
docker exec -it habittracker-app-1 bash
```

### Estructura de archivos

```
proyecto/
├── Dockerfile
├── docker-compose.yml
├── pom.xml
└── src/
```

> [!tip] Para desarrollar
> Si solo necesitás PostgreSQL, arrancalo con Docker y tu app corre normal con `./mvnw spring-boot:run`. No necesitás containerizar la app en desarrollo.

## Archivos Relacionados

- [[01-Spring-Boot]] → La app que se containeriza
- [[06-PostgreSQL]] → Servicio de BD en Docker Compose
- [[09-Railway]] → Deploy basado en Docker
- [[00-Stack-Tecnologico/00-Mapa-del-Stack|Volver al Mapa del Stack]]
