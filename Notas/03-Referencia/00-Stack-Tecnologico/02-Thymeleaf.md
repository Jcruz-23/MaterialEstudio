---
title: Thymeleaf
aliases: [Motor de Plantillas, Server-Side Templates]
tags: [frontend, plantillas, html, server-side, stack]
type: referencia
date: 2026-08-07
status: activo
project: habit-tracker
dependencies: [spring-boot]
---

# Thymeleaf

## Qué es

Thymeleaf es un motor de plantillas HTML que se ejecuta en el servidor. Permite insertar datos dinámicos en páginas HTML usando expresiones especiales, sin escribir JavaScript para el renderizado inicial.

> [!info] En palabras simples
> Thymeleaf es como "llenar un formulario HTML" con datos del servidor. El HTML sale del servidor ya completo con la información.

## Para qué sirve en este proyecto

- **Renderizar la lista de hábitos** del usuario
- **Mostrar estadísticas** (racha actual, porcentaje de cumplimiento)
- **Crear formularios** para agregar/editar/eliminar hábitos
- **Generar la página de login/registro**

## Cómo se integra

| Componente | Integración |
|------------|-------------|
| [[01-Spring-Boot]] | Spring Boot incluye Thymeleaf como dependencia y configura el motor automáticamente |
| [[03-HTMX]] | Thymeleaf genera el HTML que HTMX envía al browser como respuesta parcial |
| [[04-Tailwind-CSS]] | Las plantillas Thymeleaf contienen clases de Tailwind para el diseño |

## Ejemplo Mínimo

### Plantilla base (`layout.html`)

```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head>
    <link href="/css/tailwind.css" rel="stylesheet">
</head>
<body>
    <div th:replace="~{fragments/header :: header}"></div>
    <main th:replace="${content}">Contenido principal</main>
</body>
</html>
```

### Mostrar lista de hábitos (`index.html`)

```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<body>
    <h1>Mis Hábitos</h1>

    <!-- Iterar sobre la lista de hábitos -->
    <div th:each="habit : ${habits}" class="p-4 border rounded">
        <h2 th:text="${habit.name}">Nombre del hábito</h2>
        <p th:text="${habit.description}">Descripción</p>
        <span th:text="${habit.streak} + ' días'">0 días</span>
    </div>

    <!-- Mostrar mensaje si no hay hábitos -->
    <div th:if="${#lists.isEmpty(habits)}">
        <p>No tenés hábitos registrados. ¡Agregá uno!</p>
    </div>
</body>
</html>
```

### Formulario para agregar hábito

```html
<form th:action="@{/habits}" method="post" th:object="${habit}">
    <input type="text" th:field="*{name}" placeholder="Nombre del hábito">
    <input type="text" th:field="*{description}" placeholder="Descripción">
    <button type="submit">Agregar</button>
</form>
```

### Expresiones Thymeleaf más usadas

| Expresión | Uso | Ejemplo |
|-----------|-----|---------|
| `${variable}` | Acceder a datos del model | `${habit.name}` |
| `th:text` | Insertar texto en el HTML | `<p th:text="${name}">` |
| `th:each` | Iterar sobre una lista | `th:each="h : ${habits}"` |
| `th:if` | Mostrar elemento condicionalmente | `th:if="${isAdmin}"` |
| `th:action` | URL del formulario | `th:action="@{/habits}"` |
| `th:field` | Vincular input con objeto | `th:field="*{name}"` |

> [!warning] Diferencia con HTMX
> Thymeleaf renderiza en el **servidor**. HTMX actualiza partes del DOM en el **cliente**. En este proyecto, Thymeleaf genera el HTML inicial y HTMX lo actualiza dinámicamente después.

## Archivos Relacionados

- [[01-Spring-Boot]] → Framework que integra Thymeleaf
- [[03-HTMX]] → Tecnología complementaria para interactividad
- [[04-Tailwind-CSS]] → Estilos aplicados en las plantillas
- [[00-Stack-Tecnologico/00-Mapa-del-Stack|Volver al Mapa del Stack]]
