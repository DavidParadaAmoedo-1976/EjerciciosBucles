/**
 * Deberá mostrar por consola el teclado de una calculadora

 * 7 8 9
 * 4 5 6
 * 1 2 3

 * Extensión añade el 0
 * 7 8 9
 * 4 5 6
 * 1 2 3
 *   0
 */

public class _5ShowNumbersOfCalculator {
    public static void main(String[] args) {
        showNumbers();
        System.out.println("\n_____________");
        showNumbersExtension();
    }

    private static void showNumbers() {
        int number = 9;
        for ( int i = 0; i <3 ; i++){
            int show = number - 2;
            System.out.print("\n\t");
            for ( int j = 0 ; j <3 ; j++){
                number--;
                System.out.print(show + " ");
                show++;
            }
        }
    }

    private static void showNumbersExtension() {

        int number = 9;
        for ( int i = 0; i < 3 ; i++){
            int show = number - 2;
            System.out.print("\n\t");
            for ( int j = 0 ; j <3 ; j++){
                number--;
                System.out.print(show + " ");
                show++;
            }
        }
        System.out.println("\n\t  " + 0);
    }
}
