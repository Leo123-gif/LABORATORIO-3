import java.util.Scanner;

public class Principal {

    static Scanner teclado = new Scanner(System.in);

    public static void main(String[] args) {

        int opcion;

        do {

            System.out.println("\n==============================");
            System.out.println(" LABORATORIO NIVEL 1");
            System.out.println("==============================");
            System.out.println("1. Dividir entre cero");
            System.out.println("2. Validar entrada numerica");
            System.out.println("3. Convertir texto a numero");
            System.out.println("4. Mensaje personalizado");
            System.out.println("5. Uso de finally");
            System.out.println("6. Numero positivo");
            System.out.println("7. Metodo que lanza excepcion");
            System.out.println("8. Manejar excepcion");
            System.out.println("9. Validar edad");
            System.out.println("10. Validar contrasena");
            System.out.println("11. indice fuera de rango");
            System.out.println("12. Multiples excepciones");
            System.out.println("13. Continuar...");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");

            try {

                opcion = Integer.parseInt(teclado.nextLine());

                switch (opcion) {

                    case 1:
                        ejercicio1();
                        break;

                    case 2:
                        ejercicio2();
                        break;

                    case 3:
                        ejercicio3();
                        break;

                    case 4:
                        ejercicio4();
                        break;

                    case 5:
                        ejercicio5();
                        break;

                    case 6:
                        ejercicio6();
                        break;

                    case 7:
                        ejercicio7();
                        break;

                    case 8:
                        ejercicio8();
                        break;

                    case 9:
                        ejercicio9();
                        break;

                    case 10:
                        ejercicio10();
                        break;

                    case 11:
                        ejercicio11();
                        break;

                    case 12:
                        ejercicio12();
                        break;

                    case 13:
                        System.out.println("Continua en la Parte 3.");
                        break;

                    case 0:
                        System.out.println("Programa finalizado.");
                        break;

                    default:
                        System.out.println("Opcion invalida.");

                }

            } catch (Exception e) {

                System.out.println("Debe ingresar un numero.");

                opcion = -1;

            }

        } while (opcion != 0);

    }

    //================ EJERCICIO 1 =================

    static void ejercicio1() {

        try {

            System.out.print("Primer numero: ");
            int a = Integer.parseInt(teclado.nextLine());

            System.out.print("Segundo numero: ");
            int b = Integer.parseInt(teclado.nextLine());

            System.out.println("Resultado = " + Validaciones.dividir(a, b));

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

    }

    //================ EJERCICIO 2 =================

    static void ejercicio2() {

        try {

            System.out.print("Ingrese un numero: ");

            int numero = Integer.parseInt(teclado.nextLine());

            System.out.println("Numero: " + numero);

        } catch (NumberFormatException e) {

            System.out.println("Debe ingresar unicamente numeros.");

        }

    }

    //================ EJERCICIO 3 =================

    static void ejercicio3() {

        try {

            String texto = "Hola";

            int numero = Integer.parseInt(texto);

            System.out.println(numero);

        } catch (NumberFormatException e) {

            System.out.println("No se puede convertir texto a numero.");

        }

    }

    //================ EJERCICIO 4 =================

    static void ejercicio4() {

        try {

            throw new Exception("Mensaje personalizado.");

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

    }

    //================ EJERCICIO 5 =================

    static void ejercicio5() {

        try {

            int a = 10 / 2;

            System.out.println(a);

        } finally {

            System.out.println("Este mensaje siempre se muestra.");

        }

    }

    //================ EJERCICIO 6 =================

    static void ejercicio6() {

        try {

            System.out.print("Ingrese un numero positivo: ");

            int numero = Integer.parseInt(teclado.nextLine());

            Validaciones.validarPositivo(numero);

            System.out.println("Numero valido.");

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

    }

    //================ EJERCICIO 7 =================

    static void ejercicio7() {

        try {

            Validaciones.validarPositivo(-10);

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

    }

    //================ EJERCICIO 8 =================

    static void ejercicio8() {

        try {

            Validaciones.validarPositivo(-5);

        } catch (ExcepcionPersonalizada e) {

            System.out.println("Excepcion controlada: " + e.getMessage());

        }

    }

    //================ EJERCICIO 9 =================

    static void ejercicio9() {

        try {

            System.out.print("Edad: ");

            int edad = Integer.parseInt(teclado.nextLine());

            Validaciones.validarEdad(edad);

            System.out.println("Edad valida.");

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

    }

    //================ EJERCICIO 10 =================

    static void ejercicio10() {

        try {

            System.out.print("Contrasena: ");

            String pass = teclado.nextLine();

            Validaciones.validarPassword(pass);

            System.out.println("Contrasena correcta.");

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

    }

    //================ EJERCICIO 11 =================

    static void ejercicio11() {

        try {

            int[] numeros = {10,20,30};

            System.out.println(numeros[5]);

        } catch (ArrayIndexOutOfBoundsException e) {

            System.out.println("indice fuera del arreglo.");

        }

    }

    //================ EJERCICIO 12 =================

    static void ejercicio12() {

        try {
            

            String texto = null;
            

            System.out.println(texto.length());

        }

        catch (NullPointerException e) {

            System.out.println("Objeto nulo.");

        }

        catch (Exception e) {

            System.out.println("Otra excepcion.");

        }

    }

}