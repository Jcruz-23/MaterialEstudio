---
tags: [architecture, decision, adr, frontend, ui]
aliases: [ADR-006, Frontend Agenda Semanal]
created: 2026-09-30
updated: 2026-09-30
status: done
decision: 1A,2A,3A,4B,5A,6A,7A,8A,9A,10B
---

# ADR-006: Decisiones Frontend para Agenda Semanal

## Contexto

Implementación de la **vista semanal** (grid 7 días × horas) con Drag & Drop, integración Pomodoro, responsive hybrid, y navegación como tab principal. Stack: Vanilla JS ES6 + Bootstrap 5.3 + SortableJS 1.15 + Chart.js.

## 10 Decisiones Críticas

| # | Área | Decisión | Opción | Justificación Clave |
|---|------|----------|--------|---------------------|
| **1** | **Grid Desktop** | **A) Tabla HTML nativa** | `<table>` + `<thead>` días, `<tbody>` filas 30min | Semántica, accesible, SortableJS nativo en `<tbody>`, patrón existente en `materias.js` vista tabla |
| **2** | **Granularidad** | **A) 30 minutos** | 7:00-23:00 = 32 filas | Estándar académico, altura manejable (~960px), buen equilibrio precisión/espacio |
| **3** | **Visual Bloques** | **A) Position absolute** | `top/height` calculados en JS | Pixel-perfect, overlap controlado, SortableJS compatible, flexible vs `rowspan` rígido |
| **4** | **Drag & Drop** | **B) Sortable global** | Un contenedor `.agenda-grid` | Mover **entre días** Y **cambiar hora** en un drag, `onEnd` → `PATCH /mover` |
| **5** | **Mobile (<768px)** | **A) Accordion por día** | Bootstrap Collapse (un día expandido) | Consistente con sidebar mobile, foco, cero deps, ya cargado |
| **6** | **Modal CRUD** | **A) Modal Bootstrap** | Reusa patrón `materias.js`/`tareas.js` | Consistencia total, `#modal-tarea` estructura, `bootstrap.Modal` API |
| **7** | **Pomodoro** | **A) Reusar `PomodoroModal`** | `pomodoro.iniciarParaBloque(bloque)` | Navega tab + preselecciona materia, cero código nuevo |
| **8** | **Estado UI** | **A) localStorage** | Scroll, día activo, filtros | Ya usado para tema en `app.js`, sobrevive reload |
| **9** | **Navegación** | **A) Nuevo tab sidebar** | Icono `fa-calendar-week`, 5º tab | Arquitectura 4 tabs → 5, peso igual a tareas/pomodoro |
| **10** | **Testing** | **B) Vitest + JSDOM** | Rápido, moderno, ESM nativo | Unit/integration en ms, mock SortableJS, DOM simulado |

## Alternativas Evaluadas (Resumen)

| # | Opción B | Opción C | Por qué no |
|---|----------|----------|------------|
| 1 | CSS Grid | Híbrido | Menos semántico, SortableJS menos natural |
| 2 | 15 min (64 filas) | 60 min (16 filas) | 15=demasiado denso, 60=pierde precisión 1.5h |
| 3 | `rowspan` celdas | Flexbox en celdas | `rowspan` rompe D&D, Flexbox pierde posición exacta |
| 4 | Sortable por columna | Sortable por fila | No permite mover entre días / cambiar hora |
| 5 | Tabs horizontales | Lista simple | Swipe problemático web, pierde contexto semanal |
| 6 | Side panel / Drawer | Inline editing | Rompe patrón modal, feedback visual pobre |
| 7 | Modal simplificado | Navegar a tab | Duplica lógica timer, tab ya hace A internamente |
| 8 | SessionStorage | URL Hash | Pierde estado al cerrar, overkill para UI interna |
| 9 | Sub-tab en Dashboard | Modal fullscreen | Escondido, rompe navegación SPA |
| 10 | Playwright E2E | Solo manual | Lento para unit, deuda técnica |

## Arquitectura de Archivos a Crear

