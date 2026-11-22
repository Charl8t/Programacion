package RelacionEjercicios.JuegoMonstruos;

public class Heroe {
    
private String nombre;
private int vida;
private int ataque;

 
public Heroe() { this("Heroe", 100, 10); }
 
    public Heroe(String nombre, int vida, int ataque) {
        this.nombre = nombre;
        this.vida = vida;
        this.ataque = ataque;
    }
 
    public Heroe(Heroe o) { this(o.nombre, o.vida, o.ataque); }
 
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public int getVida() { return vida; }
    public void setVida(int vida) { this.vida = Math.max(0, vida); } // la vida nunca es negativa
    public int getAtaque() { return ataque; }
    public void setAtaque(int ataque) { this.ataque = ataque; }
 
    // Está vivo mientras le quede vida: lo usa Lucha para saber cuándo parar
    public boolean estaVivo() { return vida > 0; }
 
    // recibirDaño (sin ñ en el nombre para evitar problemas de codificación del fichero)
    public void recibirDano(int dano) { setVida(vida - dano); }
 
    public void mostrarInfo() {
        System.out.println("Heroe " + nombre + " | vida: " + vida + " | ataque: " + ataque);
    }

}
