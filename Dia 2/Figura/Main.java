public class Main {
    public static void main(String[] args) {
        Figura[] figuras = {new Circulo(2), new Rectangulo(3, 4)};
        for (Figura f : figuras) {
            System.out.println(f.getNombre() + ": " + f.area());
        }
    }
}
