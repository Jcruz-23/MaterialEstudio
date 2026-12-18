
import java.util.ArrayList;
import java.util.Iterator;

/**
 * Representa una clínica médica.
 *
 * La clínica administra profesionales y turnos mediante colecciones dinámicas.
 *
 * Permite registrar profesionales, asignar turnos, consultar información y
 * obtener estadísticas básicas de funcionamiento.
 *
 * @author Universidad
 * @version 1.0
 */
public class Clinica {

    /**
     * Colección de profesionales registrados en la clínica.
     */
    private ArrayList<Profesional> profesionales;

    /**
     * Colección de turnos registrados en la clínica.
     */
    private ArrayList<Turno> turnos;

    /**
     * Crea una nueva clínica.
     *
     * TODO: Inicializar ambas colecciones.
     */
    public Clinica() {
        profesionales = new ArrayList<>();
        turnos = new ArrayList<>();
    }

    /**
     * Agrega un profesional a la clínica.
     *
     * TODO: Incorporar el profesional recibido a la colección correspondiente.
     *
     * @param p Profesional a agregar.
     */
    public void agregarProfesional(Profesional p) {
        profesionales.add(p);
    }

    /**
     * Registra un nuevo turno.
     *
     * Antes de registrar el turno debe verificarse que no exista otro turno
     * con:
     *
     * - El mismo profesional. - La misma fecha.
     *
     * En caso de existir un turno duplicado deberá lanzarse una excepción.
     *
     * TODO: Implementar la validación recorriendo la colección de turnos.
     *
     * @param t Turno a registrar.
     *
     * @throws TurnoDuplicadoException Si ya existe un turno para el mismo
     * profesional en la misma fecha.
     */
    public void registrarTurno(Turno t)
            throws TurnoDuplicadoException {
        Iterator<Turno> it = turnos.iterator();

        while (it.hasNext()) {
            Turno actual = it.next();
            if (actual.getProfesional().equals(t.getProfesional()) && actual.getFecha().equals(t.getFecha())) {
                throw new TurnoDuplicadoException("turno no puede estar duplicado");
            }
        }

        turnos.add(t);
    }

    /**
     * Obtiene la cantidad total de turnos registrados en la clínica.
     *
     * TODO: Retornar la cantidad de elementos almacenados en la colección.
     *
     * @return Cantidad total de turnos.
     */
    public int contarTurnos() {
        return turnos.size();
    }

    /**
     * Calcula la recaudación total de la clínica.
     *
     * La recaudación surge de sumar el costo de todos los turnos registrados.
     *
     * TODO: Recorrer la colección de turnos y acumular el costo de cada uno.
     *
     * @return Recaudación total.
     */
    public double recaudacionTotal() {
        double total = 0;
        for (Turno t : turnos) {
            total += t.getProfesional().calcularHonorarios();
        }
        return total;
    }

    /**
     * Obtiene todos los turnos asociados a un paciente determinado.
     *
     * Debe recorrerse la colección de turnos y seleccionar aquellos cuyo
     * paciente posea el DNI recibido.
     *
     * Si no existen turnos asociados, debe retornarse una colección vacía.
     *
     * TODO: Crear una colección resultado. Recorrer la colección de turnos.
     * Agregar los turnos coincidentes.
     *
     * @param dni DNI del paciente a buscar.
     *
     * @return Colección con los turnos encontrados.
     */
    public ArrayList<Turno> obtenerTurnosPorPaciente(String dni) {
        ArrayList<Turno> turnosPaciente = new ArrayList<>();
        for (Turno t : turnos) {
            if (t.getPaciente().getDni().equals(dni)) {
                turnosPaciente.add(t);
            }
        }

        return turnosPaciente;
    }

    /**
     * Lista todos los profesionales registrados.
     *
     * Debe utilizarse un objeto Iterator para recorrer la colección.
     *
     * Mostrar por pantalla:
     *
     * Nombre - Especialidad
     *
     * Ejemplo:
     *
     * Juan Pérez - Clínica Médica
     *
     * TODO: Implementar utilizando Iterator.
     */
    public void listarProfesionales() {
        for (Profesional p : profesionales) {
            System.out.println(p.ToString());
        }
    }
}
