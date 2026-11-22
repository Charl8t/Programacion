package RelacionEjercicios;
import RelacionEjercicios.JuegoMonstruos.Heroe;
import RelacionEjercicios.JuegoMonstruos.Monstruo;

import java.io.*;
import java.util.Random;

public class Ejercicio7 {
    
// 7. Crea una clase Monstruo y Héroe, ambas tienen como atributos el nombre, vida y
// ataque y que tú  decides sus valores al crearlos. Crea las clases completas 
// (constructor, get-set y mostrarInfo) y el método para recibirDaño. En otra clase
// Lucha tendrás el main donde crearás ambos objetos y  mientras uno de los dos esté
// vivo se irán atacando el uno al otro. El turno de inicio será aleatorio y tras 
// cada ataque se comprobará si hay vencedor. Al acabar muestras el nombre del 
// ganador y la vida restante


public class Lucha{

    public static void main(String[] args) {
        Heroe heroe = new Heroe("Heroe", 100, 18);
        Monstruo monstruo = new Monstruo("Monstruo", 120, 14);

        heroe.mostrarInfo();
        monstruo.mostrarInfo();

        Random azar = new Random();
        boolean turnoHeroe = azar.nextBoolean();
        System.out.println("\nEmpieza: " + (turnoHeroe ? heroe.getNombre() : monstruo.getNombre()) + "\n");

        while (heroe.estaVivo() && monstruo.estaVivo()) {
            if (turnoHeroe) {
                monstruo.recibirDano(heroe.getAtaque());
                System.out.println(heroe.getNombre() + " ataca (" + heroe.getAtaque() + "). "
                        + monstruo.getNombre() + " le queda vida: " + monstruo.getVida());
            } else {
                heroe.recibirDano(monstruo.getAtaque());
                System.out.println(monstruo.getNombre() + " ataca (" + monstruo.getAtaque() + "). "
                        + heroe.getNombre() + " le queda vida: " + heroe.getVida());
            }
            //tras cada ataque comprobamos si hay ganador
            turnoHeroe = !turnoHeroe;
        }

        System.out.println();
        if (heroe.estaVivo()) {
            System.out.println("GANADOR: " + heroe.getNombre() + " con " + heroe.getVida() + " de vida restante");
        } else {
            System.out.println("GANADOR: " + monstruo.getNombre() + " con " + monstruo.getVida() + " de vida restante");
        }
    }
}

 public static void main(String[] args) {
        Lucha.main(args);
    }



}


