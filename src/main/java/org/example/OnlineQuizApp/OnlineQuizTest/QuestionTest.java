package org.example.OnlineQuizApp.OnlineQuizTest;
import org.example.OnlineQuizApp.OnlineQuizAfter.Question;
import org.example.OnlineQuizApp.OnlineQuizAfter.Quiz;
import org.example.OnlineQuizApp.OnlineQuizAfter.QuizMain;
import org.junit.jupiter.api.*;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class QuestionTest {
    @Test
    void testCorrectAnswer() {
        Question q = new Question("Capital of France?", List.of("Berlin", "Paris", "Rome", "Madrid"), 1);
        assertTrue(q.isCorrectAnswer(1));
        assertFalse(q.isCorrectAnswer(0));
    }

    @Test
    void testGetCorrectAnswer() {
        Question q = new Question("Capital of France?", List.of("Berlin", "Paris", "Rome", "Madrid"), 1);
        assertEquals("Paris", q.getCorrectAnswer());
    }

    @Test
    void testOptionsImmutable() {
        Question q = new Question("Test?", List.of("A", "B"), 0);
        List<String> options = q.getOptions();
        assertThrows(UnsupportedOperationException.class, () -> options.add("C"));
    }
}

class QuizTest {
    @Test
    void testScoreIncrement() {
        Question q = new Question("2+2?", List.of("3", "4"), 1);
        Quiz quiz = new Quiz(List.of(q));
        assertTrue(quiz.answerQuestion(0, 1));
        assertEquals(1, quiz.getScore());
    }

    @Test
    void testScoreNoIncrement() {
        Question q = new Question("2+2?", List.of("3", "4"), 1);
        Quiz quiz = new Quiz(List.of(q));
        assertFalse(quiz.answerQuestion(0, 0));
        assertEquals(0, quiz.getScore());
    }
}

class QuizMainTest {

    private Quiz createSampleQuiz() {
        Question q = new Question("2+2?", List.of("3", "4", "5", "6"), 1);
        return new Quiz(List.of(q));
    }

    @Test
    void testValidInputAccepted() throws Exception {
        String input = "2\n"; // user chooses option 2 (index 1, correct)
        ByteArrayInputStream in = new ByteArrayInputStream(input.getBytes());
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream out = new PrintStream(outContent);

        Quiz quiz = createSampleQuiz();
        QuizMain app = new QuizMain(quiz, in, out);
        app.run();

        String output = outContent.toString();
        assertTrue(output.contains("CORRECT!"));
        assertTrue(output.contains("Overall score: 1/1"));
    }

    @Test
    void testInvalidNonIntegerThenValid() throws Exception {
        String input = "abc\n2\n"; // first invalid, then valid
        ByteArrayInputStream in = new ByteArrayInputStream(input.getBytes());
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream out = new PrintStream(outContent);

        Quiz quiz = createSampleQuiz();
        QuizMain app = new QuizMain(quiz, in, out);
        app.run();

        String output = outContent.toString();
        assertTrue(output.contains("INPUT IS INVALID! Enter number instead."));
        assertTrue(output.contains("CORRECT!"));
    }

    @Test
    void testOutOfRangeThenValid() throws Exception {
        String input = "5\n2\n"; // first out of range, then valid
        ByteArrayInputStream in = new ByteArrayInputStream(input.getBytes());
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream out = new PrintStream(outContent);

        Quiz quiz = createSampleQuiz();
        QuizMain app = new QuizMain(quiz, in, out);
        app.run();

        String output = outContent.toString();
        assertTrue(output.contains("INPUT IS INVALID! Enter number from 1 and 4."));
        assertTrue(output.contains("CORRECT!"));
    }

    @Test
    void testMultipleRetriesBeforeValid() throws Exception {
        String input = "xyz\n0\n7\n2\n"; // invalid string, out of range, out of range, then valid
        ByteArrayInputStream in = new ByteArrayInputStream(input.getBytes());
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream out = new PrintStream(outContent);

        Quiz quiz = createSampleQuiz();
        QuizMain app = new QuizMain(quiz, in, out);
        app.run();

        String output = outContent.toString();
        assertTrue(output.contains("INPUT IS INVALID! Enter number instead."));
        assertTrue(output.contains("INPUT IS INVALID! Enter number from 1 and 4."));
        assertTrue(output.contains("CORRECT!"));
//        System.out.println(output);

    }
}