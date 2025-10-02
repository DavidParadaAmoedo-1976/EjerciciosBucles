import java.util.Scanner;

/**
 * Muestra N numeros random del 0 al 100 al usuario.
 * La salida debería ser algo similar a:
 *  1: 73
 *  2: 32
 *  3: 12
 *  Tantas veces como la constante N indique
 */

public class _1ShowNRandomNumbers {

    public static void main(String[] args) {
        randomNumber();
    }
    private static final Scanner sc = new Scanner(System.in);

    private static void randomNumber() {

        int numberOfRandom = enteroCorrecto("Indica cuantos números random quieres,(hasta un máximo de 100): ",0,100);

        for (int i = 0; i < numberOfRandom  ; i++) {
            double n = Math.random()*100;
            System.out.print( "\t"+ (i+1) + ": " + (int)n + "\n");
        }
    }

    public static int enteroCorrecto(String dato, int minInclusive, int maxInclusive) {
        int age = 0;
        boolean datoOk = false;

        while (!datoOk) {
            System.out.print(dato);
            String input = sc.nextLine();
            try {
                age = Integer.parseInt(input);
                if (age >= minInclusive && age <= maxInclusive) {
                    datoOk = true;
                } else {
                    System.out.println("El valor debe estar entre " + minInclusive + " y " + maxInclusive);
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Introduzca un número válido.");
            }
        }
        return age;
    }
}
