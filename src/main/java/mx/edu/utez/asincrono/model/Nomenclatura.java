package mx.edu.utez.asincrono.model;

public class Nomenclatura {
    private int id;
    private int id_generacion;
    private int valor;
    private String nomenclatura;

    public Nomenclatura() {}

    public Nomenclatura(int id_generacion, int valor, String nomenclatura) {
        this.id_generacion = id_generacion;
        this.valor = valor;
        this.nomenclatura = nomenclatura;
    }

    public Nomenclatura(int id, int id_generacion, int valor, String nomenclatura) {
        this.id = id;
        this.id_generacion = id_generacion;
        this.valor = valor;
        this.nomenclatura = nomenclatura;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId_generacion() {
        return id_generacion;
    }

    public void setId_generacion(int id_generacion) {
        this.id_generacion = id_generacion;
    }

    public int getValor() {
        return valor;
    }

    public void setValor(int valor) {
        this.valor = valor;
    }

    public String getNomenclatura() {
        return nomenclatura;
    }

    public void setNomenclatura(String nomenclatura) {
        this.nomenclatura = nomenclatura;
    }
}
