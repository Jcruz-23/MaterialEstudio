
/**
 * Representa un profesional de la clínica.
 *
 * Es una clase abstracta porque no existen
 * profesionales genéricos. Siempre se trabaja
 * con un tipo concreto como Médico Clínico
 * o Especialista.
 *
 * Implementa la interfaz Atendible.
 *
 * @author Universidad
 * @version 1.0
 */
public abstract class Profesional implements Atendible {

    /**
     * Número de matrícula profesional.
     */
    protected int matricula;

    /**
     * Nombre del profesional.
     */
    protected String nombre;

    /**
     * Crea un nuevo profesional.
     *
     * TODO: Inicializar los atributos recibidos.
     *
     * @param matricula Matrícula profesional.
     * @param nombre Nombre del profesional.
     */
    public Profesional(int matricula, String nombre) {
        if (matricula == 0) {
            throw new IllegalArgumentException("matricula no puede ser 0");
        }
        if (nombre.isBlank()) {
            throw new NullPointerException("nombre no puede ser nulo");
        }
        this.matricula = matricula;
        this.nombre = nombre;
    }

    /**
     * Obtiene la matrícula.
     *
     * TODO: Retornar el atributo correspondiente.
     *
     * @return Matrícula del profesional.
     */
    public int getMatricula() {
        return matricula;
    }

    /**
     * Obtiene el nombre del profesional.
     *
     * TODO: Retornar el atributo correspondiente.
     *
     * @return Nombre del profesional.
     */
    public String getNombre() {
        return nombre;
    }

    public abstract String ToString();

    /**
     * Calcula el valor de la consulta.
     *
     * Cada subclase deberá implementar su propia lógica.
     *
     * @return Honorarios del profesional.
     */
    public abstract double calcularHonorarios();
}
