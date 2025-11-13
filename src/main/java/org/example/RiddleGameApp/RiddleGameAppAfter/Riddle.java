package org.example.RiddleGameApp.RiddleGameAppAfter;

public class Riddle {
    private final String question;
    private final String answer;
    private final String hint;

    public Riddle(String question, String answer, String hint) {
        this.question = question;
        this.answer = answer;
        this.hint = hint;
    }

    public String getQuestion() { return question; }
    public String getAnswer() { return answer; }
    public String getHint() { return hint; }
}