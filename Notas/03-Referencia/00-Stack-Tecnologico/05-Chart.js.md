---
title: Chart.js
aliases: [Charts, Gráficos, Visualización]
tags: [frontend, graficos, visualizacion, dataviz, stack]
type: referencia
date: 2026-08-07
status: activo
project: habit-tracker
dependencies: []
---

# Chart.js

## Qué es

Chart.js es una librería JavaScript para crear gráficos interactivos (barras, líneas, tortas, etc.) en el navegador. Usa HTML5 Canvas para renderizar los datos de forma visual.

> [!info] En palabras simples
> Chart.js es como "pintar gráficos" con datos. Le das un array de números y él dibuja un gráfico bonito en tu página.

## Para qué sirve en este proyecto

- **Gráfico de racha**: mostrar días consecutivos de cada hábito
- **Gráfico de progreso semanal**: completados vs pendientes
- **Gráfico de torta**: distribución de hábitos por categoría
- **Dashboard visual**: resumen rápido del estado de los hábitos

## Cómo se integra

| Componente | Integración |
|------------|-------------|
| [[02-Thymeleaf]] | Los datos se inyectan en el `<script>` desde Thymeleaf |
| [[04-Tailwind-CSS]] | Los contenedores de los gráficos se estilizan con Tailwind |
| [[01-Spring-Boot]] | El controller provee los datos en formato JSON para Chart.js |

```mermaid
graph LR
    A[Spring Boot] -->|JSON data| B[Thymeleaf]
    B -->|Inyecta en script| C[Chart.js]
    C -->|Renderiza| D[Canvas en browser]
```

## Ejemplo Mínimo

### Instalación (vía CDN)

```html
<script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
```

### Gráfico de barras - Hábitos completados por día

```html
<div class="w-full max-w-2xl mx-auto">
    <canvas id="weeklyChart"></canvas>
</div>

<script th:inline="javascript">
    // Datos inyectados desde Spring Boot vía Thymeleaf
    /*<![CDATA[*/
    const completedData = [[${weeklyCompleted}]];
    const pendingData = [[${weeklyPending}]];
    /*]]>*/

    const ctx = document.getElementById('weeklyChart').getContext('2d');
    new Chart(ctx, {
        type: 'bar',
        data: {
            labels: ['Lun', 'Mar', 'Mié', 'Jue', 'Vie', 'Sáb', 'Dom'],
            datasets: [{
                label: 'Completados',
                data: completedData,
                backgroundColor: 'rgba(34, 197, 94, 0.7)',
                borderColor: 'rgb(34, 197, 94)',
                borderWidth: 1
            }, {
                label: 'Pendientes',
                data: pendingData,
                backgroundColor: 'rgba(239, 68, 68, 0.7)',
                borderColor: 'rgb(239, 68, 68)',
                borderWidth: 1
            }]
        },
        options: {
            responsive: true,
            scales: {
                y: {
                    beginAtZero: true
                }
            }
        }
    });
</script>
```

### Gráfico de línea - Racha de un hábito

```html
<canvas id="streakChart"></canvas>

<script>
    new Chart(document.getElementById('streakChart'), {
        type: 'line',
        data: {
            labels: ['Ene', 'Feb', 'Mar', 'Abr', 'May', 'Jun'],
            datasets: [{
                label: 'Días completados',
                data: [20, 22, 18, 25, 28, 30],
                borderColor: 'rgb(59, 130, 246)',
                tension: 0.3,
                fill: true,
                backgroundColor: 'rgba(59, 130, 246, 0.1)'
            }]
        }
    });
</script>
```

### Tipos de gráficos disponibles

| Tipo | Uso en el proyecto |
|------|-------------------|
| `bar` | Comparar hábitos completados vs pendientes por día |
| `line` | Mostrar evolución de una racha en el tiempo |
| `doughnut` | Distribución de hábitos por categoría |
| `radar` | Radar de rendimiento general |
| `pie` | Porcentaje de cumplimiento global |

> [!tip] Actualización dinámica
> Podés combinar Chart.js con [[03-HTMX]] para actualizar gráficos sin recargar la página. El endpoint devuelve JSON y Chart.js actualiza el canvas.

## Archivos Relacionados

- [[02-Thymeleaf]] → Inyecta datos en el script de Chart.js
- [[04-Tailwind-CSS]] → Estiliza el contenedor del gráfico
- [[01-Spring-Boot]] → Provee los datos en formato JSON
- [[00-Stack-Tecnologico/00-Mapa-del-Stack|Volver al Mapa del Stack]]
