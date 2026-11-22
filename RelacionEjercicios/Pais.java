package RelacionEjercicios;

public class Pais {

    // Atributos privados (encapsulación)
    private String nombre;
    private long poblacion;
    private double pib;

    // Constructor por defecto
    public Pais() {
        this.nombre = "";
        this.poblacion = 0;
        this.pib = 0.0;
    }

    // Constructor por parámetros
    public Pais(String nombre, long poblacion, double pib) {
        this.nombre = nombre;
        this.poblacion = poblacion;
        this.pib = pib;
    }

    // Constructor por copia (crea un objeto nuevo con los mismos valores)
    public Pais(Pais otro) {
        this.nombre = otro.nombre;
        this.poblacion = otro.poblacion;
        this.pib = otro.pib;
    }

    // Getters y setters
    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public long getPoblacion() {
        return this.poblacion;
    }

    public void setPoblacion(long poblacion) {
        this.poblacion = poblacion;
    }

    public double getPib() {
        return this.pib;
    }

    public void setPib(double pib) {
        this.pib = pib;
    }

    // PIB per cápita = PIB * 100000 / población
    public double pibPerCapita() {
        if (this.poblacion == 0) {
            return 0; // evitamos dividir entre cero
        }
        return (this.pib * 100000) / this.poblacion;
    }

    // Para mostrar la información del objeto
    public void imprimir() {
        System.out.printf("%s -> Población: %d | PIB: %.2f | PIB per cápita: %.2f%n",
                nombre, poblacion, pib, pibPerCapita());
    }

}
