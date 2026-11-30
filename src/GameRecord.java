import java.time.LocalDateTime;

public class GameRecord {

    //Atributos
    private String username;
    private LocalDateTime endDateTime;
    private int correctAnswers;
    private int incorrectAnswers;

    //Constructor
    public GameRecord(String username, LocalDateTime endDateTime, int correctAnswers, int incorrectAnswers) {
        this.username = username;
        this.endDateTime = endDateTime;
        this.correctAnswers = correctAnswers;
        this.incorrectAnswers = incorrectAnswers;
    }

    //Getters
    public String getUsername() {
        return username;
    }

    public LocalDateTime getEndDateTime() {
        return endDateTime;
    }

    public int getCorrectAnswers() {
        return correctAnswers;
    }

    public int getIncorrectAnswers() {
        return incorrectAnswers;
    }
}
