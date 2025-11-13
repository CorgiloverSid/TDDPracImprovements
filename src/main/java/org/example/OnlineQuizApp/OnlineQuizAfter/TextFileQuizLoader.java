package org.example.OnlineQuizApp.OnlineQuizAfter;

import java.io.*;
import java.util.*;

public class TextFileQuizLoader implements IQuizLoader {
    private final String filePath;

    public TextFileQuizLoader(String filePath) {
        this.filePath = filePath;
    }

    @Override
    public List<Question> loadQuestions() {
        List<Question> questions = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] parts = line.split("\\|");
                if (parts.length != 3) {
                    System.out.println("Invalid line format: " + line);
                    continue;
                }

                String text = parts[0].trim();
                List<String> options = Arrays.asList(parts[1].split(","));
                int correctIndex = Integer.parseInt(parts[2].trim()) - 1;

                questions.add(new Question(text, options, correctIndex));
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        return questions;
    }
}