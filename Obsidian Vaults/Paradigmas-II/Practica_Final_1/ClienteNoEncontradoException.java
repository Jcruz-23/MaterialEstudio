public class ClienteNoEncontradoException extends Exception{
    private final String e;

    public ClienteNoEncontradoException(String e){
        this.e = e;
    }

    public String getE() {
        return e;
    }


    
}