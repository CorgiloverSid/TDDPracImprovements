package org.example.RiddleGameApp.RiddleGameAppAfter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

class RiddleGameLogic {
    private final List<Riddle> riddles;
    private final Scanner scanner;
    private final InputValidator validator;
    private int score = 0;
    private int chances = 5; // user gets 5 chances

    public RiddleGameLogic(List<Riddle> riddles) {
        this.riddles = new ArrayList<>(riddles); // copy to avoid modifying original
        this.scanner = new Scanner(System.in);
        this.validator = new InputValidator();
    }

    public void play() {
        // Shuffle riddles at the start
        Collections.shuffle(riddles);

        for (Riddle riddle : riddles) {
            if (chances <= 0) {
                System.out.println("\nNo more chances left- game over!");
                break;
            }

            boolean answeredCorrectly = false;

            while (!answeredCorrectly && chances > 0) {
                System.out.println("\nRiddle: " + riddle.getQuestion());
                String userAnswer = scanner.nextLine().trim();

                if (!validator.isValid(userAnswer)) {
                    System.out.println("Invalid input. Please use letters only.");
                    continue; // ask again
                }

                if (userAnswer.equalsIgnoreCase(riddle.getAnswer())) {
                    System.out.println("Correct!");
                    score++;
                    System.out.println("Chances left: " + chances); // show chances after correct answer and also shows chances when getting answer wrong
                    answeredCorrectly = true; // exit loop for this riddle to move on to next one in list
                } else {
                    chances--;
                    System.out.println("Wrong! Chances left: " + chances);

                    if (chances > 0) {
                        System.out.println("Want a hint? (yes/no)");
                        String hintResponse = scanner.nextLine().trim().toLowerCase();
                        if (hintResponse.equals("yes")) {
                            System.out.println(riddle.getHint());
                            // Score remains unchanged when agreeing to take hint
                        }
                    }
                }
            }
        }

        if (chances > 0 && riddles.size() > 0) {
            System.out.println("\nYou’ve answered all riddles!");
        }

        System.out.println("\nFinal Score: " + score);
        System.out.println("Thank you for playing!");
    }
}