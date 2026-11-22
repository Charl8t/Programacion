package RelacionEjercicios.JuegoMonstruos;

public class Monstruo {

private String nombre;
private int vida;
private int ataque;


    public Monstruo() { this("Monstruo", 100, 10); }
 
    public Monstruo(String nombre, int vida, int ataque) {
        this.nombre = nombre;
        this.vida = vida;
        this.ataque = ataque;
    }

public Monstruo(Monstruo o) { this(o.nombre, o.vida, o.ataque); }
 
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public int getVida() { return vida; }
    public void setVida(int vida) { this.vida = Math.max(0, vida); }
    public int getAtaque() { return ataque; }
    public void setAtaque(int ataque) { this.ataque = ataque; }
 
    public boolean estaVivo() { return vida > 0; }
 
    public void recibirDano(int dano) { setVida(vida - dano); }
 
    public void mostrarInfo() {
        System.out.println("Monstruo " + nombre + " | vida: " + vida + " | ataque: " + ataque);
    }



}
