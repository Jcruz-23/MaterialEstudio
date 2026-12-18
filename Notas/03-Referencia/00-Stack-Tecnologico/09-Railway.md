---
title: Railway
aliases: [Deploy, PaaS, Hosting, Producción]
tags: [infraestructura, deploy, paas, cloud, stack]
type: referencia
date: 2026-08-07
status: activo
project: habit-tracker
dependencies: [docker, spring-boot]
---

# Railway

## Qué es

Railway es una plataforma PaaS (Platform as a Service) que permite deployar aplicaciones en la nube con un solo clic. Detecta el tipo de proyecto automáticamente, construye el contenedor y lo pone online.

> [!info] En palabras simples
> Railway es como "subir tu proyecto a internet" sin configurar servidores. Conectás tu repositorio de GitHub y Railway hace todo el resto.

## Para qué sirve en este proyecto

- **Deploy de la aplicación**: poner el Habit Tracker online para que cualquiera lo use
- **Base de datos PostgreSQL gestionada**: Railway provee una instancia de Postgres sin configuración
- **Dominio gratuito**: te da una URL como `habittracker.up.railway.app`
- **Variables de entorno**: configurar la BD y otros secrets desde la interfaz web
- **Logs y monitoreo**: ver errores y rendimiento en tiempo real

## Cómo se integra

| Componente | Integración |
|------------|-------------|
| [[08-Docker]] | Railway usa el `Dockerfile` para construir la imagen |
| [[01-Spring-Boot]] | La app Java corre dentro del contenedor en Railway |
| [[06-PostgreSQL]] | Railway provee un servicio de PostgreSQL vinculado |

```mermaid
graph LR
    GH[GitHub Repo] -->|push| R[Railway]
    R -->|build| D[Docker]
    D -->|deploy| A[App Online]
    R -->|provision| PG[(PostgreSQL)]
    A --> PG
```

## Ejemplo Mínimo

### Pasos para deployar

1. **Crear cuenta**: [railway.app](https://railway.app) con GitHub
2. **Nuevo proyecto**: "New Project" → "Deploy from GitHub repo"
3. **Seleccionar repo**: elegí tu repositorio del Habit Tracker
4. **Railway detecta**: automáticamente detecta el `Dockerfile`
5. **Agregar PostgreSQL**: "New" → "Database" → "PostgreSQL"
6. **Variables de entorno**: Railway las configura automáticamente
7. **Deploy**: Railway construye y despliega

### Variables de entorno en Railway

```
SPRING_PROFILES_ACTIVE=production
DATABASE_URL=${POSTGRES_URL}
```

> [!note] Railway provee
> Las variables `POSTGRES_URL`, `POSTGRES_USER`, `POSTGRES_PASSWORD` se generan automáticamente al agregar la BD.

### Configuración del perfil production en Spring

```properties
# application-production.properties
spring.datasource.url=${DATABASE_URL}
spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=false
```

### Comando para ver logs

```bash
# Instalar CLI de Railway
npm i -g @railway/cli

# Login
railway login

# Ver logs del proyecto
railway logs

# Variables de entorno
railway variables
```

### Costos

| Plan | Precio | Incluye |
|------|--------|---------|
| **Hobby** | Gratis | $5 de créditos/mes |
| **Pro** | $20/mes | Más créditos y features |

> [!tip] Para empezar
> El plan Hobby es suficiente para un proyecto de portfolio. Railway te da $5 de crédito gratis, que alcanza para una app pequeña con PostgreSQL.

> [!warning] Dormir la app
> En el plan Hobby, la app se "duerme" después de 30 min de inactividad. El primer request después de dormir tarda ~30s en despertar. Esto es normal en planes gratuitos.

## Archivos Relacionados

- [[08-Docker]] → Railway usa Docker para deployar
- [[01-Spring-Boot]] → La app que se deploya
- [[06-PostgreSQL]] → BD que Railway provee
- [[00-Stack-Tecnologico/00-Mapa-del-Stack|Volver al Mapa del Stack]]
