import java.util.List;
import java.util.Set;
import java.util.HashSet;

public class Main {
    public static void main(String[] args) {
        List<Integer> numeros = List.of(1, 2, 3, 4, 5, 1, 2, 3);
        Set<Integer> numerosUnicos = new HashSet<>(numeros);
        System.out.println("Números: " + numeros);
        System.out.println("Números únicos: " + numerosUnicos);
    }
}

