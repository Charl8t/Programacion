package RelacionEjercicios.CSV;

import java.io.File;
import java.util.Scanner;

import general.Persona;




public class Ejercicio8 {

//8. Utilizando un fichero CSV que contiene datos de personas separados por ‘;’, 
//vamos a crear objetos Persona que extraigan la información del fichero. 
// El fichero contiene por cada fila la siguiente información: 
// nombre;edad;teléfono;población
//Se pide crear la clase Persona completa y una clase en cuyo main se crea la 
// persona vacía y que vaya recibiendo los datos del fichero CSV y vaya mostrando 
// los datos de la persona antes de pasar a la siguiente línea. Puedes inventarte 
// los valores de las personas pero al menos el fichero tiene que tener dos líneas


    public static void main(String[] args) {
        String ruta = args.length > 0 ? args[0] : "Unidad3\\src\\RelacionEjercicios\\CSV\\personas.txt";

        CSV persona = new CSV(); 

        
        try (Scanner lector = new Scanner(new File(ruta))) {
            while (lector.hasNextLine()) {
                String linea = lector.nextLine();
                if (linea.isBlank()) {
                    continue;              
                }


                Scanner campos = new Scanner(linea);
                campos.useDelimiter(";");

                persona.setNombre(campos.next());
                persona.setEdad(campos.nextInt());
                persona.setTelefono(campos.next());
                persona.setPoblacion(campos.next());
                campos.close();

                persona.mostrarInfo();     
            }
        } catch (Exception e) {
            
            System.out.println("Error al leer el fichero: " + e.getMessage());
        }
    }
}

