package ejercicio2;

public class Estudiante {

    private String nombre;
    private double nota1;
    private double nota2;
    private double nota3;

    public Estudiante(String nombre, double nota1, double nota2, double nota3) {

        this.nombre = nombre;

        setNota1(nota1);
        setNota2(nota2);
        setNota3(nota3);

    }

    public void setNota1(double nota1) {

        if (nota1 >= 0 && nota1 <= 100) {
            this.nota1 = nota1;
        }

    }

    public void setNota2(double nota2) {

        if (nota2 >= 0 && nota2 <= 100) {
            this.nota2 = nota2;
        }

    }

    public void setNota3(double nota3) {

        if (nota3 >= 0 && nota3 <= 100) {
            this.nota3 = nota3;
        }

    }

    public double calcularPromedio() {

        return (nota1 + nota2 + nota3) / 3;

    }

    public void mostrarResultado() {

        System.out.println("Nombre: " + nombre);
        System.out.println("Promedio: " + calcularPromedio());

    }

}
