package org.example.RiddleGameApp.RiddleGameAppAfter;

import java.util.List;

public class RiddleGameMain {
    public static void main(String[] args) {
        try {
            // Choose your source here
            IRiddleFileSource source = new FileSource("C:\\Users\\Sido\\Desktop\\Student\\src\\main\\java\\org\\example\\RiddleGameApp\\RiddleGameAppAfter\\riddles.txt");
            // RiddleSource source = new ApiRiddleSource(); // Uncomment to use API source

            List<Riddle> riddles = source.loadRiddles();
            if (riddles.isEmpty()) {
                System.out.println("No riddles found. Please check your source.");
                return;
            }

            RiddleGameLogic game = new RiddleGameLogic(riddles);
            game.play();
        } catch (Exception e) {
            System.out.println("Error loading riddles: " + e.getMessage());
        }
    }
}