import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;

public class Main {
    public static void main(String[] args) {

        List<Verdura> lista = new ArrayList<>();
        lista.add(new Verdura(1L, "Lechuga", 1.5, 100));
        lista.add(new Verdura(2L, "Tomate", 2.0, 50));
        lista.add(new Verdura(3L, "Zanahoria", 1.5, 200));
        lista.add(new Verdura(4L, "Pepino", 1.2, 80));
        lista.add(new Verdura(5L, "Cebolla", 1.3, 150));

        List<String> nombres = lista.stream()
        .filter(v -> v.precio() > 1.2)
        .sorted(Comparator.comparing(Verdura::nombre))
        .map(Verdura::nombre)
        .toList();
System.out.println(nombres);
    }

}
