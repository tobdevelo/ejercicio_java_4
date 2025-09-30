package proyecto_7;

public class CuentaBancaria {
    private double numeroCuenta;
    private double saldo;
    public String tipoCuenta;

    public CuentaBancaria() {
        this.numeroCuenta = 0.0;
        this.saldo = 0.0;
        this.tipoCuenta = "desconocido";
    }
    public CuentaBancaria(double numeroCuenta, String tipoCuenta, double saldoInicial) {
        this.numeroCuenta = numeroCuenta;
        this.tipoCuenta = tipoCuenta;
        setSaldo(saldoInicial);
    }
    public double getSaldo() {
        return saldo;
    }
    public void setSaldo(double nuevoSaldo) {
        if (nuevoSaldo >= 0) {
            this.saldo = nuevoSaldo;
            System.out.println("Saldo actualizado correctamente.");
        } else {
            System.out.println("Error, El saldo no puede ser un valor negativo. No se realizó la modificación.");
        }
    }
    public void mostrarInfoCuenta() {
        System.out.println("Número de cuenta: " + this.numeroCuenta);
        System.out.println("Tipo de cuenta: " + this.tipoCuenta);
        System.out.println("Saldo: " + this.saldo);
    }
}
