package ejercicio2;

import java.util.ArrayList;


public class Main {
    public static void main(String[] args) {

        // ================= PERSONA =================
        System.out.println("===== PERSONA =====");

        Persona persona = new Persona("Leandro", 19);
        persona.mostrarDatos();

        persona.setEdad(-5); // Edad inválida
        persona.mostrarDatos();


        // ================= CUENTA =================
        System.out.println("\n===== CUENTA =====");

        Cuenta cuenta = new Cuenta(1000);

        cuenta.mostrarSaldo();

        cuenta.depositar(500);
        cuenta.mostrarSaldo();

        cuenta.retirar(300);
        cuenta.mostrarSaldo();

        cuenta.retirar(5000); // No permitido


        // ================= PRODUCTOS =================
        System.out.println("\n===== PRODUCTOS =====");

        ArrayList<Producto> productos = new ArrayList<>();

        productos.add(new Producto("Mouse", 120));
        productos.add(new Producto("Teclado", 250));
        productos.add(new Producto("Monitor", 1800));

        for (Producto p : productos) {
            p.mostrarProducto();
        }


        // ================= ESTUDIANTE =================
        System.out.println("\n===== ESTUDIANTE =====");

        Estudiante estudiante = new Estudiante("Carlos", 80, 90, 100);

        estudiante.mostrarResultado();


        // ================= EMPLEADOS =================
        System.out.println("\n===== EMPLEADOS =====");

        Empleado e1 = new Empleado("Ana", 4500);
        Empleado e2 = new Empleado("Luis", 5200);

        e1.mostrarDatos();
        e2.mostrarDatos();
    }
}