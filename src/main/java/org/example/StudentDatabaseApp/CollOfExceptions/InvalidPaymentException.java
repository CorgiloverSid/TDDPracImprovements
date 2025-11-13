package org.example.StudentDatabaseApp.CollOfExceptions;

public class InvalidPaymentException extends Exception {
    public InvalidPaymentException(String message) {
        super(message);
    }
}
