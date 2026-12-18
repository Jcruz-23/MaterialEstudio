
public class Evento {

    private String nombre;
    private String descripcion;
    private Fecha fecha;
    private Cliente cliente;

    public Evento(String nombre, String descripcion, Fecha fecha, Cliente cliente) {
        if (nombre.isBlank()) {
            throw new NullPointerException("nombre del evento no puede ser nulo");
        }
        if (descripcion.isBlank()) {
            throw new NullPointerException("descripcion del evento no puede ser nulo");
        }
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.fecha = fecha;
        this.cliente = cliente;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public Fecha getFecha() {
        return fecha;
    }

    public String getNombre() {
        return nombre;
    }

    public String SetString() {
        return nombre + "," + descripcion + "," + cliente.ToString() + "," + fecha.ToString();
    }
}
