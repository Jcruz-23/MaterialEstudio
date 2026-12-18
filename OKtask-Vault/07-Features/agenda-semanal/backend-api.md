---
tags: [feature, api, backend, agenda-semanal]
aliases: [Agenda API, Backend API Agenda]
created: 2026-09-30
updated: 2026-09-30
status: done
---

# Backend API - Agenda Semanal (Fase 1 Completada)

## Endpoints Implementados

### Base Path: `/api/agenda/bloques`

| Método | Endpoint | Descripción | Auth |
|--------|----------|-------------|------|
| `POST` | `/` | Crear bloque horario | Requerida |
| `GET` | `/` | Listar con filtros | Requerida |
| `GET` | `/semana` | Vista semanal completa | Requerida |
| `GET` | `/{id}` | Obtener bloque por ID | Requerida |
| `PUT` | `/{id}` | Actualizar bloque completo | Requerida |
| `PATCH` | `/{id}/mover` | **Drag & Drop** mover bloque | Requerida |
| `DELETE` | `/{id}` | Eliminar (soft delete) | Requerida |
| `GET` | `/validar` | Validación preventiva | Requerida |

---

## Detalle por Endpoint

### POST `/api/agenda/bloques` - Crear Bloque

**Request:**
```json
{
  "materiaId": "uuid",
  "diaSemana": "LUNES",
  "horaInicio": "12:00",
  "horaFin": "14:00",
  "aula": "Aula 101"
}
```

**Validaciones:**
- `materiaId`: existe y está activa (404 si no)
- `diaSemana`: enum válido LUNES..DOMINGO
- `horaInicio` < `horaFin` (400 si no)
- No solapamiento con bloques activos misma materia + día (409)

**Response 201:**
```json
{
  "id": "uuid",
  "materiaId": "uuid",
  "materiaNombre": "Física",
  "colorHex": "#FF0000",
  "diaSemana": "LUNES",
  "horaInicio": "12:00",
  "horaFin": "14:00",
  "aula": "Aula 101",
  "activo": true,
  "fechaCreacion": "2026-09-30T10:00:00",
  "fechaActualizacion": "2026-09-30T10:00:00"
}
```

**Response 409 (Solapamiento):**
```http
HTTP/1.1 409 Conflict
X-Conflictos: 2
Content-Type: application/json

{
  "message": "Solapamiento detectado...",
  "conflictos": [...],
  "sugerencias": [...]
}
```

---

### GET `/api/agenda/bloques` - Listar con Filtros

**Query Params:**
| Param | Tipo | Requerido | Descripción |
|-------|------|-----------|-------------|
| `materiaId` | UUID | No | Filtrar por materia |
| `diaSemana` | Enum | No | Filtrar por día (LUNES..DOMINGO) |

**Response 200:**
```json
[
  { ...BloqueHorarioResponse },
  { ... }
]
```

---

### GET `/api/agenda/bloques/semana` - Vista Semanal Completa

**Descripción:** Retorna todos los bloques activos para renderizar grid completo en una sola llamada.

**Response 200:**
```json
[
  { ...BloqueHorarioResponse },  // Lunes 12:00
  { ...BloqueHorarioResponse },  // Miércoles 08:00
  ...
]
```

---

### GET `/api/agenda/bloques/{id}` - Obtener Bloque

**Response 200:** `BloqueHorarioResponse`
**Response 404:** Not Found

---

### PUT `/api/agenda/bloques/{id}` - Actualizar Bloque Completo

**Request:** Igual a POST (todos los campos requeridos)

**Validaciones:** Igual a POST + excluye propio bloque en check solapamiento

**Response 200:** `BloqueHorarioResponse` actualizado
**Response 409:** Conflicto solapamiento

---

### PATCH `/api/agenda/bloques/{id}/mover` - **Drag & Drop Mover**

**Request:**
```json
{
  "diaSemana": "MARTES",
  "horaInicio": "10:00",
  "horaFin": "12:00"
}
```

**Descripción:** Endpoint optimizado para Drag & Drop. Solo actualiza posición (día + horas), no materia ni aula.

**Validaciones:**
- Bloque existe
- Nueva posición no solapa (excluye propio bloque)
- Misma materia (no permite cambiar materia via move)

**Response 200:** `BloqueHorarioResponse` con nueva posición
**Response 409:** Conflicto + sugerencias

---

### DELETE `/api/agenda/bloques/{id}` - Eliminar (Soft Delete)

**Descripción:** Marca `activo = false`, no borra físicamente.

**Response 204:** No Content
**Response 404:** Not Found

---

### GET `/api/agenda/bloques/validar` - Validación Preventiva

**Query Params:**
| Param | Tipo | Requerido |
|-------|------|-----------|
| `materiaId` | UUID | Sí |
| `diaSemana` | Enum | Sí |
| `horaInicio` | Time (HH:mm) | Sí |
| `horaFin` | Time (HH:mm) | Sí |

