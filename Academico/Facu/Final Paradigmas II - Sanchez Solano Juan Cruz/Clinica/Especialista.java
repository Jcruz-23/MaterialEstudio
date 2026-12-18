
public class Especialista extends Profesional {

    private String especialidad;
    private double adicional;

    /*
     * TODO:
     * Completar constructor.
     */
    public Especialista(int matricula,
            String nombre,
            String especialidad,
            double adicional) {
        super(matricula, nombre);
        if (adicional < 0) {
            throw new IllegalArgumentException("adicional no puede ser 0 ni negativo");
        }
        if (especialidad.isBlank()) {
            throw new IllegalArgumentException("especialidad no puede ser nulo");
        }
    }

    @Override
    public String getEspecialidad() {
        return especialidad;
    }

    @Override
    public double calcularHonorarios() {
        return 2000 + adicional;
    }

    @Override
    public String ToString() {
        return super.getMatricula() + ", " + super.getNombre() + ", " + especialidad + ", " + adicional;
    }

}
