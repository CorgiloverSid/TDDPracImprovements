package org.example.OnlineQuizApp.OnlineQuizAfter;
import java.util.*;

public class Quiz {
    private final List<Question> questions;
    private int score = 0;

    public Quiz(List<Question> questions) {
        this.questions = questions;
    }

    public int getScore() {
        return score;
    }

    public int getTotalQuestions() {
        return questions.size();
    }

    public Question getQuestion(int index) {
        return questions.get(index);
    }

    // Pure logic: testable
    public boolean answerQuestion(int questionIndex, int userAnswerIndex) {
        Question q = questions.get(questionIndex);
        boolean correct = q.isCorrectAnswer(userAnswerIndex);
        if (correct) {
            score++;
        }
        return correct;
    }
}