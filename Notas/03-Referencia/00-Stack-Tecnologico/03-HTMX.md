---
title: HTMX
aliases: [Hypermedia Extensions, hx]
tags: [frontend, interactividad, ajax, hipermedia, stack]
type: referencia
date: 2026-08-07
status: activo
project: habit-tracker
dependencies: [spring-boot, thymeleaf]
---

# HTMX

## Qué es

HTMX es una librería JavaScript que permite crear interfaces interactivas usando solo atributos HTML, sin escribir código JavaScript. Envia peticiones AJAX y actualiza partes de la página con la respuesta del servidor.

> [!info] En palabras simples
> HTMX es como darle "superpoderes" al HTML. Con un atributo extra, un botón puede hacer una petición al servidor y actualizar solo una parte de la página sin recargar todo.

## Para qué sirve en este proyecto

- **Eliminar hábitos** sin recargar la página
- **Marcar hábitos como completados** el día de hoy
- **Cargar formularios dinámicamente** (modal para editar)
- **Actualizar estadísticas** en tiempo real después de una acción
- **Paginación** de la lista de hábitos

## Cómo se integra

| Componente | Integración |
|------------|-------------|
| [[01-Spring-Boot]] | HTMX envía peticiones a endpoints del controller de Spring |
| [[02-Thymeleaf]] | El servidor responde con HTML parcial generado por Thymeleaf |
| [[04-Tailwind-CSS]] | El HTML parcial contiene clases de Tailwind para mantener el diseño |

```mermaid
sequenceDiagram
    participant B as Browser
    participant SB as Spring Boot
    participant TH as Thymeleaf

    B->>SB: POST /habits/1/complete (hx-post)
    SB->>TH: Renderizar plantilla parcial
    TH-->>SB: HTML fragment
    SB-->>B: Devolver HTML parcial
    B->>B: hx-target="#stats" → Actualizar solo stats
```

## Ejemplo Mínimo

### Agregar HTMX al proyecto

```html
<!-- En layout.html o index.html -->
<script src="https://unpkg.com/htmx.org@2.0.4"></script>
```

### Botón para marcar hábito como completado

```html
<!-- Sin HTMX: necesitarías JavaScript -->
<!-- Con HTMX: solo atributos HTML -->
<button
    hx-post="/habits/${habit.id}/complete"
    hx-target="#habit-${habit.id}"
    hx-swap="innerHTML"
    class="bg-green-500 text-white px-4 py-2 rounded">
    ✓ Completar
</button>
```

### Eliminar hábito sin recargar

```html
<button
    hx-delete="/habits/${habit.id}"
    hx-confirm="¿Eliminar este hábito?"
    hx-target="closest div"
    hx-swap="outerHTML swap:1s"
    class="bg-red-500 text-white px-4 py-2 rounded">
    Eliminar
</button>
```

### Cargar formulario en modal

```html
<!-- Botón que abre modal -->
<button hx-get="/habits/new" hx-target="#modal" hx-swap="innerHTML">
    + Nuevo Hábito
</button>

<!-- Contenedor del modal (vacío inicialmente) -->
<div id="modal" class="hidden"></div>
```

### Atributos HTMX más usados

| Atributo | Función | Ejemplo |
|----------|---------|---------|
| `hx-get` | Petición GET | `hx-get="/habits"` |
| `hx-post` | Petición POST | `hx-post="/habits"` |
| `hx-put` | Petición PUT | `hx-put="/habits/1"` |
| `hx-delete` | Petición DELETE | `hx-delete="/habits/1"` |
| `hx-target` | Dónde insertar respuesta | `hx-target="#lista"` |
| `hx-swap` | Cómo insertar | `hx-swap="innerHTML"` |
| `hx-confirm` | Diálogo de confirmación | `hx-confirm="¿Seguro?"` |
| `hx-indicator` | Clase durante loading | `hx-indicator=".spinner"` |

> [!tip] Ventaja sobre JavaScript
> Con HTMX no necesitás `fetch()`, `XMLHttpRequest`, ni manejar DOM manualmente. Todo se declara en HTML. Es ideal si no sabés JavaScript pero sí sabés HTML.

## Archivos Relacionados

- [[01-Spring-Boot]] → Backend que responde a las peticiones HTMX
- [[02-Thymeleaf]] → Genera el HTML parcial que HTMX recibe
- [[04-Tailwind-CSS]] → Estilos en los fragmentos HTML
- [[00-Stack-Tecnologico/00-Mapa-del-Stack|Volver al Mapa del Stack]]
