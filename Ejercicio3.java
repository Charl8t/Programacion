import java.io.*;
import java.util.Scanner;

public class Ejercicio3 {
    
// 3. Crea una clase con un método estático llamado mezclaFicheros(fichero1,fichero2) de manera que 
// va a leer dos ficheros de entrada y genera un fichero de salida, cuyo nombre se le indicará por 
// teclado, y que contiene la mezcla como el ejemplo siguiente. Los nombres de fichero1 y fichero2 se 
// lo darás tú con la ruta. Antes de nada, comprobarás que son ficheros y existen. (2,5 puntos)
// fichero1
// Hola
// Me llamo Juan
// Tengo 20 años
// fichero2
// Buenos días
// Me llamo Ana
// Tengo 22 años
// Estudio DAW
// Hola
// Buenos días
// Me llamo Juan
// Me llamo Ana
// Tengo 20 años
// Tengo 22 años
// Estudio DAW
// salida


public class mezclaFicheros {
    public static void mezclaFicheros(String archivo1, String archivo2, String salida) throws IOException {


  Scanner sc = new Scanner(System.in);


    try{
        System.out.print("Introduce la ruta del primer archivo: ");
        String rutaArchivo1 = sc.nextLine();
        System.out.print("Introduce el nombre del primer archivo: ");
        String nombreArchivo1 = sc.nextLine();

        System.out.print("Introduce la ruta del segundo archivo: ");
        String rutaArchivo2 = sc.nextLine();
        System.out.print("Introduce el nombre del segundo archivo: ");
        String nombreArchivo2 = sc.nextLine();

        System.out.print("Ruta del directorio destino: ");
        String rutaDestino = sc.nextLine();
        System.out.print("Introduce el nombre del archivo de salida: ");
        String nombreSalida = sc.nextLine();



    }finally {
        sc.close();
    }


 try {
            String contenido1 = leerArchivo(archivo1);
            String contenido2 = leerArchivo(archivo2);
            String contenidoFinal = contenido1;
            if (!contenidoFinal.isEmpty() && !contenido2.isEmpty()) {
                contenidoFinal += System.lineSeparator();
            }
            contenidoFinal += contenido2;
            File archivoFinal;
            guardarArchivo(archivoFinal, contenidoFinal);
            System.out.println("Archivo creado: " + archivoFinal.getAbsolutePath());
        } catch (IOException e) {
            System.out.println("Error al mezclar los ficheros: " + e.getMessage());
        }

StringBuilder contenidoFinal = new StringBuilder();
        String linea1;
        String linea2;
try (BufferedReader br1 = new BufferedReader(new FileReader(archivo1));
     BufferedReader br2 = new BufferedReader(new FileReader(archivo2))) {
            while ((linea1 = br1.readLine()) != null || (linea2 = br2.readLine()) != null) {
                if (linea1 != null) {
                    contenidoFinal.append(linea1).append(System.lineSeparator());
                }
            if (linea2 != null) {
                contenidoFinal.append(linea2).append(System.lineSeparator());
            }
        }

          return contenidoFinal.toString();
    }catch (IOException e) {
            System.out.println("Error al mezclar los ficheros: " + e.getMessage());
        }


    private static String leerArchivo(String archivo1) {
        throw new UnsupportedOperationException("Unimplemented method 'leerArchivo'");
    }


    private static void guardarArchivo(File archivo, String contenido) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(archivo))) {
            writer.write(contenido);
        }
    }

    private static String quitarExtension(String nombreArchivo) {
        int punto = nombreArchivo.lastIndexOf('.');
        if (punto > 0) {
            return nombreArchivo.substring(0, punto);
        }
        return nombreArchivo;
    }






public static void main(String[] args) {

  try {
            mezclaFicheros();
 } catch (IOException e) {
            System.out.println("Error al mezclar los ficheros: " + e.getMessage());
        }


}
}
}
