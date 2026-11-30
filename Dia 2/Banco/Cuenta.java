
public class Cuenta {

    private String nombre;
    private double cuenta;

    // Constructor: mismo nombre que la clase, SIN tipo de retorno
    public Cuenta(String nombre) {
        this.nombre = nombre;
        this.cuenta = 0;
    }

    // Getter: para LEER un atributo private
    public String getNombre() {
        return nombre;
    }

    public double getCuenta() {
        return cuenta;
    }

    // Método normal: SIN static, porque pertenece a cada objeto
    public void depositar(double monto) {
        if (monto <= 0) {
            System.out.println("Monto inválido");
            return;
        }
        cuenta += monto;
    }
    
    public void retirar(double monto) {
        if (monto <= 0 || monto > cuenta) {
            System.out.println("Retiro inválido");
            return;
        }
        cuenta -= monto;
    }
}