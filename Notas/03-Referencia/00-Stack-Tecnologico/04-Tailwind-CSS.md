---
title: Tailwind CSS
aliases: [Tailwind, CSS Utility-First]
tags: [frontend, css, diseño, responsive, stack]
type: referencia
date: 2026-08-07
status: activo
project: habit-tracker
dependencies: []
---

# Tailwind CSS

## Qué es

Tailwind CSS es un framework CSS "utility-first" que provee clases prediseñadas para estilizar elementos HTML directamente, sin crear archivos CSS separados ni escribir reglas personalizadas.

> [!info] En palabras simples
> En vez de escribir `.botón { color: blanco; padding: 10px; }`, escribís `<button class="text-white p-2">`. Las clases ya vienen definidas.

## Para qué sirve en este proyecto

- **Diseño responsive** de la interfaz (mobile, tablet, desktop)
- **Componentes visuales**: tarjetas de hábitos, botones, formularios
- **Estados visuales**: hover, focus, disabled
- **Iconografía** con Heroicons (integración nativa)
- **Modo oscuro** (opcional, fácil de implementar)

## Cómo se integra

| Componente | Integración |
|------------|-------------|
| [[02-Thymeleaf]] | Las plantillas Thymeleaf contienen clases de Tailwind directamente |
| [[03-HTMX]] | Los fragmentos HTML que HTMX inyecta mantienen el estilo con Tailwind |
| [[05-Chart.js]] | Tailwind puede estilizar los contenedores de los gráficos |

## Ejemplo Mínimo

### Instalación (vía CDN para desarrollo rápido)

```html
<!-- En layout.html -->
<script src="https://cdn.tailwindcss.com"></script>
```

### Tarjeta de hábito

```html
<div class="bg-white rounded-lg shadow-md p-6 hover:shadow-lg transition-shadow">
    <h3 class="text-lg font-semibold text-gray-800" th:text="${habit.name}">
        Nombre
    </h3>
    <p class="text-gray-600 mt-2" th:text="${habit.description}">
        Descripción
    </p>
    <div class="flex items-center mt-4">
        <span class="bg-green-100 text-green-800 text-sm font-medium px-3 py-1 rounded-full"
              th:text="${habit.streak} + ' días'">
            0 días
        </span>
    </div>
</div>
```

### Botón con estados

```html
<button class="bg-blue-500 hover:bg-blue-600 active:bg-blue-700
               text-white font-bold py-2 px-4 rounded
               focus:outline-none focus:ring-2 focus:ring-blue-400
               disabled:opacity-50 disabled:cursor-not-allowed">
    Completar
</button>
```

### Layout responsive

```html
<!-- Grid que cambia según el tamaño de pantalla -->
<div class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
    <!-- Cards de hábitos -->
</div>
```

### Clases más usadas en el proyecto

| Categoría | Clases | Uso |
|-----------|--------|-----|
| **Layout** | `flex`, `grid`, `gap-*`, `p-*`, `m-*` | Espaciado y disposición |
| **Tipografía** | `text-*`, `font-*`, `text-lg`, `text-sm` | Tamaños y peso de fuente |
| **Colores** | `bg-*`, `text-*`, `border-*` | Colores de fondo, texto, bordes |
| **Bordes** | `rounded`, `rounded-lg`, `shadow-*` | Bordes redondeados y sombras |
| **Estados** | `hover:`, `focus:`, `active:` | Estilos al interactuar |
| **Responsive** | `md:`, `lg:`, `sm:` | Cambios por tamaño de pantalla |

> [!tip] Personalización
> Podés personalizar colores, fuentes y espaciados editando `tailwind.config.js` o usando la etiqueta `<script>` con `tailwind.config` en el HTML.

## Archivos Relacionados

- [[02-Thymeleaf]] → Plantillas que usan las clases de Tailwind
- [[03-HTMX]] → Fragmentos HTML que mantienen el estilo
- [[05-Chart.js]] → Contenedores de gráficos estilizados
- [[00-Stack-Tecnologico/00-Mapa-del-Stack|Volver al Mapa del Stack]]
