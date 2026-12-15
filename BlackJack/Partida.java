package BlackJack;
import java.util.Scanner;

public class Partida {
    /*Vector donde guardamos las 52 cartas de la baraja.*/
    private Carta[] baraja;
    /*Indica la siguiente carta que tenemos que repartir.*/
    private int posicion=0;

    /*Constructor por defecto. Creamos las 52 cartas y las mezclamos.*/
    public Partida(){
        baraja=new Carta[52];
        creaBaraja();
        barajaCartas();
    }

    /*Rellenamos el vector con todas las combinaciones de valor y palo.*/
    public void creaBaraja(){
        String[] palos={"Corazones","Diamantes","Treboles","Picas"};
        /*La variable "j" indica la siguiente posicion libre de la baraja.*/
        int j=0;
        /*El primer "for" recorre los cuatro palos y el segundo los 13 valores.*/
        for(int x=0; x<palos.length; x++){
            for(int y=1; y<=13; y++){
                /*Creamos la carta y la guardamos en la posicion "j".*/
                baraja[j]=new Carta(y,palos[x]);
                j++;
            }
        }
        /*Dejamos la posicion a cero porque todavia no hemos repartido cartas.*/
        posicion=0;
    }

    /*Mezclamos las cartas realizando 200 intercambios aleatorios.*/
    public void barajaCartas(){
        /*Los indices de la baraja van desde cero hasta su tamaño menos uno.*/
        int min=0;
        int max=baraja.length-1;
        for(int x=0; x<200; x++){
            /*Generamos dos posiciones aleatorias de la baraja.*/
            int aleatorio1=((int)(Math.random()*(max-min+1))+min);
            int aleatorio2=((int)(Math.random()*(max-min+1))+min);
            /*Guardamos la primera carta en aux para no perderla durante el intercambio.*/
            Carta aux=baraja[aleatorio1];
            /*Colocamos la segunda carta en la primera posicion y la de aux en la segunda.*/
            baraja[aleatorio1]=baraja[aleatorio2];
            baraja[aleatorio2]=aux;
        }
    }

    /*Repartimos una carta al jugador o al crupier que recibimos por parametro.*/
    public void reparteCarta(Jugador jugador){
        /*Comprobamos que queden cartas antes de acceder al vector.*/
        if(posicion<baraja.length){
            jugador.recibeCarta(baraja[posicion]);
            /*Avanzamos a la siguiente carta para no repartir la misma otra vez.*/
            posicion=posicion+1;
        }
    }

    /*Controlamos el turno del usuario utilizando el Scanner que recibimos.*/
    public void turnoJugador(Jugador jugador, Scanner sc){
        int opcion=1;
        /*Repartimos dos cartas iniciales y mostramos la mano.*/
        reparteCarta(jugador);
        reparteCarta(jugador);
        jugador.imprimeJugador();
        /*Seguimos mientras tenga menos de 21, no se plante y queden cartas.*/
        while(jugador.calculaPuntos()<21 && opcion!=0 && posicion<baraja.length){
            do{
                System.out.println("1 Pedir otra carta");
                System.out.println("0 Plantarse");
                /*Leemos la opcion y consumimos el salto de linea pendiente.*/
                opcion=sc.nextInt(); sc.nextLine();
                /*Si introduce otro numero, volvemos a pedir la opcion.*/
                if(opcion!=1 && opcion!=0){
                    System.out.println("Opcion no valida");
                }
            } while(opcion!=1 && opcion!=0);
            /*Si pide otra carta, la añadimos y mostramos la mano actualizada.*/
            if(opcion==1){
                reparteCarta(jugador);
                jugador.imprimeJugador();
            }
            /*Dentro del "while" mostramos si se ha pasado de 21 o su puntuacion actual.*/
            if(jugador.calculaPuntos()>21){
                System.out.println("Te has pasado de 21");
            }
            else{
                System.out.println("Has terminado tu turno con "+jugador.calculaPuntos()+" puntos");
            }
        }
    }

    /*El crupier juega automaticamente despues del usuario.*/
    public void turnoCrupier(Jugador crupier){
        System.out.println("TURNO DEL CRUPIER");
        /*Repartimos dos cartas iniciales y mostramos su mano.*/
        reparteCarta(crupier);
        reparteCarta(crupier);
        crupier.imprimeJugador();
        /*El crupier pide cartas mientras tenga menos de 17 puntos y queden cartas.*/
        while(crupier.calculaPuntos()<17 && posicion<baraja.length){
            reparteCarta(crupier);
            crupier.imprimeJugador();
        }
        /*Mostramos si se ha pasado de 21 o con cuantos puntos se queda.*/
        if(crupier.calculaPuntos()>21){
            System.out.println("El crupier se ha pasado de 21");
        }
        else{
            System.out.println("El crupier se queda con "+crupier.calculaPuntos()+" puntos");
        }
    }

