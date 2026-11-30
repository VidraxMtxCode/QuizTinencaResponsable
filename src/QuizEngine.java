import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Scanner;

public class QuizEngine {

    // Mensajes finales: constantes para poder cambiarlos fácilmente
    private static final String MESSAGE_LOW = "Keep learning! Every pet deserves a well-informed owner.";
    private static final String MESSAGE_MEDIUM = "Not bad! You know the basics, but there is more to learn.";
    private static final String MESSAGE_HIGH = "Great job! You would be a very responsible pet owner.";
    private static final String MESSAGE_PERFECT = "Perfect score! Any shelter animal would be lucky to have you!";

    // Atributos
    private QuestionBank questionBank;
    private ArrayList<GameRecord> gameRecords;
    private Scanner scanner;

    // Constructor
    public QuizEngine(Scanner scanner) {
        this.questionBank = new QuestionBank();
        this.gameRecords = new ArrayList<>();
        this.scanner = scanner;
    }

    // Juega una partida completa y la guarda en el historial
    public void playGame(String username, String category, int amount) {
        Question[] questions = questionBank.getRandomQuestions(category, amount);
        int correctAnswers = 0;
        int incorrectAnswers = 0;

        // Bucle de preguntas
        for (int i = 0; i < questions.length; i++) {
            Question question = questions[i];

            // Mostrar la pregunta y sus 3 opciones
            System.out.println();
            System.out.println("Question " + (i + 1) + "/" + questions.length + ": " + question.getText());
            char correctLetter = ' ';
            for (Answer answer : question.getAnswers()) {
                System.out.println("  " + answer.getLetter() + ") " + answer.getText());
                if (answer.isCorrect()) {
                    correctLetter = answer.getLetter();
                }
            }

            // Leer una respuesta válida (A, B o C)
            System.out.print("Your answer: ");
            char userAnswer = readValidAnswer();

            // Comprobar si es correcta
            if (userAnswer == correctLetter) {
                System.out.println("Correct!");
                correctAnswers++;
            } else {
                System.out.println("Incorrect. The right answer was " + correctLetter + ".");
                incorrectAnswers++;
            }
        }

        // Resultado final (100.0 para que la división tenga decimales)
        double percentage = correctAnswers * 100.0 / questions.length;
        System.out.println();
        System.out.println(getFeedbackMessage(percentage));
        System.out.println("Score: " + String.format("%.2f", percentage) + "%");
        System.out.println("Correct answers: " + correctAnswers);
        System.out.println("Incorrect answers: " + incorrectAnswers);

        // Guardar la partida en el ArrayList
        gameRecords.add(new GameRecord(username, LocalDateTime.now(), correctAnswers, incorrectAnswers));
    }

    // Pide una respuesta hasta que sea A, B o C (acepta minúsculas)
    private char readValidAnswer() {
        String input = scanner.nextLine().trim().toUpperCase();

        while (!input.equals("A") && !input.equals("B") && !input.equals("C")) {
            System.out.println("Error: please type A, B or C.");
            input = scanner.nextLine().trim().toUpperCase();
        }

        return input.charAt(0);
    }

    // Devuelve el mensaje final según el porcentaje de aciertos
    public String getFeedbackMessage(double percentage) {
        if (percentage < 34) {
            return MESSAGE_LOW;
        } else if (percentage < 67) {
            return MESSAGE_MEDIUM;
        } else if (percentage < 100) {
            return MESSAGE_HIGH;
        } else {
            return MESSAGE_PERFECT;
        }
    }

    // Devuelve todas las partidas jugadas (para las estadísticas)
    public ArrayList<GameRecord> getGameRecords() {
        return gameRecords;
    }
}