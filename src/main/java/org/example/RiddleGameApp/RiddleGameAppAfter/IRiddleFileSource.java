package org.example.RiddleGameApp.RiddleGameAppAfter;
import java.util.List;

interface IRiddleFileSource {
    List<Riddle> loadRiddles() throws Exception;
}