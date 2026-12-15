package BlackJack;

public class Jugador {
    /*Guardamos el nombre del jugador o del crupier.*/
    private String nombre="";
    /*Guardamos el dinero ficticio disponible en euros enteros.*/
    private int dinero=0;
    /*Vector donde almacenamos las cartas que recibe el jugador.*/
    private Carta[] mano;

    /*Constructor por defecto. La mano empieza con cero cartas.*/
    public Jugador(){
        mano=new Carta[0];
    }

    /*Constructor parametros. Asignamos el nombre y el dinero e iniciamos la mano vacia.*/
    public Jugador(String nombre, int dinero){
        this.nombre=nombre;
        this.dinero=dinero;
        this.mano=new Carta[0];
    }

    /*Metodos get y set para consultar y modificar los atributos.*/
    public String getNombre(){
        return nombre;
    }

    public void setNombre(String nombre){
        this.nombre=nombre;
    }

    public int getDinero(){
        return dinero;
    }

    public void setDinero(int dinero){
        this.dinero=dinero;
    }
    public Carta[] getMano(){
        return mano;
    }

    public void setMano(Carta[] mano){
        this.mano=mano;
    }

    /*Vaciamos el mano para la siguiente ronda sin modificar el nombre ni el dinero.*/
    public void reiniciaMano(){
        mano=new Carta[0];
    }

    /*Recibimos la carta que queremos añadir a la mano.*/
    public void recibeCarta(Carta carta){
        /*Creamos otro vector con una posicion mas porque un array no cambia de tamaño.*/
        Carta[] resultado=new Carta[mano.length+1];
        /*Recorremos la mano para copiar las cartas anteriores al nuevo vector.*/
        for(int x=0; x<mano.length; x++){
            resultado[x]=mano[x];
        }
        /*Guardamos la carta nueva en la ultima posicion.*/
        resultado[resultado.length-1]=carta;
        /*Sustituimos la mano por el vector ampliado.*/
        mano=resultado;
    }

    /*Calculamos los puntos de todas las cartas teniendo en cuenta los ases.*/
    public int calculaPuntos(){
        /*Acumulamos los puntos y contamos cuantos ases tenemos.*/
        int suma=0;
        int contador_ases=0;
        for(int x=0; x<mano.length; x++){
            /*Sumamos los puntos de cada carta y comprobamos si es un As.*/
            suma=suma+mano[x].puntosCarta();
            if(mano[x].getValor()==1){
                contador_ases=contador_ases+1;
            }
        }
        /*Mientras nos pasemos de 21 y queden ases por ajustar, restamos 10 a la suma
        para que un As cuente como 1. Reducimos el contador para no ajustarlo dos veces.*/
        while(suma>21 && contador_ases>0){
            suma=suma-10;
            contador_ases=contador_ases-1;
        }
        /*Devolvemos la puntuacion total sin modificar las cartas.*/
        return suma;
    }

    /*Mostramos el nombre, las cartas de la mano y su puntuacion total.*/
    public void imprimeJugador(){
        System.out.println("Cartas de "+nombre+": ");
        for(int x=0; x<mano.length; x++){
            /*Mostramos la carta que tenemos almacenada en la posicion x.*/
            mano[x].imprimeCarta();
        }
        System.out.println("Puntuacion: "+calculaPuntos());
        System.out.println("");
    }
/*No borrar llave*/
}
