package RelacionEjercicios;

public class Ejercicio2 {
   
//2. Construir una clase Racional que permita representar y manipular números 
// racionales. Un número racional permite representar la relación a/b entre 
// dos números enteros siendo a el numerador y b el denominador (distinto de cero). 
// Se deben implementar los siguientes métodos para la clase Racional: 
//  asignaNumerador(int x), asignaDenominador(int y), imprimirRacional(), 
// las operaciones de suma, resta, producto y división y esIgual(Racional b).
//  En main haz uso de ellas

 public static void main(String[] args) {
        // constructor por parámetros
        Racional uno = new Racional(1, 2);
        Racional dos = new Racional(3, 4);
 
        // constructor por defecto 
        Racional tres = new Racional();
        tres.asignaNum(2);
        tres.asignaDen(4);   
 
        System.out.print("uno = ");  uno.imprimirRacional();
        System.out.print("dos = ");  dos.imprimirRacional();
        System.out.print("tres = "); tres.imprimirRacional();
 


        System.out.print("uno + dos = "); uno.sumar(dos).imprimirRacional();           // 5/4
        System.out.print("uno - dos = "); uno.restar(dos).imprimirRacional();          // -1/4
        System.out.print("uno * dos = "); uno.multiplicar(dos).imprimirRacional();     // 3/8
        System.out.print("uno / dos = "); uno.dividir(dos).imprimirRacional();         // 2/3
 
        System.out.println("uno es igual a tres? " + uno.esIgual(tres));   // true
        System.out.println("uno es igual a dos?  " + uno.esIgual(dos));    // false
 
        // constructor por copia
        Racional copia = new Racional(uno);
        copia.asignaNum(7);
        System.out.print("copia = "); copia.imprimirRacional();
        System.out.print("uno (sin cambios) = "); uno.imprimirRacional();
 
        // error denominador 0
        try {
            new Racional(1, 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error controlado: " + e.getMessage());
        }
    }


}
