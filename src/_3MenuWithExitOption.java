import java.util.Scanner;

/**
 * Recrea el menu de frases de películas y permite solicitar multiples frases hasta que selecciones Salir del programa.
 */
public class _3MenuWithExitOption {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        createMenuWithOptions();
        System.out.println("\n_______________________________________________\n");
        createMenuWithOptions2();
    }
    private static void createMenuWithOptions() {
        int numberMenu;
        do {
        menuOptions();
        numberMenu = enteroCorrecto("Selecciona el número de la Película para ver la frase, o 0 para salir: ",0,4);
        switch (numberMenu) {
            case 1 -> System.out.println("\n\tU SHALL NOT PASS\n");
            case 2 -> System.out.println("\n\tI M UR FATHER\n");
            case 3 -> System.out.println("\n\tCowabunga\n");
            case 4 -> System.out.println("\n\tSayonara Baby!!!\n");
            case 0 -> System.out.println("\n\tsaliendo del programa");
        }
        }while (numberMenu != 0);
    }

    private static void menuOptions(){
        System.out.println("\t *** Películas ***");
        System.out.println("1. Lord of the Rings");
        System.out.println("2. Star wars");
        System.out.println("3. Ninja Turtles");
        System.out.println("4. Terminator");
        System.out.println("0. Salir del programa");
        System.out.println("\n");
    }

    public enum film {
        LORD_OF_THE_RINGS,
        STAR_WARS,
        NINJA_TURTLES,
        TERMINATOR;

        public static String getPhrase (int option ) {
            return switch (option) {
                case 1 -> "\n\tU SHALL NOT PASS";
                case 2 -> "\n\tI M UR FATHER";
                case 3 -> "\n\tCowabunga";
                case 4 -> "\n\tSayonara Baby!!!";
                default -> null;
            };
        }
    }

    private static void menuOptions2() {
        System.out.println("\t *** Películas ***");
        int index = 1;
        for (film title : film.values()) {
            System.out.println(index + ". " + title);
            index++;
        }
        System.out.println("0. Salir del programa\n");
    }

    private static void createMenuWithOptions2(){
        int numberMenu;
        do {
            menuOptions2();
            numberMenu = enteroCorrecto("Selecciona el número de la Película para ver la frase, o 0 para salir: ", 0, 4);
            if (numberMenu == 0) {
                System.out.println("\n\tsaliendo del programa");
            } else {
                String phrase = film.getPhrase(numberMenu);
                if (phrase != null) {
                    System.out.println("\n\t" + phrase + "\n");
                }
            }
        } while (numberMenu != 0);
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





