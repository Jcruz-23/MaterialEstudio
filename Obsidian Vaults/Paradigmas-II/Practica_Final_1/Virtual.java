public class Virtual extends Evento{
    private final String url;
    
    public Virtual(String nombre, String descripcion, Fecha fecha, Cliente cliente, String url){
        super(nombre, descripcion, fecha, cliente);
        if(url.isBlank()) throw new NullPointerException("url no puede ser nula");
        this.url = url;
    }

    public String getUrl() {
        return url;
    }

    @Override
    public String SetString(){
        return super.SetString() + "," + url;
    }
}