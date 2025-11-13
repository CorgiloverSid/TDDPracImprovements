package org.example.StudentDatabaseApp.CollOfExceptions;

public class InvalidNameException extends Exception {
    public InvalidNameException(String message) {
        super(message);
    }
}
