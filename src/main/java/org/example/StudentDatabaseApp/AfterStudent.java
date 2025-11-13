package org.example.StudentDatabaseApp;
import org.example.StudentDatabaseApp.CollOfExceptions.InvalidClassLevelException;
import org.example.StudentDatabaseApp.CollOfExceptions.InvalidNameException;
import org.example.StudentDatabaseApp.CollOfExceptions.InvalidPaymentException;
import org.example.StudentDatabaseApp.CollOfExceptions.InvalidStudentCountException;

import java.util.Scanner;
public class AfterStudent {
    private String firstName;
    private String lastName;
    private int gradeYear;
    private String studentID;
    // Make courses a StringBuilder- easier to read
    private StringBuilder courses;
    private int tuitionBalance;
    // Make COURSE_COST a const

    private static final int COURSE_COST = 600;
    private static int idCounter = 1000;

    private static final Scanner scanner = new Scanner(System.in);
    public AfterStudent() {
        this.firstName = retryReadString("Enter Student First Name: ");
        this.lastName = retryReadString("Enter Student Last Name: ");
        this.gradeYear = retryReadIntInRange("""
                1 - Martic  2 - Intermediate 3 - B.tech 4 - M.tech \nEnter Student class level: """, 1, 4);

        setStudentID();
        this.courses = new StringBuilder();
        this.tuitionBalance = 0;
    }

    private void setStudentID() {
        idCounter++;
        this.studentID = gradeYear + "" + idCounter;
    }
    // Replace while(1 !=0) with true and break point
    public void enroll() {
        while (true) {
            System.out.print("Enter course to enroll (Q to quit): ");
            String course = scanner.nextLine();

            if (course.equalsIgnoreCase("Q")) {
                break;
            }

            courses.append("\n  ").append(course);
            tuitionBalance += COURSE_COST;
        }
    }

    public void viewBalance() {
        System.out.println("Your balance is: $" + tuitionBalance);
    }
    public void payTuition() {
        viewBalance();
        int payment = retryReadPayment("Enter your payment: ");
        tuitionBalance -= payment;
        System.out.println("Thank you for your payment of $" + payment);
        viewBalance();
    }

    // Show student status
    @Override
    public String toString() {
        return "Name: " + firstName + " " + lastName +
                "\nGrade Level: " + gradeYear +
                "\nStudent ID: " + studentID +
                "\nCourses Enrolled:" + courses +
                "\nBalance: $" + tuitionBalance;
    }

    // Utility Helper Methods
    private static int readInt(String prompt) throws InvalidStudentCountException {
        System.out.print(prompt);
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            throw new InvalidStudentCountException(" Input must be a number.");
        }
    }

    private static int readIntInRange(String prompt, int min, int max) throws InvalidClassLevelException {
        System.out.print(prompt);
        try {
            int value = Integer.parseInt(scanner.nextLine().trim());
            if (value >= min && value <= max) {
                return value;
            } else {
                throw new InvalidClassLevelException("Class level must be between " + min + " and " + max + ".");
            }
        } catch (NumberFormatException e) {
            throw new InvalidClassLevelException("Input must be a number between " + min + " and " + max + ".");
        }
    }

    // Custom Regex for first name and last name
    private static String readString(String prompt) throws InvalidNameException {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();
        if (input.matches("[a-zA-Z]+")) {
            return input;
        } else {
            throw new InvalidNameException("Name must contain only letters.");
        }
    }

    private static int readPayment(String prompt) throws InvalidPaymentException {
        System.out.print(prompt);
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            throw new InvalidPaymentException("Payment must be a valid number.");
        }
    }

    //  Retry Methods
    static int retryReadInt(String prompt) {
        while (true) {
            try {
                return readInt(prompt);
            } catch (InvalidStudentCountException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static int retryReadIntInRange(String prompt, int min, int max) {
        while (true) {
            try {
                return readIntInRange(prompt, min, max);
            } catch (InvalidClassLevelException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static String retryReadString(String prompt) {
        while (true) {
            try {
                return readString(prompt);
            } catch (InvalidNameException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static int retryReadPayment(String prompt) {
        while (true) {
            try {
                return readPayment(prompt);
            } catch (InvalidPaymentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}