import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    // Mínimo de preguntas por partida (lo pide el enunciado)
    private static final int MIN_QUESTIONS = 5;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);      // un solo Scanner para todo el programa
        QuizEngine engine = new QuizEngine(scanner);   // el motor carga las preguntas

        System.out.println("=== Quiz: Responsible Pet Ownership ===");
        System.out.print("Enter your username: ");
        String username = scanner.nextLine().trim();

        // Bucle de "jugar otra vez"
        boolean playAgain = true;
        while (playAgain) {
            String category = askCategory(scanner);
            int amount = askAmount(scanner);
            engine.playGame(username, category, amount);
            playAgain = askPlayAgain(scanner);
        }

        // Al salir: estadísticas de todas las partidas
        showStatistics(engine.getGameRecords());
        System.out.println("Thanks for playing, " + username + "!");
        scanner.close();
    }

    // Pide la categoría hasta que escriba 1 o 2
    private static String askCategory(Scanner scanner) {
        System.out.println();
        System.out.println("Choose a category:");
        System.out.println("  1) Cats");
        System.out.println("  2) Dogs");
        System.out.print("Your choice: ");
        String option = scanner.nextLine().trim();

        while (!option.equals("1") && !option.equals("2")) {
            System.out.print("Error: please type 1 or 2: ");
            option = scanner.nextLine().trim();
        }

        if (option.equals("1")) {
            return "Cats";
        } else {
            return "Dogs";
        }
    }

    // Pide cuántas preguntas quiere (mínimo 5)
    private static int askAmount(Scanner scanner) {
        System.out.print("How many questions do you want? (minimum " + MIN_QUESTIONS + "): ");
        int amount = readNumber(scanner);

        while (amount < MIN_QUESTIONS) {
            System.out.print("Error: the minimum is " + MIN_QUESTIONS + ". Try again: ");
            amount = readNumber(scanner);
        }

        return amount;
    }

    // Lee un número entero; si escribe letras, vuelve a pedirlo
    private static int readNumber(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.print("Error: please type a number: ");
            scanner.nextLine();                 // descarta lo que no es número
        }
        int number = scanner.nextInt();
        scanner.nextLine();                     // limpia el Enter que queda
        return number;
    }

    // Pregunta si quiere jugar otra vez (Y/N)
    private static boolean askPlayAgain(Scanner scanner) {
        System.out.println();
        System.out.print("Play again? (Y/N): ");
        String answer = scanner.nextLine().trim().toUpperCase();

        while (!answer.equals("Y") && !answer.equals("N")) {
            System.out.print("Error: please type Y or N: ");
            answer = scanner.nextLine().trim().toUpperCase();
        }

        return answer.equals("Y");
    }

    // Muestra todas las partidas jugadas (recorre el ArrayList)
    private static void showStatistics(ArrayList<GameRecord> records) {
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        System.out.println();
        System.out.println("=== Game statistics ===");
        for (GameRecord record : records) {
            System.out.println(record.getUsername()
                    + " | " + record.getEndDateTime().format(format)
                    + " | Correct: " + record.getCorrectAnswers()
                    + " | Incorrect: " + record.getIncorrectAnswers());
        }
    }
}