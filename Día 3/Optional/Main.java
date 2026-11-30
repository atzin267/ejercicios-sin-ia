import java.util.List;
import java.util.ArrayList;
import java.util.Optional;

public class Main {

    public static void main(String[] args) {
        List<Verdura> lista = new ArrayList<>();
        lista.add(new Verdura(1L, "Lechuga", 0.8, 50));
        lista.add(new Verdura(2L, "Zanahoria", 0.5, 100));
        lista.add(new Verdura(3L, "Tomate", 1.2, 30));

        Optional<Verdura> verduraEncontrada = buscarPorId(lista, 2L);
        if (verduraEncontrada.isPresent()) {
            System.out.println("Encontrada: " + verduraEncontrada.get().nombre());
        } else {
            System.out.println("No encontrada");
        }

        Optional<Verdura> otra = buscarPorId(lista, 99L);
        if (otra.isPresent()) {
            System.out.println("Encontrada: " + otra.get().nombre());
        } else {
            System.out.println("No encontrada");
        }
    }

    static Optional<Verdura> buscarPorId(List<Verdura> lista, Long id) {
        for (Verdura verdura : lista) {
            if (verdura.id().equals(id)) {
                return Optional.of(verdura);
            }
        }
        return Optional.empty();
    }
}