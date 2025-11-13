package org.example.RiddleGameApp.RiddleGameAppAfter;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class FileSource implements IRiddleFileSource {
    private final String filePath;

    public FileSource(String filePath) {
        this.filePath = filePath;
    }

    @Override
    public List<Riddle> loadRiddles() throws IOException {
        List<Riddle> riddles = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 3) {
                    riddles.add(new Riddle(parts[0].trim(), parts[1].trim(), parts[2].trim()));
                }
            }
        }
        return riddles;
    }
}