```
src/main/resources/static/
├── js/
│   ├── agenda.js              # Entry point, estado, init, navegarA integration
│   ├── agenda-grid.js         # Grid semanal, render, SortableJS, D&D handlers
│   ├── agenda-form.js         # Modal crear/editar (Bootstrap Modal)
│   ├── agenda-api.js          # API calls (extends pattern api.js)
│   └── agenda-utils.js        # Helpers: time parsing, grid coords, localStorage
├── css/
│   └── agenda-grid.css        # Grid styles, responsive, dark mode, animations
```

## Integración con Código Existente

| Patrón | Archivo Referencia | Reutilizar en Agenda |
|--------|-------------------|---------------------|
| Clase feature + `window.agenda` | `materias.js`, `tareas.js` | `agenda.js` |
| API calls via `API.request()` | `api.js` | `agenda-api.js` |
| Modal Bootstrap + `bootstrap.Modal` | `materias.js`, `tareas.js` | `agenda-form.js` |
| SortableJS en `<tbody>` | `tareas.js` | `agenda-grid.js` |
| Toast via `Utils.mostrarToast()` | `utils.js`, `notificaciones.js` | `agenda.js` |
| Tema en `localStorage` | `app.js` L126, L167 | `agenda.js` |
| Navegación tabs en `App.navegarA()` | `app.js` L60-80 | `app.js` + `agenda.js` |

## Flujo Drag & Drop (SortableJS)

```javascript
// En agenda-grid.js
const grid = document.querySelector('.agenda-grid tbody');
Sortable.create(grid, {
    animation: 150,
    group: 'agenda-blocks',
    dragClass: 'sortable-drag',
    ghostClass: 'sortable-ghost',
    onEnd: async (evt) => {
        const bloqueId = evt.item.dataset.bloqueId;
        const newDay = evt.item.closest('td').dataset.day;      // LUNES..DOMINGO
        const newTime = evt.item.closest('tr').dataset.time;    // 12:00
        const newDuration = evt.item.dataset.duration;          // 30min units
        
        // Calcular nueva hora fin
        const newEnd = calculateEndTime(newTime, newDuration);
        
        // Validación preventiva (opcional, UX)
        const validacion = await AgendaAPI.validar(bloqueId, newDay, newTime, newEnd);
        if (!validacion.valido) {
            // Mostrar conflictos + sugerencias, revertir visual
            return revertDrag(evt);
        }
        
        // Confirmar en backend
        await AgendaAPI.mover(bloqueId, newDay, newTime, newEnd);
    }
});
```

## Integración Pomodoro (Click en Bloque)

```javascript
// En agenda-grid.js - handler click
function onBlockClick(bloque) {
    // Reusa PomodoroModal existente
    window.pomodoro.iniciarParaBloque({
        materiaId: bloque.materiaId,
        materiaNombre: bloque.materiaNombre,
        color: bloque.colorHex
    });
    // Internamente: app.navegarA('pomodoro') + pomodoro.seleccionarMateria()
}
```

## Responsive Breakpoints

| Breakpoint | Vista | Implementación |
|------------|-------|----------------|
| `≥992px` (lg) | Grid tabla completa 7 columnas | `.agenda-grid { display: table; }` |
| `768-991px` (md) | Grid 3 columnas + scroll horizontal | `@media { .agenda-grid { overflow-x: auto; } }` |
| `<768px` (sm) | **Accordion por día** (Bootstrap Collapse) | `.agenda-grid { display: none; } .agenda-accordion { display: block; }` |

## Testing Strategy (Vitest + JSDOM)

| Tipo | Qué Testear | Archivo |
|------|-------------|---------|
| **Unit** | `AgendaUtils`: time parsing, grid coords, localStorage | `agenda-utils.test.js` |
| **Unit** | `AgendaGrid`: render rows, position blocks, D&D events | `agenda-grid.test.js` |
| **Integration** | `AgendaForm`: modal open/close, validation, submit | `agenda-form.test.js` |
| **E2E (Playwright)** | Flujo completo: crear → drag → click pomodoro → eliminar | `agenda.e2e.test.js` |

## Referencias
- [[07-Features/agenda-semanal/spec]] - Spec funcional
- [[07-Features/agenda-semanal/frontend-plan]] - Plan implementación Fases 2-6
- [[07-Features/agenda-semanal/backend-api]] - Endpoints Fase 1
- [[02-Arquitectura/decisions/005-agenda-semanal-modelo-datos]] - Decisiones backend
- [[04-Frontend/components/agenda-semanal]] - Componente detail