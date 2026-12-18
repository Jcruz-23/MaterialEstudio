
public class MedicoClinico extends Profesional {

    public MedicoClinico(int matricula, String nombre) {
        super(matricula, nombre);
    }

    @Override
    public double calcularHonorarios() {
        return 15000;
    }

    @Override
    public String getEspecialidad() {
        return "Clinica Medica";
    }

    @Override
    public String ToString() {
        return super.getMatricula() + ", " + super.getNombre() + ", " + getEspecialidad();
    }
}
