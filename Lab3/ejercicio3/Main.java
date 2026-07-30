package ejercicio3;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        // HERENCIA
        Perro perro = new Perro();
        perro.sonido();

        // POLIMORFISMO
        ArrayList<Animal> animales = new ArrayList<>();

        animales.add(new Perro());
        animales.add(new Gato());

        System.out.println("\nLista de animales:");

        for (Animal animal : animales) {
            animal.sonido();
        }

        // ABSTRACCIÓN
        Figura cuadrado = new Cuadrado(5);
        Figura circulo = new Circulo(3);

        System.out.println("\nÁreas:");
        System.out.println("Área del cuadrado: " + cuadrado.area());
        System.out.println("Área del círculo: " + circulo.area());

        // INTEGRACIÓN
        ArrayList<Figura> figuras = new ArrayList<>();

        figuras.add(new Cuadrado(4));
        figuras.add(new Circulo(2));
        figuras.add(new Cuadrado(8));

        System.out.println("\nLista de áreas:");

        for (Figura figura : figuras) {
            System.out.println(figura.area());
        }

        Vehiculo carro = new Carro();
        Vehiculo moto = new Moto();

        System.out.println("\nVehículos:");

        carro.arrancar();
        moto.arrancar();
    }
}