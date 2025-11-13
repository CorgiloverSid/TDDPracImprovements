package org.example.EmailAccountApp.AfterEmail;
public class ConsoleIDepartmentChooser implements IDepartmentChooser {
    @Override
    public String chooseDepartment() {
        System.out.println("Choose Department: 1-C++ 2-Java 3-Python 0-None");
        java.util.Scanner in = new java.util.Scanner(System.in);
        int choice = -1;
        boolean validInput = false;

        while (!validInput) {
            try {
                System.out.print("Enter Department Code: ");
                choice = in.nextInt();
                validInput = true;
            } catch (java.util.InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number from 0-3.");
                in.nextLine();
            }
        }

        return switch (choice) {
            case 1 -> "C++";
            case 2 -> "Java";
            case 3 -> "Python";
            default -> "";
        };
    }
}