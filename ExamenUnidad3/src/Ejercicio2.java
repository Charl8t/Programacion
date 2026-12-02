import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;
import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner sc = new Scanner(System.in);
        System.out.print("Nombre del primer mago: ");
        Mago mago1 = new Mago(sc.nextLine(), 100, new Hechizo("Hechizo 1", 10, 30));
        Mago mago2 = new Mago(mago1);
        mago2.setNombre("Mago enemigo");
        mago2.setHechizo(new Hechizo("Hechizo 2", 15, 25));

        int turno = random.nextInt(2) + 1;
        try (BufferedWriter escritor = new BufferedWriter(new FileWriter("enfrentamientos.txt", true))) {
            registrar(escritor, "========== NUEVO ENFRENTAMIENTO ==========");
            registrar(escritor, "Mago 1: " + mago1.getNombre());
            registrar(escritor, "Mago 2: " + mago2.getNombre());
            registrarEstado(escritor, mago1, mago2);

            while (mago1.getVida() > 0 && mago2.getVida() > 0) {
                Mago atacante = turno == 1 ? mago1 : mago2;
                Mago defensor = turno == 1 ? mago2 : mago1;
                atacar(escritor, atacante, defensor, mago1, mago2, false);

                if (defensor.getVida() > 0 && random.nextInt(5) + 1 > 4) {
                    atacar(escritor, defensor, atacante, mago1, mago2, true);
                }
                turno = turno == 1 ? 2 : 1;
            }

            Mago ganador = mago1.getVida() > 0 ? mago1 : mago2;
            registrar(escritor, "GANADOR: " + ganador.getNombre());
            registrar(escritor, "========== FIN DEL ENFRENTAMIENTO ==========");
        } catch (IOException e) {
            System.out.println("No se pudo guardar el resultado: " + e.getMessage());
        }
        sc.close();
    }

    private static void atacar(BufferedWriter escritor, Mago atacante, Mago defensor,
                               Mago mago1, Mago mago2, boolean represalia) throws IOException {
        defensor.recibirDanio(atacante.getDanio());
        String accion = represalia ? " realiza represalia a " : " ataca a ";
        registrar(escritor, atacante.getNombre() + accion + defensor.getNombre() + " con "
                + atacante.getHechizo().getNombre() + " causando " + atacante.getDanio() + " de daño.");
        registrarEstado(escritor, mago1, mago2);
    }

    private static void registrarEstado(BufferedWriter escritor, Mago mago1, Mago mago2)
            throws IOException {
        registrar(escritor, mago1.getNombre() + " (Vida: " + mago1.getVida() + ") | "
                + mago2.getNombre() + " (Vida: " + mago2.getVida() + ")");
    }

    private static void registrar(BufferedWriter escritor, String texto) throws IOException {
        System.out.println(texto);
        escritor.write(texto);
        escritor.newLine();
    }

    public static class Hechizo {
        private String nombre;
        private int poder;

        public Hechizo(String nombre, int minimo, int maximo) {
            this.nombre = nombre;
            this.poder = new Random().nextInt(maximo - minimo + 1) + minimo;
        }

        public String getNombre() { return nombre; }
        public void setNombre(String nombre) { this.nombre = nombre; }
        public int getPoder() { return poder; }
        public void setPoder(int poder) { this.poder = poder; }

        @Override
        public String toString() { return nombre + " (Poder: " + poder + ")"; }
    }

    public static class Mago {
        private String nombre;
        private int vida;
        private Hechizo hechizo;

        public Mago() { this("Mago", 100, null); }
        public Mago(String nombre) { this(nombre, 100, null); }
        public Mago(String nombre, int vida, Hechizo hechizo) {
            this.nombre = nombre;
            this.vida = vida;
            this.hechizo = hechizo;
        }
        public Mago(Mago otro) { this(otro.nombre, otro.vida, otro.hechizo); }

        public String getNombre() { return nombre; }
        public void setNombre(String nombre) { this.nombre = nombre; }
        public int getVida() { return vida; }
        public void setVida(int vida) { this.vida = vida; }
        public Hechizo getHechizo() { return hechizo; }
        public void setHechizo(Hechizo hechizo) { this.hechizo = hechizo; }
        public int getDanio() { return hechizo.getPoder(); }
        public void recibirDanio(int danio) { vida = Math.max(0, vida - danio); }

        @Override
        public String toString() { return nombre + " (Vida: " + vida + ") - " + hechizo; }
    }
}
}