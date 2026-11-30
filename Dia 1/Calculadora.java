
public class Calculadora {
    public static void main(String[] args) {
        
        String operador = args.length > 0 ? args[0] : "";
        double a = args.length > 1 ? Double.parseDouble(args[1]) : 0;
        double b = args.length > 2 ? Double.parseDouble(args[2]) : 0;

        switch (operador) {
            case "sumar" -> System.out.println(sumar(a, b));
            case "restar" -> System.out.println(restar(a, b));
            case "multiplicar" -> System.out.println(multiplicar(a, b));
            case "dividir" -> System.out.println(dividir(a, b));
            default -> System.out.println("Operador no válido");
        }
    }
    public static double sumar(double a, double b) {
        return a + b;
    }
    public static double restar(double a, double b) {
        return a - b;
    }
    public static double multiplicar(double a, double b) {
        return a * b;
    }
    public 
static double dividir(double a, double b) {
        if (b == 0) {
            throw new IllegalArgumentException("No se puede dividir entre cero");
        }
        return a / b;
    }
}
