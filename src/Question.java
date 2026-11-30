public class Question {

    // Atributos
    private String text;
    private String category;
    private Answer[] answers;

    //Constructor
    public Question(String text, String category, Answer[] answers) {
        this.text = text;
        this.category = category;
        this.answers = answers;
    }

    //Getters
    public String getText() {
        return text;
    }

    public String getCategory() {
        return category;
    }

    public Answer[] getAnswers() {
        return answers;
    }
}