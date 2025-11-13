package org.example.StudentDatabaseApp.CollOfExceptions;

public class InvalidStudentCountException extends Exception {
    public InvalidStudentCountException(String message) {
        super(message);
    }
}
