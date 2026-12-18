public class Main {
    public static void main(String[] args) {

        Administrador admin = new Administrador();

        System.out.println("========================================");
        System.out.println("   SISTEMA DE GESTIÓN DE EVENTOS");
        System.out.println("========================================\n");

        admin.registrarCliente("Juan", "Pérez", 35000000);
        admin.registrarCliente("María", "López", 42000000);
        admin.registrarCliente("Carlos", "Gómez", 28000000);
        System.out.println("Clientes registrados: Juan Pérez, María López, Carlos Gómez\n");

        Fecha fecha1 = new Fecha(15, 7);
        Fecha fecha2 = new Fecha(20, 8);
        Fecha fecha3 = new Fecha(5, 9);

        Ubicacion ubicacion1 = new Ubicacion("Córdoba", "La Falda", "San Martín", 123, 100);
        Ubicacion ubicacion2 = new Ubicacion("Buenos Aires", "Palermo", "Av. Santa Fe", 3500, 50);

        Cliente juan   = new Cliente("Juan",   "Pérez", 35000000);
        Cliente maria  = new Cliente("María",  "López", 42000000);
        Cliente carlos = new Cliente("Carlos", "Gómez", 28000000);

        admin.registrarEventoPresencial("Conferencia Java", "Charla sobre OOP y diseño de software", fecha1, ubicacion1, 80, juan);
        admin.registrarEventoPresencial("Workshop Spring Boot", "Taller práctico de desarrollo web", fecha2, ubicacion2, 40, maria);
        admin.registrarEventoVirtual("Webinar Clean Code", "Principios de código limpio y buenas prácticas", fecha3, "https://meet.google.com/abc-defg-hij", carlos);
        System.out.println("Eventos registrados: Conferencia Java, Workshop Spring Boot, Webinar Clean Code\n");

        System.out.println(">>> Listado de todos los eventos:");
        System.out.println("----------------------------------------");
        admin.listarEventos();
        System.out.println();

        System.out.println(">>> Cancelando el evento de María López (DNI: 42000000)...");
        try {
            admin.cancelarEvento(42000000);
        } catch (ClienteNoEncontradoException e) {
            System.out.println("ERROR: " + e.getE());
        }
        System.out.println();

        System.out.println(">>> Listado tras la cancelación:");
        System.out.println("----------------------------------------");
        admin.listarEventos();
        System.out.println();

        System.out.println(">>> Intentando cancelar con DNI inexistente (99999999)...");
        try {
            admin.cancelarEvento(99999999);
        } catch (ClienteNoEncontradoException e) {
            System.out.println("Excepción capturada correctamente: " + e.getE());
        }
        System.out.println();

        System.out.println(">>> Probando validaciones de negocio...");

        try {
            new Cliente("Pedro", "Ruiz", 99999999);
        } catch (IllegalArgumentException e) {
            System.out.println("DNI inválido capturado: " + e.getMessage());
        }

        try {
            new Evento("", "descripcion", new Fecha(1, 1), juan) {
                @Override public String SetString() { return ""; }
            };
        } catch (NullPointerException e) {
            System.out.println("Nombre en blanco capturado: " + e.getMessage());
        }

        try {
            Ubicacion u = new Ubicacion("Córdoba", "Alta Gracia", "Belgrano", 50, 10);
            new Presencial("Evento Test", "Descripción", new Fecha(1, 6), juan, u, 999);
        } catch (IllegalArgumentException e) {
            System.out.println("Cupos inválidos capturado: " + e.getMessage());
        }

        try {
            new Virtual("Evento Online", "Desc", new Fecha(10, 10), carlos, "");
        } catch (NullPointerException e) {
            System.out.println("URL en blanco capturado: " + e.getMessage());
        }

        System.out.println("\n========================================");
        System.out.println("   FIN DEL TESTEO");
        System.out.println("========================================");
    }
}