---
tags: [architecture, decision, adr, backend, domain]
aliases: [ADR-005, Agenda Semanal Modelo Datos]
created: 2026-09-30
updated: 2026-09-30
status: done
decision: 1A,2A,3C
---

# ADR-005: Modelo de Datos para Agenda Semanal

## Contexto

Se requiere implementar una **agenda semanal** donde las materias puedan tener múltiples bloques horarios en diferentes días y horas (ej: Física Lunes 12-14, Miércoles 8-10). Cada bloque debe distinguirse visualmente por el color de la materia (Value Object `Color` existente).

## Decisiones Tomadas

| # | Decisión | Opción Elegida | Justificación |
|---|----------|----------------|---------------|
| **1** | **Modelo de persistencia** | **A) Tabla separada `bloque_horario` (FK a `materia`)** | Normalizado, consultas eficientes, migraciones simples, JPA nativo, integridad referencial |
| **2** | **Recurrencia** | **A) Patrón semanal fijo** (día semana + hora inicio/fin) | Cubre 95% casos académicos, simple, sin complejidad de excepciones/overrides |
| **3** | **Validación solapamiento** | **C) Híbrido** (Backend valida 409 + Frontend sugiere huecos libres) | Integridad garantizada + UX proactiva (muestra huecos disponibles antes de confirmar) |

## Alternativas Descartadas

| Decisión | Opción | Por qué no |
|----------|--------|------------|
| 1 | B) JSON en `Materia` | Consultas complejas, validación en app, no relacional |
| 1 | C) Tabla + caché JSON | Complejidad extra sin necesidad actual |
| 2 | B) Fechas puntuales | Over-engineering para caso académico estándar |
| 2 | C) Patrón + excepciones | Tipo Google Calendar - complejidad alta, YAGNI |
| 3 | A) Solo backend bloquear | UX frustrante, usuario prueba-error |
| 3 | B) Solo frontend warning | Riesgo datos inconsistentes, race conditions |

## Modelo de Datos Resultante

### Nueva Entidad JPA: `BloqueHorarioEntity`
```sql
CREATE TABLE bloques_horario (
    id UUID PRIMARY KEY,
    materia_id UUID NOT NULL REFERENCES materias(id) ON DELETE CASCADE,
    dia_semana VARCHAR(20) NOT NULL CHECK (dia_semana IN ('LUNES','MARTES','MIERCOLES','JUEVES','VIERNES','SABADO','DOMINGO')),
    hora_inicio TIME NOT NULL,
    hora_fin TIME NOT NULL,
    aula VARCHAR(100),
    activo BOOLEAN NOT NULL DEFAULT true,
    fecha_creacion TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_bloques_materia_dia ON bloques_horario(materia_id, dia_semana);
CREATE INDEX idx_bloques_dia_hora ON bloques_horario(dia_semana, hora_inicio, hora_fin);
```

### Value Objects Nuevos (Domain)
- `DiaSemana` - Enum válido: LUNES..DOMINGO, case-insensitive, `fromJavaDayOfWeek()`
- `RangoHorario` - Encapsula `inicio` + `fin` (LocalTime), valida `inicio < fin`, métodos `solapaCon()`, `contiene()`, `getDuracionMinutos()`

### Domain Entity: `BloqueHorario`
- Factory: `BloqueHorario.create(materiaId, diaSemana, inicio, fin, aula)`
- Métodos: `actualizar()`, `mover()` (drag&drop), `desactivar()` (soft delete), `solapaCon()`

## API REST Endpoints

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| `POST` | `/api/agenda/bloques` | Crear bloque (409 si solapamiento) |
| `GET` | `/api/agenda/bloques` | Listar con filtros `?materiaId=&diaSemana=` |
| `GET` | `/api/agenda/bloques/semana` | Vista semanal completa (para grid) |
| `GET` | `/api/agenda/bloques/{id}` | Obtener uno |
| `PUT` | `/api/agenda/bloques/{id}` | Actualizar completo |
| `PATCH` | `/api/agenda/bloques/{id}/mover` | **Drag & Drop** mover bloque |
| `DELETE` | `/api/agenda/bloques/{id}` | Eliminar (soft delete) |
| `GET` | `/api/agenda/bloques/validar` | Validación preventiva (conflictos + huecos) |

## Excepción de Dominio: `SolapamientoException`
Contiene:
- `conflictos`: Lista de bloques que colisionan (con `materiaNombre`, `colorHex`)
- `sugerencias`: `HuecoLibre` (inicio, fin, duración) calculados dinámicamente
- Response DTO: `ValidacionDisponibilidadResponse` para frontend

## Tests Implementados (57 tests passing)
- `DiaSemanaTest` (13) - Creación, validaciones, comportamiento
- `RangoHorarioTest` (15) - Creación, validaciones, solapamiento, contiene
- `BloqueHorarioTest` (16) - Factory, actualizar, mover, activación, solapamiento
- `AgendaServiceImplTest` (13) - Crear, mover, validar, listar, eliminar (mocks)

## Referencias
- [[07-Features/agenda-semanal/spec]] - Spec funcional completa
- [[07-Features/agenda-semanal/backend-api]] - Detalle endpoints + DTOs
- [[02-Arquitectura/decisions/006-frontend-agenda-semanal]] - Decisiones frontend
- PR: #XX (por crear)