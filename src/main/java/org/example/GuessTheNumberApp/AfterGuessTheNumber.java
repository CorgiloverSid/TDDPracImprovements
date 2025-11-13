package org.example.GuessTheNumberApp;

import java.util.Scanner;

public class AfterGuessTheNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int targetNumber = (int) (Math.random() * 100) + 1; // Random number between 1 and 100
        int maxAttempts = 10; // Added limited amount of attempts
        int userGuess;

        System.out.println("Welcome to Guess the Number game!!!");
        System.out.println("You have " + maxAttempts + " attempts to guess the number between 1 and 100.");

        for (int attempt = 1; attempt <= maxAttempts; attempt++) {
            System.out.print("Attempt no: " + attempt + "\nEnter your guess: ");
            // Check if input is an int, if not ignore and do not count the attempt
            if (!scanner.hasNextInt()) {
                System.out.println("Input is not valid!!! Please enter a number instead.");
                scanner.next();
                attempt--;
                continue;
            }

            userGuess = scanner.nextInt();

            // Check if the range of the guess is correct- do not count as attempt
            if (userGuess < 1 || userGuess > 100) {
                System.out.println("Please enter a number between 1 and 100.");
                attempt--;
                continue;
            }
            // Added input handling prior to make sure user is not making input mistakes
            if (userGuess == targetNumber) {
                System.out.println("Winner!!! You have successfully guessed the number in " + attempt + " attempts.");
                break;
            }

            System.out.println(userGuess > targetNumber ? "Too high!" : "Too low!");

            if (attempt == maxAttempts) {
                System.out.println("You are out of attempts!!!");
                System.out.println("The correct number was unfortunately: " + targetNumber);
            }
        }

        scanner.close();
    }
    }