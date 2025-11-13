package org.example.RiddleGameApp.RiddleGameAppAfter;

import java.util.List;

public class ApiSource implements IRiddleFileSource {
    @Override
    public List<Riddle> loadRiddles() {
        // Simulate API call
        return List.of(
                new Riddle("The man who makes it doesn't want it, the man who buys it doesn't need it, and the man who needs it doesn't know it yet. What is it?", "A coffin", "Hint: It's not comfy."),
                new Riddle("What disappears as soon as you say its name?", "Silence", "Hint: Can be relaxing.")
        );
    }
}