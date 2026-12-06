package Asignaturas.Programacion._003_Java_POO.Ejer06;

public class Pizza {

    //  Declaración de variables
    private String tamaño;
    private String tipo;
    private String estado;
    private static int totalPedidas =0;
    private static int totalServidas;


    //  Constructores
    public Pizza(String tamaño, String tipo) {
        this.tamaño = tamaño;
        this.tipo = tipo;
        this.estado = "Pedida";
        setTotalPedidas(getTotalPedidas()+1);
        System.out.println(tamaño+tipo+estado);
    }
    //  Getters
    public String getTamaño() {
        return tamaño;
    }
    public String getTipo() {
        return tipo;
    }
    public String getEstado() {
        return estado;
    }
    public static int getTotalPedidas() {
        return totalPedidas;
    }
    public static int getTotalServidas() {
        return totalServidas;
    }

    //  Setters
    public void setTamaño(String tamaño) {
        this.tamaño = tamaño;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    public void setEstado(String estado) {
        this.estado = estado;
    }
    public void setTotalPedidas(int totalPedidas) {
        Pizza.totalPedidas = totalPedidas;
    }
    public void setTotalServidas(int totalServidas) {
        Pizza.totalServidas = totalServidas;
    }
    public void sirve(){
        if(getEstado().equals("Servida")){
            System.out.println("esa pizza ya se ha servido");
        }else {
            setEstado("Servida");
            setTotalServidas(getTotalServidas()+1);
            System.out.println(tamaño+tipo+estado);
        }
    }

    @Override
    public String toString() {
        return "Pizza{" +
                "tamaño='" + tamaño + '\'' +
                ", tipo='" + tipo + '\'' +
                ", estado='" + estado + '\'' +
                '}';
    }
}
