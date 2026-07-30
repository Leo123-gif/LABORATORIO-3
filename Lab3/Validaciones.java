public class Validaciones {

    // Ejercicio 1 y 18
    public static int dividir(int a, int b) throws ArithmeticException {

        if (b == 0) {
            throw new ArithmeticException("No se puede dividir entre cero.");
        }

        return a / b;
    }

    // Ejercicio 6 y 7
    public static void validarPositivo(int numero) throws ExcepcionPersonalizada {

        if (numero < 0) {
            throw new ExcepcionPersonalizada("El numero no puede ser negativo.");
        }

    }

    // Ejercicio 9
    public static void validarEdad(int edad) throws ExcepcionPersonalizada {

        if (edad < 0) {
            throw new ExcepcionPersonalizada("La edad no puede ser negativa.");
        }

    }

    // Ejercicio 10
    public static void validarPassword(String password) throws ExcepcionPersonalizada {

        if (password.length() < 8) {
            throw new ExcepcionPersonalizada("La contrasena debe tener minimo 8 caracteres.");
        }

    }

    // Ejercicio 13 y 20
    public static void lanzarError() throws ExcepcionPersonalizada {

        throw new ExcepcionPersonalizada("Error generado manualmente con throw.");

    }

    // Ejercicio 16
    public static void validarTexto(String texto) throws ExcepcionPersonalizada {

        if (texto.trim().isEmpty()) {
            throw new ExcepcionPersonalizada("El texto esta vacio.");
        }

    }

    // Ejercicio 21
    public static void validarCorreo(String correo) throws ExcepcionPersonalizada {

        if (!correo.contains("@") || !correo.contains(".")) {
            throw new ExcepcionPersonalizada("Correo electronico invalido.");
        }

    }

    // Ejercicio 19
    public static void validarMayor100(int numero) throws ExcepcionPersonalizada {

        if (numero <= 100) {
            throw new ExcepcionPersonalizada("El numero debe ser mayor que 100.");
        }

    }

    // Ejercicio 22
    public static void validarLongitud(String texto) throws ExcepcionPersonalizada {

        if (texto.length() < 5) {
            throw new ExcepcionPersonalizada("El texto debe tener al menos 5 caracteres.");
        }

    }

}