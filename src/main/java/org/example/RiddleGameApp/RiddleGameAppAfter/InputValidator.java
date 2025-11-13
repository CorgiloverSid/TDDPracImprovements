package org.example.RiddleGameApp.RiddleGameAppAfter;

public class InputValidator {
    public boolean isValid(String input) {
        return input.matches("^[a-zA-Z\\s]+$");
    }
}