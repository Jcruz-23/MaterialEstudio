
import java.util.ArrayList;
import java.util.Iterator;

public class Administrador {

    private final ArrayList<Cliente> clientes;
    private final ArrayList<Evento> eventos;

    public Administrador() {
        clientes = new ArrayList<>();
        eventos = new ArrayList<>();
    }

    public void registrarCliente(String nombre, String apellido, Integer dni) {
        Cliente c = new Cliente(nombre, apellido, dni);
        clientes.add(c);
    }

    public void registrarEventoPresencial(String nombre, String descripcion, Fecha fecha, Ubicacion ubicacion, Integer cupos, Cliente cliente) {
        Presencial p = new Presencial(nombre, descripcion, fecha, cliente, ubicacion, cupos);
        eventos.add(p);
    }

    public void registrarEventoVirtual(String nombre, String descripcion, Fecha fecha, String url, Cliente cliente) {
        Virtual v = new Virtual(nombre, descripcion, fecha, cliente, url);
        eventos.add(v);
    }

    public void cancelarEvento(Integer dni) throws ClienteNoEncontradoException {
        Cliente cliente = buscarCliente(dni);
        Iterator<Evento> it = eventos.iterator();

        while (it.hasNext()) {
            Evento e_Actual = it.next();
            Cliente c_Actual = e_Actual.getCliente();

            if (c_Actual.equals(cliente)) {
                it.remove();
                System.out.println("Evento cancelado y eliminado con éxito.");
                break;
            }
        }

    }

    private Cliente buscarCliente(Integer dni) throws ClienteNoEncontradoException {
        for (Cliente c : clientes) {
            if (c.getDni().equals(dni)) {
                return c;
            }
        }
        throw new ClienteNoEncontradoException("Cliente no encontrado");
    }

    public void listarEventos() {
        for (Evento e : eventos) {
            System.out.println(e.SetString());
        }
    }

}
