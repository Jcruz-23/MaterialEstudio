
/**
 * Representa un turno médico.
 *
 * Un turno vincula:
 * - Un paciente
 * - Un profesional
 * - Una fecha
 *
 * @author Universidad
 * @version 1.0
 */
public class Turno {

    /**
     * Fecha del turno.
     */
    private String fecha;

    /**
     * Paciente que solicita el turno.
     */
    private Paciente paciente;

    /**
     * Profesional que atenderá el turno.
     */
    private Profesional profesional;

    /**
     * Crea un nuevo turno.
     *
     * TODO: Inicializar todos los atributos.
     *
     * @param fecha Fecha del turno.
     * @param paciente Paciente asociado.
     * @param profesional Profesional asociado.
     */
    public Turno(String fecha,
            Paciente paciente,
            Profesional profesional) {
        if (fecha.isBlank()) {
            throw new NullPointerException("fecha no puede ser nulo");
        }
        if (paciente == null) {
            throw new NullPointerException("paciente no puede ser nulo");
        }
        if (profesional == null) {
            throw new NullPointerException("profesional no puede ser nulo");
        }
        this.fecha = fecha;
        this.paciente = paciente;
        this.profesional = profesional;

    }

    /**
     * Obtiene la fecha del turno.
     *
     * TODO: Retornar el atributo correspondiente.
     *
     * @return Fecha del turno.
     */
    public String getFecha() {
        return fecha;
    }

    /**
     * Obtiene el paciente asociado.
     *
     * TODO: Retornar el atributo correspondiente.
     *
     * @return Paciente del turno.
     */
    public Paciente getPaciente() {
        return paciente;
    }

    /**
     * Obtiene el profesional asociado.
     *
     * TODO: Retornar el atributo correspondiente.
     *
     * @return Profesional del turno.
     */
    public Profesional getProfesional() {
        return profesional;
    }

    /**
     * Obtiene el costo del turno.
     *
     * El costo se determina utilizando el método calcularHonorarios() del
     * profesional asociado.
     *
     * TODO: Invocar el método adecuado y retornar el resultado.
     *
     * @return Costo del turno.
     */
    public double obtenerCosto() {
        return profesional.calcularHonorarios();
    }
}
