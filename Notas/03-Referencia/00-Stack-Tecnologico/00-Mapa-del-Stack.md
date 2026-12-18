---
title: Mapa del Stack Tecnológico - Habit Tracker
aliases: [Stack Tecnológico, Tech Stack, Arquitectura]
tags: [stack, arquitectura, referencia, MOC]
type: MOC
date: 2026-08-07
status: activo
project: habit-tracker
---

# Mapa del Stack Tecnológico

## Arquitectura General

```mermaid
graph TB
    subgraph "Frontend"
        T[Tailwind CSS] --> H[HTMX]
        H --> TH[Thymeleaf]
        CJ[Chart.js]
    end

    subgraph "Backend"
        SB[Spring Boot]
        TH --> SB
        H --> SB
    end

    subgraph "Base de Datos"
        H2[H2 - Desarrollo]
        PG[PostgreSQL - Producción]
        SB --> H2
        SB --> PG
    end

    subgraph "Infraestructura"
        D[Docker] --> R[Railway]
        R --> SB
    end
```

## Componentes del Stack

### Backend
| Componente | Función principal | Estado |
|------------|-------------------|--------|
| [[01-Spring-Boot]] | Framework Java para APIs y lógica de negocio | ✅ |
| [[02-Thymeleaf]] | Motor de plantillas HTML para renderizado server-side | ✅ |

### Frontend
| Componente | Función principal | Estado |
|------------|-------------------|--------|
| [[03-HTMX]] | Actualizaciones dinámicas sin JavaScript complejo | ✅ |
| [[04-Tailwind-CSS]] | Framework CSS utility-first para diseño responsive | ✅ |
| [[05-Chart.js]] | Librería para gráficos y visualización de datos | ✅ |

### Base de Datos
| Componente | Función principal | Estado |
|------------|-------------------|--------|
| [[07-H2]] | Base de datos embebida para desarrollo local | ✅ |
| [[06-PostgreSQL]] | Base de datos relacional para producción | ✅ |

### Infraestructura
| Componente | Función principal | Estado |
|------------|-------------------|--------|
| [[08-Docker]] | Contenedores para estandarizar el entorno | ✅ |
| [[09-Railway]] | Plataforma PaaS para deploy en la nube | ✅ |

## Diagrama de Flujo de Datos

```mermaid
sequenceDiagram
    participant U as Usuario
    participant B as Browser
    participant SB as Spring Boot
    participant DB as Base de Datos

    U->>B: Interacción (click, formulario)
    B->>SB: Request HTTP (HTMX)
    SB->>DB: Query JPA/Hibernate
    DB-->>SB: Resultado
    SB-->>B: HTML parcial (Thymeleaf)
    B-->>U: Actualización visual
```

## Ruta de Aprendizaje Sugerida

> [!tip] Orden recomendado
> 1. [[01-Spring-Boot]] → Base del backend
> 2. [[02-Thymeleaf]] → Renderizado de páginas
> 3. [[03-HTMX]] → Interactividad sin JS
> 4. [[04-Tailwind-CSS]] → Diseño visual
> 5. [[07-H2]] → Persistencia local
> 6. [[05-Chart.js]] → Visualización de datos
> 7. [[08-Docker]] → Entorno estandarizado
> 8. [[06-PostgreSQL]] → Base de datos productiva
> 9. [[09-Railway]] → Deploy en nube

## Notas Relacionadas

- [[00-MOC-Proyectos|Volver al MOC Principal]]
- [[01-Habit-Tracker/00-MOC-Habit-Tracker|Habit Tracker - Proyecto]]
- [[02-BondiTracker/00-MOC-BondiTracker|BondiTracker - Análisis]]
