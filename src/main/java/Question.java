import java.util.List;

/**
 * Eine Quizfrage mit mehreren Antwortmöglichkeiten.
 * Genau eine der Antworten ist richtig.
 */
public class Question {

    private String text;
    private List<String> answers;
    private int correctAnswer; // Position der richtigen Antwort in der Liste (0 = erste Antwort)

    public Question(String text, List<String> answers, int correctAnswer) {
        this.text = text;
        this.answers = answers;
        this.correctAnswer = correctAnswer;
    }

    public String getText() {
        return text;
    }

    public List<String> getAnswers() {
        return answers;
    }

    /**
     * Prüft, ob die gewählte Antwort richtig ist.
     *
     * @param answerIndex Position der gewählten Antwort (0 = erste Antwort)
     * @return true, wenn die Antwort richtig ist
     */
    public boolean isCorrect(int answerIndex) {
        return answerIndex == correctAnswer;
    }

    public String getCorrectAnswerText() {
        return answers.get(correctAnswer);
    }
}
