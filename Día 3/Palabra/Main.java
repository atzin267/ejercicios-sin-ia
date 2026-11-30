import java.util.Map;
import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        Map<String, Integer> palabras = new HashMap<>();
        String frase = "El perro, el gato y el pez";
        for (String palabra : frase.split(" ")){
            palabras.put(palabra, palabras.getOrDefault(palabra, 0) + 1);
        }
        System.out.println(palabras);
    }
}
