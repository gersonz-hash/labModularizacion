import java.util.Scanner;
import java.util.Random;

public class labModularizacion {

    static Scanner entrada = new Scanner(System.in);

    public static void main(String[] args) {

        int opcion;

        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1:
                    calculadora();
                    break;
                case 2:
                    validarContrasena();
                    break;
                case 3:
                    numeroPrimo();
                    break;
                case 4:
                    sumaPares();
                    break;
                case 5:
                    conversionTemperatura();
                    break;
                case 6:
                    contadorVocales();
                    break;
                case 7:
                    calcularFactorial();
                    break;
                case 8:
                    juegoAdivinanza();
                    break;
                case 9:
                    intercambioNumeros();
                    break;
                case 10:
                    tablaMultiplicar();
                    break;
                case 0:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 0);

        entrada.close();
    }

    // ======== MENU =======

    public static void mostrarMenu() {
        System.out.println("\n===== MENÚ PRINCIPAL =====");
        System.out.println("1. Calculadora básica");
        System.out.println("2. Validación de contraseña");
        System.out.println("3. Número primo");
        System.out.println("4. Suma de números pares");
        System.out.println("5. Conversión de temperatura");
        System.out.println("6. Contador de vocales");
        System.out.println("7. Factorial");
        System.out.println("8. Juego de adivinanza");
        System.out.println("9. Intercambiar números");
        System.out.println("10. Tabla de multiplicar");
        System.out.println("0. Salir");
    }

    // ======= VALIDACIONES ======

    public static int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Integer.parseInt(entrada.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingrese un número entero válido.");
            }
        }
    }

    public static double leerDouble(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Double.parseDouble(entrada.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingrese un número válido.");
            }
        }
    }

    // ====== 1 CALCULADORA =======
    public static void calculadora() {

        double a = leerDouble("Ingrese primer número: ");
        double b = leerDouble("Ingrese segundo número: ");

        System.out.println("1. Suma");
        System.out.println("2. Resta");
        System.out.println("3. Multiplicación");
        System.out.println("4. División");

        int opcion = leerEntero("Seleccione operación: ");

        switch (opcion) {
            case 1:
                System.out.println("Resultado: " + sumar(a, b));
                break;
            case 2:
                System.out.println("Resultado: " + restar(a, b));
                break;
            case 3:
                System.out.println("Resultado: " + multiplicar(a, b));
                break;
            case 4:
                if (b != 0)
                    System.out.println("Resultado: " + dividir(a, b));
                else
                    System.out.println("Error: No se puede dividir entre cero.");
                break;
            default:
                System.out.println("Operación inválida.");
        }
    }

    public static double sumar(double a, double b) {
        return a + b;
    }

    public static double restar(double a, double b) {
        return a - b;
    }

    public static double multiplicar(double a, double b) {
        return a * b;
    }

    public static double dividir(double a, double b) {
        return a / b;
    }

    // ======= 2️ CONTRASEÑA ========

    public static void validarContrasena() {
        String password;

        do {
            System.out.print("Ingrese contraseña: ");
            password = entrada.nextLine();

            if (!password.equals("1234")) {
                System.out.println("Contraseña incorrecta.");
            }

        } while (!password.equals("1234"));

        System.out.println("Acceso concedido.");
    }

    // ======= 3️ PRIMO =========

    public static void numeroPrimo() {
        int numero = leerEntero("Ingrese un número: ");

        if (esPrimo(numero))
            System.out.println("Es primo.");
        else
            System.out.println("No es primo.");
    }

    public static boolean esPrimo(int n) {
        if (n <= 1) return false;

        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0)
                return false;
        }
        return true;
    }

    // ======= 4️ SUMA DE NUMEROS PARES ===========

    public static void sumaPares() {
        int suma = 0;
        int numero;

        while (true) {
            numero = leerEntero("Ingrese número (0 para salir): ");

            if (numero == 0)
                break;

            if (numero % 2 == 0)
                suma += numero;
        }

        System.out.println("Suma de números pares: " + suma);
    }

    // ========= 5️ TEMPERATURA ==========

    public static void conversionTemperatura() {
        System.out.println("1. Celsius a Fahrenheit");
        System.out.println("2. Fahrenheit a Celsius");

        int opcion = leerEntero("Seleccione opción: ");

        if (opcion == 1) {
            double c = leerDouble("Ingrese grados Celsius: ");
            System.out.println("Resultado: " + ((c * 9 / 5) + 32));
        } else if (opcion == 2) {
            double f = leerDouble("Ingrese grados Fahrenheit: ");
            System.out.println("Resultado: " + ((f - 32) * 5 / 9));
        } else {
            System.out.println("Opción inválida.");
        }
    }

    // ======== 6️ VOCALES ==========

    public static void contadorVocales() {
        System.out.print("Ingrese texto: ");
        String texto = entrada.nextLine().toLowerCase();

        int contador = 0;

        for (int i = 0; i < texto.length(); i++) {
            char letra = texto.charAt(i);

            if (letra == 'a' || letra == 'e' || letra == 'i' ||
                    letra == 'o' || letra == 'u') {
                contador++;
            }
        }

        System.out.println("Cantidad de vocales: " + contador);
    }

    // ======= 7️ FACTORIAL ========

    public static void calcularFactorial() {
        int numero = leerEntero("Ingrese número: ");

        if (numero < 0) {
            System.out.println("No se permite número negativo.");
            return;
        }

        long factorial = 1;

        for (int i = 1; i <= numero; i++) {
            factorial *= i;
        }

        System.out.println("Factorial: " + factorial);
    }

    // ========= 8️ ADIVINANZA ==========

    public static void juegoAdivinanza() {
        Random random = new Random();
        int numeroSecreto = random.nextInt(100) + 1;
        int intento;

        do {
            intento = leerEntero("Adivine el número (1-100): ");

            if (intento < numeroSecreto)
                System.out.println("El número es mayor.");
            else if (intento > numeroSecreto)
                System.out.println("El número es menor.");

        } while (intento != numeroSecreto);

        System.out.println("¡Correcto!");
    }

    // ========== 9️ PASO POR REFERENCIA ===========

    static class Numero {
        int valor;
    }

    public static void intercambioNumeros() {
        Numero a = new Numero();
        Numero b = new Numero();

        a.valor = leerEntero("Ingrese primer número: ");
        b.valor = leerEntero("Ingrese segundo número: ");

        System.out.println("Antes del intercambio:");
        System.out.println("A = " + a.valor);
        System.out.println("B = " + b.valor);

        intercambiar(a, b);

        System.out.println("Después del intercambio:");
        System.out.println("A = " + a.valor);
        System.out.println("B = " + b.valor);
    }

    public static void intercambiar(Numero x, Numero y) {
        int temp = x.valor;
        x.valor = y.valor;
        y.valor = temp;
    }

    // =========== 10 TABLA ===========

    public static void tablaMultiplicar() {
        int numero = leerEntero("Ingrese número: ");

        for (int i = 1; i <= 10; i++) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
        }
    }
}


