package org.example.OnlineQuizApp.OnlineQuizAfter;

import java.io.InputStream;
import java.io.PrintStream;
import java.util.*;

public class QuizMain {
    private final Quiz quiz;
    private final Scanner scanner;
    private final PrintStream out;

    public QuizMain(Quiz quiz, InputStream in, PrintStream out) {
        this.quiz = quiz;
        this.scanner = new Scanner(in);
        this.out = out;
    }

    public void run() {
        out.println("Welcome to the Online Quiz App!\n");

        for (int i = 0; i < quiz.getTotalQuestions(); i++) {
            Question q = quiz.getQuestion(i);
            out.println("Q" + (i + 1) + ": " + q.getText());

            List<String> options = q.getOptions();
            for (int j = 0; j < options.size(); j++) {
                out.println((j + 1) + ". " + options.get(j));
            }

            int userAnswer;
            while (true) {
                out.print("Select answer (1-" + options.size() + "): ");
                if (scanner.hasNextInt()) {
                    userAnswer = scanner.nextInt() - 1;
                    if (userAnswer >= 0 && userAnswer < options.size()) {
                        break; // valid input
                    } else {
                        out.println("INPUT IS INVALID! Enter number from 1 and " + options.size() + ".");
                    }
                } else {
                    out.println("INPUT IS INVALID! Enter number instead.");
                    scanner.next(); // discard invalid token
                }
            }

            if (quiz.answerQuestion(i, userAnswer)) {
                out.println("CORRECT!\n");
            } else {
                out.println("INCORRECT! Correct answer: " + q.getCorrectAnswer() + "\n");
            }
        }

        out.println("You have finished this quiz!!!");
        out.println("Overall score: " + quiz.getScore() + "/" + quiz.getTotalQuestions());
    }

    public static void main(String[] args) {
        IQuizLoader loader = new TextFileQuizLoader("C:\\Users\\Sido\\Desktop\\Student\\src\\main\\java\\org\\example\\OnlineQuizApp\\quizQuestions.txt");
        Quiz quiz = new Quiz(loader.loadQuestions());
        QuizMain app = new QuizMain(quiz, System.in, System.out);
        app.run();
    }
}