public class Ubicacion{
    private String provincia;
    private String localidad;
    private String calle;
    private Integer altura;
    private Integer cant_Max_Personas;

    public Ubicacion(String provincia, String localidad, String calle, Integer altura, Integer cant_Max_Personas){
        if(provincia.isBlank()) throw new NullPointerException("provincia no puede ser nula");
        if(localidad.isBlank()) throw new NullPointerException("localidad no puede ser nula");
        if(calle.isBlank()) throw new NullPointerException("calle no puede ser nula");
        if(altura == null) throw new NullPointerException("altura no puede ser nula");
        if(cant_Max_Personas < 4) throw new IllegalArgumentException("cant_Max_Personas debe ser mayor a 4");

        this.provincia = provincia;
        this.localidad = localidad;
        this.calle = calle;
        this.altura = altura;
        this.cant_Max_Personas = cant_Max_Personas;
    }

    public Integer getAltura() {
        return altura;
    }

    public String getCalle() {
        return calle;
    }

    public String getLocalidad() {
        return localidad;
    }

    public String getProvincia() {
        return provincia;
    }

    public Integer getCant_Max_Personas() {
        return cant_Max_Personas;
    }

    public String ToString(){
        return provincia + "," + localidad + "," + calle + "," + altura;
    }
}