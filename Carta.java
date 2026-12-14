package BlackJack;

public class Carta {
    /*Identificamos las cartas del 1 al 13: 1 es As, 11 es J, 12 es Q y 13 es K.*/
    private int valor=0;
    /*Guardamos el palo al que pertenece la carta.*/
    private String palo="";

    /*Constructor por defecto. Los atributos conservan sus valores iniciales.*/
    public Carta(){}

    /*Constructor parametros. Asignamos los datos recibidos a los atributos.*/
    public Carta(int valor, String palo){
        this.valor=valor;
        this.palo=palo;
    }

    /*Constructor copia. Creamos otra carta con los datos de la carta recibida.*/
    public Carta(Carta copiaCarta){
        this.valor=copiaCarta.getValor();
        this.palo=copiaCarta.getPalo();
    }

    /*Metodos get y set para consultar y modificar los atributos.*/
    public int getValor(){
        return valor;
    }

    public void setValor(int valor){
        this.valor=valor;
    }

    public String getPalo(){
        return palo;
    }

    public void setPalo(String palo){
        this.palo=palo;
    }

    /*Devolvemos la puntuacion inicial de la carta, no su identificador.*/
    public int puntosCarta(){
        /*El As cuenta inicialmente como 11 puntos.*/
        if(valor==1){
            return 11;
        }
        /*Las figuras J, Q y K valen 10 puntos.*/
        else if(valor>=11){
            return 10;
        }
        else{
            return valor;
        }
    }

    /*Mostramos el nombre o numero de la carta junto con su palo.*/
    public void imprimeCarta(){
        if(valor==1){
            System.out.println("As de "+palo);
        }
        else if(valor==11){
            System.out.println("J de "+palo);
        }
        else if(valor==12){
            System.out.println("Q de "+palo);
        }
        else if(valor==13){
            System.out.println("K de "+palo);
        }
        else{
            System.out.println(valor+" de "+palo);
        }
    }
/*No borrar llave*/
}
