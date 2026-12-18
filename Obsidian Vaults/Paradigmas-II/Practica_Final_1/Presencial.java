
public class Presencial extends Evento{
    Ubicacion ubicacion;
    Integer cupos;

    public Presencial(String nombre, String descripcion, Fecha fecha, Cliente cliente, Ubicacion ubicacion, Integer cupos) {
        super(nombre, descripcion, fecha, cliente);
        if(ubicacion == null) throw new NullPointerException("ubicacion no puede ser nula");
        if(cupos > ubicacion.getCant_Max_Personas()) throw new IllegalArgumentException("cupos no puede ser mayor a la cantidad maxima de personas de la ubicacion");
        this.ubicacion = ubicacion;
        this.cupos = cupos;
    }

    public Integer getCupos() {
        return cupos;
    }

    public Ubicacion getUbicacion() {
        return ubicacion;
    }

    @Override
    public String SetString() {
        return super.SetString() + "," + ubicacion + "," + cupos;
    }

    
}