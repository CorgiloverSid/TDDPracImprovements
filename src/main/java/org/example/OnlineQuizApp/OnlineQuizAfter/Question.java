package org.example.OnlineQuizApp.OnlineQuizAfter;
import java.util.*;
public class Question {
    private final String text;
    private final List<String> options;
    private final int correctOptionIndex;

    public Question(String text, List<String> options, int correctOptionIndex) {
        this.text = text;
        this.options = new ArrayList<>(options);
        this.correctOptionIndex = correctOptionIndex;
    }

    public String getText() {
        return text;
    }

    public List<String> getOptions() {
        return Collections.unmodifiableList(options);
    }

    public boolean isCorrectAnswer(int userAnswerIndex) {
        return userAnswerIndex == correctOptionIndex;
    }

    public String getCorrectAnswer() {
        return options.get(correctOptionIndex);
    }
}