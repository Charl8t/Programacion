package RelacionEjercicios;

import java.io.*;
import java.util.Scanner;

public class Ejercicio4 {

    // 4. Crea una aplicación que pida la ruta de dos ficheros de texto y de una ruta
    // de destino (solo la ruta del directorio). Debes copiar el contenido de los dos
    // ficheros en uno, además, este tendrá el nombre de los dos ficheros separados por
    // un guion bajo y se guardará en la ruta de destino que le hayamos indicado.
    // Por ejemplo, si tengo un fichero A.txt con «ABC» como contenido, un fichero
    // B.txt con «DEF» y una ruta de destino D:\, el resultado será un fichero llamado
    // A_B.txt en la ruta D:\ con el contenido
    // «ABC
    // DEF»

    public static void main(String[] args) {

//Decidir las rutas de entrada y salida

        Scanner sc = new Scanner(System.in);

        System.out.print("Ruta del primer archivo: ");
        String rutaArchivo1 = sc.nextLine();

        System.out.print("Ruta del segundo archivo: ");
        String rutaArchivo2 = sc.nextLine();

        System.out.print("Ruta del directorio destino: ");
        String rutaDestino = sc.nextLine();

        File archivo1 = new File(rutaArchivo1);
        File archivo2 = new File(rutaArchivo2);
        File directorioDestino = new File(rutaDestino);

//Mensaje de error

        if (!archivo1.exists() || !archivo2.exists()) { 
            System.out.println("Uno o ambos archivos no existen.");
            return;
        }

        if (!directorioDestino.exists()) {
            if (!directorioDestino.mkdirs()) {
                System.out.println("No se pudo crear el directorio de destino.");
                return;
            }
        }

        if (!directorioDestino.isDirectory()) {
            System.out.println("La ruta de destino no es un directorio válido.");
            return;
        }

        String nombre1 = quitarExtension(archivo1.getName());
        String nombre2 = quitarExtension(archivo2.getName());
        String nombreSalida = nombre1 + "_" + nombre2 + ".txt";
        File archivoFinal = new File(directorioDestino, nombreSalida);

        try {
            String contenido1 = leerArchivo(archivo1);
            String contenido2 = leerArchivo(archivo2);

            String contenidoFinal = contenido1;
            if (!contenidoFinal.isEmpty() && !contenido2.isEmpty()) {
                contenidoFinal += System.lineSeparator();
            }
            contenidoFinal += contenido2;

            guardarArchivo(archivoFinal, contenidoFinal);
            System.out.println("Archivo creado: " + archivoFinal.getAbsolutePath());
        } catch (IOException e) {
            System.out.println("Error al combinar los archivos.");
            e.printStackTrace();
        }
    }

    private static String leerArchivo(File archivo) throws IOException {
        StringBuilder contenido = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                contenido.append(linea);
                contenido.append(System.lineSeparator());
            }
        }
        return contenido.toString();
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



}
