package RelacionEjercicios;

public class Ejercicio1 {


//1. Crea una clase llamada País que tenga los parámetros (nombre, población, PIB),
//  con los constructores, los correspondientes getter y setters y 
// un método que devuelva el PIB per cápita, calculado como el PIB*100000 
// dividido por la población. En main haz uso de estas funciones


    


    public static void main(String[] args) {
        // 1. Constructor por defecto + setters
        Pais p1 = new Pais();
        p1.setNombre("España");
        p1.setPoblacion(48000000L);
        p1.setPib(1500000.0);
        p1.imprimir();

        // 2. Constructor por parámetros
        Pais p2 = new Pais("Portugal", 10300000L, 250000.0);
        p2.imprimir();

        // 3. Constructor por copia
        Pais p3 = new Pais(p2);
        p3.setNombre("Copia de Portugal");
        p3.imprimir();
        p2.imprimir(); // p2 no cambia: la copia es un objeto distinto

        // 4. Uso de getters y del método de PIB per cápita
        System.out.println("Población de " + p1.getNombre() + ": " + p1.getPoblacion());
        System.out.println("PIB per cápita de " + p2.getNombre() + ": " + p2.pibPerCapita());
    }



}
