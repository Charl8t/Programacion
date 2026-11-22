package RelacionEjercicios;

import java.io.FileReader;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class Ejercicio5 {
    
//5. Crea una clase con un procedimiento que lee el fichero heroes.json para 
// obtener un formato tabla de salida con la información los héroes de DC cuyo 
// superhero empieza por ‘G’. (utiliza startsWith("G")). 
// La letra y el fichero se pasan como parámetro

    public static void mostrarHeroes(String rutaFichero, String letra) {
        JSONParser parser = new JSONParser();

        try (FileReader lector = new FileReader(rutaFichero)){
        JSONArray heroes = (JSONArray) parser.parse(lector);

            System.out.printf("%-20s %-30s%n", "SUPERHEROE", "ALTER EGO");
            System.out.println("-----------------------------------------------");
            
            for (Object elemento : heroes) {
                JSONObject heroe = (JSONObject) elemento;
                String superhero = obtenerCampo(heroe, "superhero");
                String publisher = obtenerCampo(heroe, "publisher");
                String alterEgo = obtenerCampo(heroe, "alter_ego");
                if ("DC Comics".equals(publisher) && superhero != null && superhero.startsWith("G")) {
                    System.out.printf("%-20s %-30s%n", superhero, alterEgo == null ? "" : alterEgo);
                }
            }
            System.out.println("-----------------------------------------------");
        } catch (Exception e) {
            System.out.println("Error al leer el fichero: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        String fichero = args.length > 0 ? args[0] : "./heroes.json";
        String letra = args.length > 1 ? args[1] : "G";
        mostrarHeroes(fichero, letra);
    }

}