**Response 200:**
```json
{
  "valido": false,
  "conflictos": [
    {
      "bloqueId": "uuid",
      "materiaId": "uuid",
      "materiaNombre": "Química",
      "colorHex": "#00FF00",
      "inicio": "13:00",
      "fin": "15:00"
    }
  ],
  "sugerencias": [
    {
      "inicio": "15:00",
      "fin": "17:00",
      "duracionMinutos": 120
    },
    {
      "inicio": "08:00",
      "fin": "10:00",
      "duracionMinutos": 120
    }
  ]
}
```

**Uso Frontend:** Llamar durante drag (hover) para mostrar zona verde/roja + tooltip con sugerencias.

---

## DTOs

### CrearBloqueHorarioRequest
```java
record CrearBloqueHorarioRequest(
    @NotNull UUID materiaId,
    @NotNull DiaSemana diaSemana,
    @NotNull LocalTime horaInicio,
    @NotNull LocalTime horaFin,
    String aula
)
```

### MoverBloqueRequest
```java
record MoverBloqueRequest(
    @NotNull DiaSemana diaSemana,
    @NotNull LocalTime horaInicio,
    @NotNull LocalTime horaFin
)
```

### BloqueHorarioResponse
```java
record BloqueHorarioResponse(
    UUID id,
    UUID materiaId,
    String materiaNombre,
    String colorHex,
    DiaSemana diaSemana,
    LocalTime horaInicio,
    LocalTime horaFin,
    String aula,
    boolean activo,
    LocalDateTime fechaCreacion,
    LocalDateTime fechaActualizacion
)
```

### ValidacionDisponibilidadResponse
```java
record ValidacionDisponibilidadResponse(
    boolean valido,
    List<ConflictoResponse> conflictos,
    List<HuecoLibreResponse> sugerencias
)
```

---

## Códigos de Estado HTTP

| Código | Cuándo |
|--------|--------|
| `200` | GET, PUT, PATCH exitosos |
| `201` | POST creado |
| `204` | DELETE exitoso |
| `400` | Validación fallida (formato, horaInicio >= horaFin) |
| `404` | Recurso no encontrado |
| `409` | **Solapamiento detectado** (conflicto de horario) |
| `500` | Error interno |

---

## Excepción: `SolapamientoException`

Lanzada por `AgendaServiceImpl` cuando detecta conflicto.

**Campos:**
- `materiaId`, `diaSemana`, `horaInicio`, `horaFin`
- `conflictos`: `List<Conflicto>` (bloqueId, materiaId, materiaNombre, colorHex, inicio, fin)
- `sugerencias`: `List<HuecoLibre>` (inicio, fin, duracionMinutos)

**Manejo en Controller:**
```java
@ExceptionHandler(SolapamientoException.class)
public ResponseEntity<Void> handleSolapamiento(SolapamientoException e) {
    return ResponseEntity.status(HttpStatus.CONFLICT)
            .header("X-Conflictos", String.valueOf(e.getConflictos().size()))
            .body(null);
}
```

---

## Capas Implementadas (Clean Architecture)

| Capa | Clases Principales |
|------|-------------------|
| **Domain** | `BloqueHorario`, `DiaSemana`, `RangoHorario`, `BloqueHorarioRepository` (port), `AgendaService` (port), `SolapamientoException` |
| **Application** | `AgendaServiceImpl`, `BloqueHorarioMapper`, DTOs (Request/Response) |
| **Infrastructure** | `BloqueHorarioEntity`, `JpaBloqueHorarioRepository`, `BloqueHorarioEntityMapper`, `BloqueHorarioRepositoryImpl`, `AgendaController` |
| **Config** | `ServiceConfig` + bean `agendaService` |

---

## Tests (57 passing)

| Test Class | Tests | Cobertura |
|------------|-------|-----------|
| `DiaSemanaTest` | 13 | Value Object completo |
| `RangoHorarioTest` | 15 | VO + lógica solapamiento |
| `BloqueHorarioTest` | 16 | Entity factory, mover, solapamiento |
| `AgendaServiceImplTest` | 13 | Service con mocks (crear, mover, validar, listar, eliminar) |

---

## Migración Base de Datos

```sql
-- V2__create_bloques_horario.sql (Flyway) o ddl-auto:update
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

> **Nota**: En perfil `native` (app instalada), `ddl-auto: update` crea la tabla automáticamente al iniciar.

---

## Referencias
- [[07-Features/agenda-semanal/spec]] - Spec funcional
- [[07-Features/agenda-semanal/frontend-plan]] - Plan frontend
- [[02-Arquitectura/decisions/005-agenda-semanal-modelo-datos]] - Decisiones backend
- [[02-Arquitectura/decisions/006-frontend-agenda-semanal]] - Decisiones frontend