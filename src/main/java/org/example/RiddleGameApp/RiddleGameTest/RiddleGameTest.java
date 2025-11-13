package org.example.RiddleGameApp.RiddleGameTest;
import org.example.RiddleGameApp.RiddleGameAppAfter.ApiSource;
import org.example.RiddleGameApp.RiddleGameAppAfter.FileSource;
import org.example.RiddleGameApp.RiddleGameAppAfter.InputValidator;
import org.example.RiddleGameApp.RiddleGameAppAfter.Riddle;
import org.junit.jupiter.api.*;
import java.io.*;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class RiddleGameTest {

    @Test
    void testRiddleCreation() {
        Riddle riddle = new Riddle("What has keys?", "A piano", "Hint: It's musical.");
        assertEquals("What has keys?", riddle.getQuestion());
        assertEquals("A piano", riddle.getAnswer());
        assertEquals("Hint: It's musical.", riddle.getHint());
    }

    @Test
    public void testInputValidatorValidInput() {
        InputValidator validator = new InputValidator();
        assertTrue(validator.isValid("A piano"));
        assertTrue(validator.isValid("Footsteps"));
        assertTrue(validator.isValid("An echo"));
    }

    @Test
    void testInputValidatorInvalidInput() {
        InputValidator validator = new InputValidator();
        assertFalse(validator.isValid("123"));
        assertFalse(validator.isValid("fire!"));
        assertFalse(validator.isValid("echo@"));
    }

    @Test
    void testFileRiddleSourceLoadsRiddles() throws Exception {
        String testFile = "C:\\Users\\Sido\\Desktop\\Student\\src\\main\\java\\org\\example\\RiddleGameApp\\RiddleGameAppAfter\\riddles.txt";
        try (PrintWriter writer = new PrintWriter(testFile)) {
            writer.println("What has keys?|A piano|Hint: It's musical.");
            writer.println("What runs but never walks?|A river|Hint: It's natural.");
        }

        FileSource source = new FileSource(testFile);
        List<Riddle> riddles = source.loadRiddles();

        assertEquals(2, riddles.size());
        assertEquals("A piano", riddles.get(0).getAnswer());
        assertEquals("A river", riddles.get(1).getAnswer());
    }

    @Test
    void testFileRiddleSourceHandlesMalformedLines() throws Exception {
        String testFile = "C:\\Users\\Sido\\Desktop\\Student\\src\\main\\java\\org\\example\\RiddleGameApp\\RiddleGameAppAfter\\malformedRiddle.txt";
        try (PrintWriter writer = new PrintWriter(testFile)) {
            writer.println("Line not complete");
            writer.println("Riddle|Answer|Hint");
        }

        FileSource source = new FileSource(testFile);
        List<Riddle> riddles = source.loadRiddles();

        assertEquals(1, riddles.size());
        assertEquals("Answer", riddles.get(0).getAnswer());
    }

    @Test
    void testApiRiddleSourceReturnsRiddles() throws Exception {
        ApiSource source = new ApiSource();
        List<Riddle> riddles = source.loadRiddles();

        assertFalse(riddles.isEmpty());
        assertEquals("A coffin", riddles.get(0).getAnswer());
    }
}