package RelacionEjercicios;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import RelacionEjercicios.JuegoCartas.Carta;
import RelacionEjercicios.JuegoCartas.Jugador;

public class Ejercicio6 {

    public static class Juego {
        private int ganadas1;
        private int ganadas2;

        public Juego() {
            ganadas1 = 0;
            ganadas2 = 0;
        }

        public void setGanadas1() {
            ganadas1++;
        }

        public void setGanadas2() {
            ganadas2++;
        }

        public int getGanadas1() {
            return ganadas1;
        }

        public int getGanadas2() {
            return ganadas2;
        }

        public void cartaAlta() {
            Jugador jugador1 = new Jugador("Charlie");
            Jugador jugador2 = new Jugador("Ordenador");
            int ronda = 1;

            while (ganadas1 < 3 && ganadas2 < 3) {
                System.out.println("Ronda " + ronda++);

                jugador1.setCarta(Carta.aleatoria());
                jugador2.setCarta(Carta.aleatoria());

                jugador1.imprimeJugador();
                jugador2.imprimeJugador();

                int valor1 = jugador1.getCarta().getValor();
                int valor2 = jugador2.getCarta().getValor();

                if (valor1 > valor2) {
                    setGanadas1();
                    System.out.println(jugador1.getNombre() + " gana la ronda.");
                } else if (valor2 > valor1) {
                    setGanadas2();
                    System.out.println(jugador2.getNombre() + " gana la ronda.");
                } else {
                    System.out.println("Empate: no se suma ninguna victoria.");
                }

                System.out.println("Marcador: " + ganadas1 + " - " + ganadas2);
            }

            if (ganadas1 == 3) {
                System.out.println(jugador1.getNombre() + " gana la partida.");
            } else {
                System.out.println(jugador2.getNombre() + " gana la partida.");
            }

            guardarResultado();
        }

        private void guardarResultado() {
            try (BufferedWriter escritor = new BufferedWriter(
                    new FileWriter("Resultados.txt", true))) {
                escritor.write(ganadas1 + " - " + ganadas2);
                escritor.newLine();
            } catch (IOException e) {
                System.out.println("No se pudo guardar el resultado: " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        Juego juego = new Juego();
        juego.cartaAlta();
    }
}

