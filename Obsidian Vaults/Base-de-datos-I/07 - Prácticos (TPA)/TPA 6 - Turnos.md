---
tags:
  - bases_de_datos/practico
concepto_clave: "TPA 6 - Turnos"
tipo: caso_uso
dependencias: ["[[TPA 5 - Caso Martilleros]]"]
aplicaciones: []
referencia_bibliografica_especifica: "IUA Prácticos Aula DER"
dificultad: alta
estado: pendiente
---

# TPA 6 - Turnos

## Resumen

**Contexto**: Sistema de turnos para una clínica.

### Requisitos

- Turnos solicitados presencialmente o por teléfono
- Turno vincula: paciente, médico, especialidad, número de consultorio, día, hora
- Registrar asistencia del paciente
- Ver horarios de días pasados, presentes y futuros
- Asignación de consultorios a médicos con días/horarios

**Médico**: nombre, dirección, teléfonos, email, matrícula, especialidad, múltiples direcciones laborales

**Paciente**: nombre, dirección, teléfonos, email, obra social, número de historia clínica

### Dirección Normalizada

| Campo |
|-------|
| Calle |
| Número |
| Piso |
| Departamento |
| División |
| Código Postal |
| Barrio |
| Ciudad |
| Provincia |

### Modelo Relacional

```sql
DIRECCION(id, calle, numero, piso, departamento, division, codigo_postal, barrio, ciudad, provincia)

MEDICO(id, nombre, email, matricula, especialidad, direccion_id)
-- FK: direccion_id → DIRECCION(id)

PACIENTE(id, nombre, email, obra_social, numero_historia, direccion_id)
-- FK: direccion_id → DIRECCION(id)

CONSULTORIO(id, numero, piso)

MEDICO_CONSULTORIO(medico_id, consultorio_id, dia, hora_inicio, hora_fin)
-- PK: (medico_id, consultorio_id, dia, hora_inicio)

TURNO(id, paciente_id, medico_id, consultorio_id, fecha, hora, asistio)
-- FK: paciente_id → PACIENTE(id)
-- FK: medico_id → MEDICO(id)
-- FK: consultorio_id → CONSULTORIO(id)
```

### Consejos

- Las **direcciones** se normalizan para evitar redundancia
- Los **turnos** son M:N entre paciente y médico
- **MEDICO_CONSULTORIO** define la disponibilidad

---

## 📝 Notas de Clase
> Espacio para agregar lo que diga el profe en clase.
