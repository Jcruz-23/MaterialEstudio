---
tags: [meta, config, vault]
aliases: [Vault Config, Configuración Vault]
created: 2026-09-30
updated: 2026-09-30
---

# Configuración del Vault OKtask

## Convenciones de Naming

| Elemento | Convención | Ejemplo |
|----------|------------|---------|
| Archivos | `kebab-case.md` | `agenda-semanal-modelo-datos.md` |
| Carpetas | `kebab-case` | `02-Arquitectura/decisions` |
| Tags | `#categoria/subcategoria` | `#feature/agenda-semanal`, `#layer/domain` |
| Frontmatter | YAML obligatorio | Ver template abajo |
| Wikilinks | `[[ruta/relativa]]` | `[[02-Arquitectura/decisions/005-agenda-semanal-modelo-datos]]` |

## Estructura de Frontmatter Obligatorio

```yaml
---
tags: [categoria, subcategoria, estado]
aliases: [Nombre Alternativo 1, Nombre Alternativo 2]
created: YYYY-MM-DD
updated: YYYY-MM-DD
status: [draft, review, done, deprecated]
decision: [si aplica, ej: 1A, 2A, 3A...]
---
```

## Tags Estándar

### Por Capa (Layer)
- `#layer/domain` - Capa de dominio
- `#layer/application` - Capa de aplicación
- `#layer/infrastructure` - Capa de infraestructura
- `#layer/frontend` - Capa frontend

### Por Tipo
- `#type/adr` - Architecture Decision Record
- `#type/spec` - Especificación funcional
- `#type/plan` - Plan de implementación
- `#type/api` - Documentación API
- `#type/testing` - Estrategia de testing

### Por Feature
- `#feature/agenda-semanal`
- `#feature/materias`
- `#feature/tareas`
- `#feature/pomodoro`
- `#feature/estadisticas`
- `#feature/actualizaciones`

### Por Estado
- `#status/draft` - Borrador
- `#status/review` - En revisión
- `#status/done` - Completado
- `#status/deprecated` - Obsoleto

### Por Prioridad
- `#priority/high`
- `#priority/medium`
- `#priority/low`

## Plantillas Obsidian

### Template: ADR (Architecture Decision Record)
```markdown
---
tags: [architecture, decision, adr]
aliases: [ADR-XXX Título]
created: {{date:YYYY-MM-DD}}
updated: {{date:YYYY-MM-DD}}
status: draft
decision: X
---

# ADR-XXX: Título de la Decisión

## Contexto
¿Qué situación nos obliga a tomar esta decisión?

## Decisión
¿Qué se decide? (ej: "Usar tabla separada para BloqueHorario")

## Alternativas Consideradas
| Opción | Pros | Contras |
|--------|------|---------|
| A) ... | ... | ... |
| B) ... | ... | ... |

## Consecuencias
### Positivas
- ...

### Negativas
- ...

### Riesgos
- ...

## Referencias
- [[Wikilink a spec relacionada]]
- Link a PR/Issue
```

### Template: Feature Spec
```markdown
---
tags: [feature, spec]
aliases: [Feature: Nombre]
created: {{date:YYYY-MM-DD}}
updated: {{date:YYYY-MM-DD}}
status: draft
---

# Feature: Nombre

## Historia de Usuario
> Como **[rol]**  
> Quiero **[acción]**  
> Para **[beneficio]**

## Criterios de Aceptación (Given-When-Then)
### Escenario 1: ...
- **Given** ...
- **When** ...
- **Then** ...

## Casos Borde
| Caso | Regla de Negocio |
|------|------------------|
| ...  | ...              |

## Decisiones Técnicas
- [[02-Arquitectura/decisions/XXX-decision-backend]]
- [[02-Arquitectura/decisions/XXX-decision-frontend]]

## API Endpoints
| Método | Endpoint | Descripción |
|--------|----------|-------------|

## Referencias
- [[07-Features/nombre-feature/backend-api]]
- [[07-Features/nombre-feature/frontend-plan]]
```

## Plugins Recomendados (Community)

| Plugin | Propósito |
|--------|-----------|
| **Dataview** | Queries dinámicas (listar ADRs, features, tasks) |
| **Templater** | Templates avanzados con JavaScript |
| **Calendar** | Navegación por fecha (changelog, daily notes) |
| **Kanban** | Tablero de tareas por feature |
| **Excalidraw** | Diagramas arquitectura, wireframes |
| **Git** | Ver historial, blame, diff en vault |
| **Tag Wrangler** | Gestionar tags masivamente |

## Dataview Queries Útiles

### Listar todos los ADRs
```dataview
TABLE decision, status, created
FROM #type/adr
SORT created DESC
```

### Listar features por estado
```dataview
TABLE status, updated
FROM #type/spec
GROUP BY status
```

### Changelog automático
```dataview
LIST updated
FROM #type/changelog
SORT updated DESC
LIMIT 20
```