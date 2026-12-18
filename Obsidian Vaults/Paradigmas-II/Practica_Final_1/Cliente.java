public class Cliente{
    String nombre;
    String apellido;
    Integer dni;

    Cliente(String nombre, String apellido, Integer dni){
        if(nombre == null) throw new NullPointerException("nombre no puede ser nulo");
        if(apellido == null) throw new NullPointerException("apellido no puede ser nulo");
        if(dni > 55000000 || dni < 20000000) throw new IllegalArgumentException("dni invalido");

        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
    }

    public String getApellido() {
        return apellido;
    }

    public Integer getDni() {
        return dni;
    }

    public String getNombre() {
        return nombre;
    }

    public String ToString(){
        return  nombre + "," + apellido + ","  + dni;
    }
}