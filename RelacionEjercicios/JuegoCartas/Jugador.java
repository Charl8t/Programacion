package RelacionEjercicios.JuegoCartas;

public class Jugador {
   private String nombre;
   private Carta carta;


   public Jugador() {
    this.nombre = "";
    this.carta = null;
   }

   public Jugador(String nombre) {
    this.nombre = nombre;
    this.carta = null;
   }

   public Jugador(Jugador otro) {
    this.nombre = otro.nombre;
    this.carta = (otro.carta == null) ? null : new Carta(otro.carta);
   }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public Carta getCarta() {
        return carta;
    }
    public void setCarta(Carta carta) {
        this.carta = carta;
    }


    public void imprimeJugador() {
        System.out.println(nombre);
        if (carta != null) {
            carta.imprimeCarta();
        }else {
            System.out.println("Sin Carta");
        }
    }






}




