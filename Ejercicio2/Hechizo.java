package Ejercicio2;

import java.util.Random;

public class Hechizo {
    
private String nombre;
private int poder;
private static final Random random = new Random();




public Hechizo() { this("Hechizo", random.nextInt(30 - 10 + 1) + 10); }

    public Hechizo(String nombre, int poder) {
        this.nombre = nombre;
        this.poder = poder;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getPoder() {
        return poder;
    }

    public void setPoder(int poder) {
        this.poder = poder;
    }
    public void mostrarInfo() {
        System.out.println("Hechizo " + nombre + " | poder: " + poder);
    }

}
