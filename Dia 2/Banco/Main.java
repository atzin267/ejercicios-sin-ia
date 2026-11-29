public class Main {
    public static void main(String[] args) {
        CuentaBancaria c = new CuentaBancaria("Atzin", 1000);
        c.depositar(500);
        c.retirar(700);
        System.out.println(c.getTitular() + ": " + c.getSaldo());

        try {
            c.retirar(5000);
        } catch (SaldoInsuficienteException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            c.depositar(-10);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        c.retirar(800);
        System.out.println(c.getTitular() + ": " + c.getSaldo());
    }
}
