import java.util.Scanner;

/**
 * Crea una calculadora que pueda recibir varias operaciones seguidas,
 * la calculadora no tendrá en cuenta la prioridad de operadores.

 * La operación terminará cuando el usuario introduzca la opcion =
 */
import java.util.Scanner;

public class _6CalculatorWithMultipleOperations {

    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        calculator();
    }

    public static void calculator() {
        double number1 = doubleCorrecto("Introduce un número: ", -Double.MAX_VALUE, Double.MAX_VALUE);

        while (true) {
            String operator = operadorCorrecto();

            if (operator.equals("=")) {
                System.out.println("\nOperación finalizada. Resultado final: " + number1);
                break;
            }

            double number2 = doubleCorrecto("Introduce un número: ", -Double.MAX_VALUE, Double.MAX_VALUE);
            double result = 0;
            boolean error = false;

            switch (operator) {
                case "/":
                    if (number2 == 0) {
//                        System.out.println(" !!! ERROR !!! No podemos dividir por 0");
                        System.err.println(" !!! ERROR !!! No podemos dividir por 0");
                        error = true;
                    } else {
                        result = number1 / number2;
                    }
                    break;
                case "*":
                    result = number1 * number2;
                    break;
                case "-":
                    result = number1 - number2;
                    break;
                case "+":
                    result = number1 + number2;
                    break;
            }

            if (!error) {
                System.out.println("\n" + result + "\n");
                number1 = result;
            }else{
                break;
            }
        }
    }

    public static double doubleCorrecto(String dato, double minInclusive, double maxInclusive) {
        double num = 0;
        boolean datoOk = false;

        while (!datoOk) {
            System.out.print(dato);
            String input = sc.nextLine();
            try {
                num = Double.parseDouble(input);
                if (num >= minInclusive && num <= maxInclusive) {
                    datoOk = true;
                } else {
                    System.out.println("El valor debe estar entre " + minInclusive + " y " + maxInclusive);
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Introduzca un número válido.");
            }
        }
        return num;
    }

    public static String operadorCorrecto() {
        String operator = "";
        boolean datoOk = false;
        while (!datoOk) {
            System.out.print("Introduce el operador ( = ), ( / ), ( * ), ( - ) o ( + ): ");
            operator = sc.nextLine().trim();
            if (operator.length() == 1 && operator.matches("[=/*+\\-]")) {
                datoOk = true;
            } else {
                System.out.println("Error al leer el operador. Inténtelo nuevamente.");
            }
        }
        return operator;
    }
}
