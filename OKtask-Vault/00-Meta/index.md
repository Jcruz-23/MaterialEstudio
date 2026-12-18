---
tags: [meta, index, home]
aliases: [Home, Inicio, Mapa del Sitio]
created: 2026-09-30
updated: 2026-09-30
status: done
---

# 🏠 OKtask - Vault de Documentación

> **Gestor de tareas académicas con Pomodoro y análisis de minutos de estudio**
> 
> **Stack**: Spring Boot 3.3 + Java 21 + SQLite + Vanilla JS + Bootstrap 5
> 
> **Arquitectura**: Clean Architecture + DDD + Hexagonal (Ports & Adapters)

---

## 🗺️ Navegación Rápida

### 📋 **Proyecto**
- [[01-Proyecto/vision]] - Visión y objetivos
- [[01-Proyecto/roadmap]] - Roadmap general
- [[01-Proyecto/changelog]] - Historial de versiones

### 🏗️ **Arquitectura**
- [[02-Arquitectura/overview]] - Resumen general
- [[02-Arquitectura/domain-model]] - Modelo de dominio (Entidades, VOs, Aggregates)
- [[02-Arquitectura/tech-stack]] - Stack tecnológico completo
- **Decisiones (ADRs)** → [[02-Arquitectura/decisions]]

### ⚙️ **Backend**
- [[03-Backend/api-rest]] - API REST endpoints
- [[03-Backend/domain-layer]] - Capa de dominio
- [[03-Backend/application-layer]] - Casos de uso
- [[03-Backend/infrastructure-layer]] - JPA, Config, Security
- [[03-Backend/testing-strategy]] - Testing strategy

### 🎨 **Frontend**
- [[04-Frontend/architecture]] - SPA pattern, modules
- **Componentes** → [[04-Frontend/components]]
- [[04-Frontend/ui-patterns]] - Modals, Toasts, Forms, D&D
- [[04-Frontend/responsive]] - Breakpoints, Mobile/Desktop
- [[04-Frontend/assets]] - CSS, Libs CDN, Icons

### 🗄️ **Base de Datos**
- [[05-Base-de-Datos/schema]] - Esquema completo
- [[05-Base-de-Datos/migrations]] - Estrategia migraciones
- [[05-Base-de-Datos/queries]] - Queries complejas

### 🚀 **DevOps**
- [[06-DevOps/build-native]] - jpackage, scripts multiplataforma
- [[06-DevOps/ci-cd]] - GitHub Actions
- [[06-DevOps/versioning]] - Semver, version.json
- [[06-DevOps/deployment]] - Instaladores, auto-update

### ✨ **Features**
- [[07-Features/agenda-semanal/spec]] - **Agenda Semanal (EN DESARROLLO)**
- [[07-Features/agenda-semanal/backend-api]] - API implementada Fase 1
- [[07-Features/agenda-semanal/frontend-plan]] - Plan Fases 2-6
- [[07-Features/agenda-semanal/tech-decisions]] - 10 decisiones frontend

### 📚 **Referencia**
- [[99-Referencia/glossary]] - Glosario de términos
- [[99-Referencia/shortcuts]] - Atajos y comandos útiles
- [[99-Referencia/troubleshooting]] - Problemas comunes

---

## 📌 Decisiones Recientes (ADRs)

```dataview
TABLE decision, status, updated
FROM #type/adr
SORT updated DESC
LIMIT 10
```

---

## 🚀 Features Activas

```dataview
TABLE status, updated
FROM #type/spec
WHERE status != "done"
SORT updated DESC
```

---

## 📅 Últimos Cambios (Changelog)

```dataview
LIST updated
FROM #type/changelog
SORT updated DESC
LIMIT 10
```

---

## 🔗 Enlaces Externos

- **Repositorio**: https://github.com/jcruz2005/Oktask
- **Releases**: https://github.com/jcruz2005/Oktask/releases
- **Issues**: https://github.com/jcruz2005/Oktask/issues