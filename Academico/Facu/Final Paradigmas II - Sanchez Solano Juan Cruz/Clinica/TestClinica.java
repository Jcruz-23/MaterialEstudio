
import java.util.ArrayList;

/**
 * Programa principal de prueba.
 */
public class TestClinica {

    public static void main(String[] args) {
        Clinica clinica = new Clinica();

        // Profesionales
        Profesional p1
                = new MedicoClinico(
                        1001,
                        "Juan Perez"
                );

        Profesional p2
                = new MedicoClinico(
                        1002,
                        "Laura Gomez"
                );

        Profesional p3
                = new Especialista(
                        2001,
                        "Carlos Rodriguez",
                        "Cardiología",
                        5000
                );

        Profesional p4
                = new Especialista(
                        2002,
                        "Ana Fernandez",
                        "Dermatología",
                        3000
                );

        clinica.agregarProfesional(p1);
        clinica.agregarProfesional(p2);
        clinica.agregarProfesional(p3);
        clinica.agregarProfesional(p4);

        System.out.println("PROFESIONALES");
        clinica.listarProfesionales();

        System.out.println();

        // Pacientes
        Paciente pac1
                = new Paciente(
                        "30111222",
                        "María López"
                );

        Paciente pac2
                = new Paciente(
                        "28999888",
                        "Pedro García"
                );

        Paciente pac3
                = new Paciente(
                        "32123456",
                        "Lucía Torres"
                );

        // Turnos
        Turno t1
                = new Turno(
                        "01/07/2026",
                        pac1,
                        p1
                );

        Turno t2
                = new Turno(
                        "02/07/2026",
                        pac2,
                        p3
                );

        Turno t3
                = new Turno(
                        "03/07/2026",
                        pac1,
                        p4
                );

        Turno t4
                = new Turno(
                        "04/07/2026",
                        pac3,
                        p2
                );

        try {
            clinica.registrarTurno(t1);
            clinica.registrarTurno(t2);
            clinica.registrarTurno(t3);
            clinica.registrarTurno(t4);

            System.out.println();
            System.out.println(
                    "Cantidad de turnos: "
                    + clinica.contarTurnos()
            );

            System.out.println(
                    "Recaudación total: $"
                    + clinica.recaudacionTotal()
            );

            System.out.println();
            System.out.println(
                    "TURNOS DEL PACIENTE 30111222"
            );

            ArrayList<Turno> lista
                    = clinica.obtenerTurnosPorPaciente(
                            "30111222"
                    );

            for (Turno turno : lista) {
                System.out.println(
                        turno.getFecha()
                        + " - "
                        + turno.getProfesional()
                                .getNombre()
                );
            }

            System.out.println();
            System.out.println(
                    "Intentando registrar turno duplicado..."
            );

            Turno duplicado
                    = new Turno(
                            "01/07/2026",
                            pac2,
                            p1
                    );

            clinica.registrarTurno(
                    duplicado
            );
        } catch (TurnoDuplicadoException e) {
            System.out.println(
                    "ERROR: "
                    + e.getMessage()
            );
        }
    }
}
