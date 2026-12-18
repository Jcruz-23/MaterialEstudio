
/**
 * Representa un paciente de la clínica.
 *
 * Cada paciente posee un DNI y un nombre.
 *
 * Los pacientes pueden solicitar turnos con
 * distintos profesionales de la clínica.
 *
 * @author Universidad
 * @version 1.0
 */
public class Paciente {

    /**
     * Documento del paciente.
     */
    private String dni;

    /**
     * Nombre completo del paciente.
     */
    private String nombre;

    /**
     * Crea un nuevo paciente.
     *
     * TODO: Completar la inicialización de atributos.
     *
     * @param dni Documento del paciente.
     * @param nombre Nombre completo del paciente.
     */
    public Paciente(String dni, String nombre) {
        if (dni.isBlank()) {
            throw new NullPointerException("nombre no puede ser nulo");
        }
        if (nombre.isBlank()) {
            throw new NullPointerException("nombre no puede ser nulo");
        }
        this.dni = dni;
        this.nombre = nombre;
    }

    /**
     * Obtiene el DNI del paciente.
     *
     * TODO: Retornar el atributo correspondiente.
     *
     * @return DNI del paciente.
     */
    public String getDni() {
        return dni;
    }

    /**
     * Obtiene el nombre del paciente.
     *
     * TODO: Retornar el atributo correspondiente.
     *
     * @return Nombre del paciente.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Retorna una representación textual del paciente.
     *
     * Formato esperado:
     *
     * DNI - Nombre
     *
     * Ejemplo: 30111222 - Juan Pérez
     *
     * TODO: Construir y retornar la cadena.
     *
     * @return Información textual del paciente.
     */
    @Override
    public String toString() {
        return nombre + ", " + dni;
    }
}
