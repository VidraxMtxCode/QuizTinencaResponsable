public class Answer {

    // Atributos (los "-" del diagrama)
    private char letter;
    private String text;
    private boolean correct;

    // Constructor: rellena los atributos al crear el objeto
    public Answer(char letter, String text, boolean correct) {
        this.letter = letter;
        this.text = text;
        this.correct = correct;
    }

    // Getters: devuelven cada atributo
    public char getLetter() {
        return letter;
    }

    public String getText() {
        return text;
    }

    public boolean isCorrect() {
        return correct;
    }
}