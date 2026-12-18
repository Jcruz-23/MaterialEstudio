public class Fecha {
    private Integer dia;
    private Integer mes;
    private Integer año;

    public Fecha(Integer dia, Integer mes){
        if(dia == null) throw new NullPointerException("dia no puede ser nulo");
        if(mes == null) throw new NullPointerException("mes no puede ser nulo");
        if(dia > 31 || dia < 1) throw new IllegalArgumentException("dia tiene que estar en el dominio [1,31]");
        if(mes > 12 || mes < 1) throw new IllegalArgumentException("mes tiene que estar en el dominio [1,12]");
        this.dia = dia;
        this.mes = mes;
        this.año = 2026;
    }

    public Integer getAño() {
        return año;
    }

    public Integer getDia() {
        return dia;
    }

    public Integer getMes() {
        return mes;
    }

    public String ToString(){
        return dia + "/" + mes + "/" + año; 
    }
}
