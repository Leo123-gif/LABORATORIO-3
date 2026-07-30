package ejercicio2;

public class Empleado {

    private String nombre;
    private double salario;

    public Empleado(String nombre, double salario) {

        this.nombre = nombre;
        setSalario(salario);

    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {

        if (salario > 0) {
            this.salario = salario;
        } else {
            System.out.println("Salario inválido.");
        }

    }

    public void mostrarDatos() {

        System.out.println("Empleado: " + nombre);
        System.out.println("Salario: Q" + salario);

    }

}
