package ejercicio2;

public class Cuenta {

    private double saldo;

    public Cuenta(double saldo) {
        this.saldo = saldo;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double cantidad) {

        if (cantidad > 0) {
            saldo += cantidad;
        }

    }

    public void retirar(double cantidad) {

        if (cantidad <= saldo) {
            saldo -= cantidad;
        } else {
            System.out.println("Fondos insuficientes.");
        }

    }

    public void mostrarSaldo() {
        System.out.println("Saldo: Q" + saldo);
    }

}
