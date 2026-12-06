package Asignaturas.Programacion._003_Java_POO.Ejer05;

public class Hora {

    //   Constantes y Variables
    private int horas;
    private int minutos;
    private int segundos;

    // Constructores
    public Hora() {
        this.horas = 0;
        this.minutos = 0;
        this.segundos = 0;
    }

    //  Constructor con comprobación
    public Hora(int horas, int minutos, int segundos) {
        this.horas = validarHora(horas);
        this.minutos =  validarMinSeg(minutos);
        this.segundos =  validarMinSeg(segundos);
    }

    //  Getters y Setters
    public int getHora() {
        return horas;
    }
    public void setHora(int hora) {
        this.horas = hora;
    }
    public int getMinutos() {
        return minutos;
    }
    public void setMinutos(int minutos) {
        this.minutos = minutos;
    }
    public int getSegundos() {
        return segundos;
    }
    public void setSegundos(int segundos) {
        this.segundos = segundos;
    }

    //  Métodos
    public void setHoras(int horas, int minutos, int  segundos){
        if (validarHora(horas) == horas && validarMinSeg(minutos) == minutos && validarMinSeg(segundos) == segundos) {
            setHora(horas);
            setMinutos(minutos);
            setSegundos(segundos);
        } else {
            setHora(0);
            setMinutos(0);
            setSegundos(0);
        }
    }
    public String getHoras(){
        return horas+":"+ minutos+":"+segundos;
    }
    public  void imprimirHora(){
        System.out.println(getHoras());
    }
    //  Validamos Rango horas y segundos
    public int validarHora(int horas) {
        return ((horas >= 0) && (horas <= 23)) ? horas : 0;
    }
    public int validarMinSeg(int MinSeg) {
        return ((MinSeg >= 0) && (MinSeg <= 59)) ? MinSeg : 0;
    }
}





