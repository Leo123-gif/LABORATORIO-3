package ejercicio2;

public class Producto {

    private String nombre;
    private double precio;

    public Producto(String nombre, double precio) {

        this.nombre = nombre;
        setPrecio(precio);

    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {

        if (precio > 0) {
            this.precio = precio;
        } else {
            System.out.println("Precio inválido.");
        }

    }

    public void mostrarProducto() {

        System.out.println("Producto: " + nombre);
        System.out.println("Precio: Q" + precio);

    }

}
