import java.util.Scanner;

/**
 * Se le preguntará al usuario por un número cualquiera.
 * Se le preguntará después por cuanto lo quiere dividir

 * Se calculará cuantas veces tengo que dividir el número para que ya no sea divisible y cuanto es el resto

 * (Obviamente, este ejercicio se puede hacer sin bucles, pero es un ejercio de prueba, así que asegúrate de usar bucles en el cálculo)
 */
public class _2DivideANumberUntilSmallerAsPosible {


    public static void main(String[] args) {
    divisibleNumber();
    }

    private static final Scanner sc = new Scanner(System.in);

    private static void divisibleNumber() {

        int number1 = enteroCorrecto("Introduce un número: ",0,Integer.MAX_VALUE);
        int number = number1;
        int number2 = enteroCorrecto("Por que numero lo quiere dividir: ",0,Integer.MAX_VALUE);
        int cont = 0;

        if (number2 == 0) {
            System.out.println("no se puede dividir por 0");
        } else if (number2 == 1) {
            System.out.println("No se puede dividir por 1, da bucle infinito");
        } else {
            System.out.println("Divisiones");
            while (number1 / number2 > number2) {
                System.out.println("El número " + number1 + " entre " + number2 + " es = " + number1/number2 + " Y el resto es "  + number1 % number2);
                number1 = number1 / number2;
                cont++;
            } System.out.println();
            System.out.println("El número " + number + " se dividió " + cont + " veces antes de no poderse dividir más.");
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