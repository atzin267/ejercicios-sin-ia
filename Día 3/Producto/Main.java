import java.util.List;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        List<Compras> compras = new ArrayList<>();
        compras.add(new Frutas("Manzana", 1.5, 100));
        compras.add(new Verdura("Zanahoria", 0.8, 200));
        compras.add(new Frutas("Plátano", 1.2, 150));
        compras.add(new Verdura("Lechuga", 1.0, 50));
        compras.add(new Frutas("Fresa", 2.0, 80));

        Compras masCaro = compras.get(0);
        double total = 0;
        for (Compras compra : compras) {
            total += compra.valorInventario();
            if (compra.precio() > masCaro.precio()) {
                masCaro = compra;
            }
        }
        System.out.println("El producto más caro es: " + masCaro.nombre() + " con un precio de: " + masCaro.precio());
        System.out.println("El valor total del inventario es: " + total);

    }
}