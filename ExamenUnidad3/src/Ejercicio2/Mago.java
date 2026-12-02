package Ejercicio2;

public class Mago {
    
private String nombre;
private int vida;
private Hechizo hechizo;
private int danio = hechizo.getPoder();

public Mago(){ this("Mago", 100, new Hechizo()); }
 
    public Mago(String nombre, int vida, Hechizo hechizo) {
        this.nombre = nombre;
        this.vida = vida;
        this.hechizo = hechizo;
        this.danio = danio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public Hechizo getHechizo() {
        return hechizo;
    }

    public void setHechizo(Hechizo hechizo) {
        this.hechizo = hechizo;
    }

    public int getDanio() {
        return danio;
    }

    public void setDanio(int danio) {
        this.danio = danio;
    }






}
