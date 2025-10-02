import java.util.Scanner;

/**
 * Muestra los M números divisibles por N
 *
 * Si M = 5 y N = 2 el resultado será algo como
 * 1: 2
 * 2: 4
 */

public class _4FindNumbersDivisibleByN {
    public static void main(String[] args) {
        numbersDivisibleByN();
    }

    private static final Scanner sc = new Scanner(System.in);

    private static void numbersDivisibleByN() {
        int m = enteroCorrecto("Introduce hasta que numero quieres calcular: ", 0, Integer.MAX_VALUE);
        int n = enteroCorrecto("Introduce el divisor: ", 0, Integer.MAX_VALUE);
        while (n == 0) {
            System.out.println(" Error, no se puede dividir por 0");
            n = enteroCorrecto("Introduce el divisor: ", 0, Integer.MAX_VALUE);
        }
        for (int i = 1; i <= m; i++) {
            if (i % n == 0) {
                System.out.println(i);
            }
        }
    }
    public static int enteroCorrecto(String dato, int minInclusive, int maxInclusive) {
        int num = 0;
        boolean datoOk = false;

        while (!datoOk) {
            System.out.print(dato);
            String input = sc.nextLine();
            try {
                num = Integer.parseInt(input);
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
}
