package RelacionEjercicios.JuegoCartas;

import java.util.Random;

public class Carta {

private int valor;
private Palo palo;


public enum Palo {Oros, Copas, Espadas, Bastos}

    // Constructor por defecto
    public Carta() {
        this.valor = 1;
        this.palo = Palo.Oros;
    }

    public Carta(int valor, Palo palo) {
        setValor(valor); 
        this.palo = palo;
    }

        // Constructor por copia
    public Carta(Carta otra) {
        this.valor = otra.valor;
        this.palo = otra.palo;
    }

    public int getValor() {
        return valor;
    }

    // Genera carta aleatoria
    public static Carta aleatoria() {
        int valor = random.nextInt(12) + 1;
        Palo palo = Palo.values()[random.nextInt(4)];
        return new Carta(valor, palo);
    }
 


    public void setValor(int valor) {
        this.valor = valor;
        if (valor >= 1 && valor <= 12) {
            this.valor = valor;
        }
    }

    public Palo getPalo() {
        return palo;
        
    }

    public void setPalo(Palo palo) {
        this.palo = palo;
    }

    public void imprimeCarta() {
        System.out.println(valor + " de " + palo);
    }

private static final Random random = new Random();



}



    // Carta c = new Carta(7, Palo.COPAS);
    // c.getValor();
    // c.setValor(10);
    // c.getPalo();