    /*Comparamos las puntuaciones. Devolvemos true si gana el jugador y false si pierde.*/
    public boolean ganaJugador(Jugador jugador, Jugador crupier){
        /*Guardamos los puntos de los dos participantes.*/
        int puntos_jugador=jugador.calculaPuntos();
        int puntos_crupier=crupier.calculaPuntos();
        /*Si el jugador se pasa de 21 pierde, aunque el crupier tambien se pase.*/
        if(puntos_jugador>21){
            return false;
        }
        /*Si solo se pasa el crupier, gana el jugador.*/
        else if(puntos_crupier>21){
            return true;
        }
        /*Si ninguno se pasa, gana el que tenga mas puntos.*/
        else if(puntos_jugador>puntos_crupier){
            return true;
        }
        else if(puntos_jugador<puntos_crupier){
            return false;
        }
        else{
            /*Si tienen los mismos puntos, decidimos el ganador al azar: 1 jugador, 2 crupier.*/
            System.out.println("Hay empate. Vamos a decidir el ganador al azar");
            int min=1;
            int max=2;
            int aleatorio=((int)(Math.random()*(max-min+1))+min);
            if(aleatorio==1){
                return true;
            }
            else{
                return false;
            }
        }
    }

    /*Controlamos una ronda completa y actualizamos el dinero del jugador.*/
    public void juegaPartida(Jugador jugador, Scanner sc){
        /*Vaciamos la mano del jugador y creamos un crupier nuevo sin dinero.*/
        jugador.reiniciaMano();
        Jugador crupier=new Jugador("Crupier", 0);
        /*Pedimos la apuesta antes de repartir las cartas, segun la indicacion del profesor.*/
        int apuesta;
        do{
            System.out.println("Dinero disponible: "+jugador.getDinero()+" euros");
            System.out.println("Introduce la cantidad que quieres apostar: ");
            apuesta=sc.nextInt(); sc.nextLine();
            /*No admitimos apuestas de cero, negativas o superiores al dinero disponible.*/
            if(apuesta<=0 || apuesta>jugador.getDinero()){
                System.out.println("Introduce una cantidad valida");
            }
        }while(apuesta<=0 || apuesta>jugador.getDinero());
        /*Una vez validada la apuesta, juega primero el usuario y despues el crupier.*/
        turnoJugador(jugador,sc);
        turnoCrupier(crupier);
        /*Al terminar los turnos descontamos la cantidad apostada y mostramos los puntos.*/
        jugador.setDinero(jugador.getDinero()-apuesta);
        System.out.println("Puntuacion del jugador: "+jugador.calculaPuntos());
        System.out.println("Puntuacion del crupier: "+crupier.calculaPuntos());
        /*Si gana, recibe el doble de la apuesta, incluida la cantidad apostada.*/
        if(ganaJugador(jugador,crupier)){
            int premio=apuesta*2;
            jugador.setDinero(jugador.getDinero()+premio);
            System.out.println("Has ganado la partida. Recibes "+premio+" euros (incluida la apuesta)");
        }
        else{
            /*Si pierde, no le devolvemos la apuesta porque ya se la hemos descontado.*/
            System.out.println("Has perdido la partida y los "+apuesta+" euros apostados");
        }
        /*Mostramos el dinero que le queda para la siguiente ronda.*/
        System.out.println("Tu dinero actual es de: "+jugador.getDinero()+" euros");
        System.out.println("");
    }
    /*Main. Pedimos el nombre y creamos al jugador con 100 euros ficticios.*/
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("BLACKJACK - Juego con dinero ficticio");
        System.out.println("Introduce tu nombre: ");
        String nombre=sc.nextLine();
        Jugador jugador=new Jugador(nombre,100);
        int opcion=1;
        /*Repetimos las partidas mientras quiera seguir jugando y tenga dinero.*/
        while(opcion==1 && jugador.getDinero()>0){
            /*Creamos una baraja nueva en cada ronda, conservando el mismo jugador.*/
            Partida partida=new Partida();
            partida.juegaPartida(jugador,sc);
            /*Si todavia tiene dinero, le preguntamos si quiere jugar otra ronda o salir.*/
            if(jugador.getDinero()>0){
                do{
                    System.out.println("1 Jugar otra partida");
                    System.out.println("0 Salir");
                    opcion=sc.nextInt(); sc.nextLine();
                    if(opcion!=1 && opcion!=0){
                        System.out.println("Opcion no valida");
                    }
                }while(opcion!=1 && opcion!=0);
            }
        }
        /*Al salir del while comprobamos si se ha quedado sin dinero.*/
        if(jugador.getDinero()==0){
            System.out.println("Te has quedado sin dinero");
        }
        System.out.println("Fin del juego. "+jugador.getNombre()+", te quedan "+jugador.getDinero()+" euros ficticios");
        /*Cerramos el Scanner porque ya no necesitamos pedir mas datos.*/
        sc.close();
    }
/*No borrar llave*/
}
