---
tags: [feature, spec, agenda-semanal]
aliases: [Feature Agenda Semanal, Spec Agenda]
created: 2026-09-30
updated: 2026-09-30
status: done
---

# Spec Funcional: Agenda Semanal

## Historia de Usuario

> **Como** estudiante universitario  
> **Quiero** ver mi semana académica organizada en una grilla visual (Lunes a Domingo) con bloques de materias por día y hora  
> **Para** planificar mi tiempo de estudio, verme las clases de un vistazo y acceder rápido al Pomodoro de cada materia

---

## Criterios de Aceptación (Given-When-Then)

### ESC-001: Ver agenda semanal vacía
- **Given** el usuario no tiene bloques horarios configurados
- **When** navega a la tab "Agenda"
- **Then** ve una grilla semanal (Lun-Dom) con franjas horarias 7:00-23:00 cada 30 min
- **And** la grilla está vacía salvo headers
- **And** ve botón "Nuevo Bloque" para crear el primero

### ESC-002: Crear bloque horario
- **Given** el usuario está en la tab Agenda
- **When** hace click en "Nuevo Bloque" o click en celda vacía
- **Then** se abre modal con formulario: Materia (select), Día (select Lun-Dom), Hora inicio/fin (time inputs), Aula (opcional)
- **When** selecciona materia → el color del header del modal cambia al color de la materia
- **When** completa y guarda
- **Then** el bloque aparece en la grilla en la posición correcta, coloreado con el color de la materia
- **And** muestra tooltip al hover: "Materia · Hora · Aula"

### ESC-003: Drag & Drop mover bloque
- **Given** existen bloques en la grilla
- **When** arrastra un bloque a otra celda (diferente día y/o hora)
- **Then** durante el drag ve sombra del bloque y zona de drop válida/inválida (verde/rojo)
- **When** suelta en zona válida
- **Then** llama `PATCH /api/agenda/bloques/{id}/mover` con nueva posición
- **And** el bloque se anima a su nueva posición
- **When** suelta en zona inválida (solapamiento)
- **Then** muestra toast error + modal con conflictos y huecos sugeridos
- **And** el bloque vuelve a su posición original (revert)

### ESC-004: Validación preventiva solapamiento
- **Given** el usuario arrastra un bloque sobre zona con conflicto
- **When** hover sobre zona con conflicto
- **Then** la zona se marca roja y tooltip muestra "Conflicto con Física 12:00-14:00"
- **And** al lado aparecen huecos libres sugeridos en verde ("Disponible: 14:00-16:00")

### ESC-005: Click en bloque → Pomodoro
- **Given** hay bloques en la grilla
- **When** hace click en un bloque (no drag)
- **Then** navega a tab "Pomodoro"
- **And** la materia del bloque queda preseleccionada en el selector de materia
- **And** el timer muestra configuración por defecto de esa materia

### ESC-006: Editar bloque
- **Given** existe un bloque
- **When** hace doble click o click en ícono editar del tooltip
- **Then** se abre modal pre-llenado con datos del bloque
- **When** modifica y guarda
- **Then** valida solapamiento (excluyendo el propio bloque)
- **And** actualiza en grilla

### ESC-007: Eliminar bloque (soft delete)
- **Given** existe un bloque
- **When** click en ícono eliminar → confirma
- **Then** llama `DELETE /api/agenda/bloques/{id}` (soft delete: `activo=false`)
- **And** bloque desaparece de grilla
- **And** toast "Bloque eliminado"

### ESC-008: Vista Mobile (Accordion)
- **Given** viewport < 768px
- **When** navega a Agenda
- **Then** ve lista de días (Lunes, Martes...) como accordion Bootstrap
- **When** expande "Lunes"
- **Then** ve bloques de ese día como cards verticales con hora, materia coloreada, aula
- **And** puede swipe/click para cambiar de día

### ESC-009: Persistencia estado UI
- **Given** el usuario hace scroll, expande día mobile, filtra por materia
- **When** recarga la página (F5) o cierra y abre app al día siguiente
- **Then** la grilla mantiene scroll position, día expandido (mobile), filtros activos

### ESC-010: Filtro por materia
- **Given** hay bloques de múltiples materias
- **When** selecciona una materia en dropdown filtro (header grilla)
- **Then** solo muestra bloques de esa materia (gris resto o hide)
- **And** botón "Limpiar filtro" restaura vista completa

---

## Casos Borde

| Caso | Regla de Negocio |
|------|------------------|
| Bloque cruza medianoche | ❌ No permitido (validar `inicio < fin` mismo día) |
| Bloque 0 min duración | ❌ Rechazar (`inicio == fin`) |
| Materia desactivada (soft delete) | ❌ No permitir crear bloques para materias inactivas |
| Cambio color materia | ✅ Actualiza vista reactivamente (color viene de API) |
| Solapamiento misma materia | ✅ Permitido? → **NO** (validar siempre, incluso misma materia) |
| Día festivo / semana irregular | ⏳ Fase 2: excepciones puntuales (override) |
| Zona horaria | ✅ App local (Argentina) - `America/Argentina/Buenos_Aires` ya configurado en backend |
| Múltiples bloques mismo día/hora distinta | ✅ Permitido (ej: Física 8-10 y 14-16 mismo día) |
| Bloque sin materia asignada | ❌ Obligatorio (FK not null) |

---

## Reglas de Validación (Backend + Frontend)

### Backend (`AgendaServiceImpl.validarNoSolapamiento`)
```java
// Query: SELECT * FROM bloques_horario 
// WHERE materia_id = ? AND dia_semana = ? 
// AND activo = true 
// AND hora_inicio < ? AND hora_fin > ?
// Excluir bloqueId si es actualización
```

### Frontend (Preventivo)
- `GET /api/agenda/bloques/validar?materiaId=&diaSemana=&horaInicio=&horaFin=`
- Retorna: `{valido: true/false, conflictos: [...], sugerencias: [...]}`
- UI: zona drop verde/roja + tooltip con huecos libres

---

## Integraciones

| Feature | Integración |
|---------|-------------|
| **Materias** | Select en modal usa `GET /api/materias` (solo activas). Color viene de `materia.color` |
| **Pomodoro** | Click bloque → `window.pomodoro.iniciarParaBloque({materiaId, nombre, color})` |
| **Tareas** | ⏳ Fase 3: tooltip muestra tareas pendientes de esa materia |
| **Estadísticas** | ⏳ Fase 4: "Horas planificadas vs reales" comparando agenda vs Pomodoro completados |
| **Notificaciones** | ⏳ Fase 5: Recordatorio 10 min antes (NativeNotification) |
| **Export** | ⏳ Fase 6: Exportar agenda a ICS (iCal) / CSV |

---

## Métricas de Éxito (KPIs)

| Métrica | Target |
|---------|--------|
| Tiempo crear primer bloque | < 30 seg |
| Tiempo mover bloque (D&D) | < 2 seg (percibido instantáneo) |
| Tasa éxito drag & drop (sin revert) | > 90% |
| Uso click → Pomodoro | > 40% de clicks en bloques |
| Retención día 7 | > 60% usuarios que crearon ≥1 bloque |

---

## Referencias
- [[02-Arquitectura/decisions/005-agenda-semanal-modelo-datos]] - Decisiones backend (1A,2A,3C)
- [[02-Arquitectura/decisions/006-frontend-agenda-semanal]] - Decisiones frontend (1A-10B)
- [[07-Features/agenda-semanal/backend-api]] - Endpoints detalle
- [[07-Features/agenda-semanal/frontend-plan]] - Fases 2-6 implementación