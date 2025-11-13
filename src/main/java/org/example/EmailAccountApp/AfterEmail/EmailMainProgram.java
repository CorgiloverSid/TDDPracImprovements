package org.example.EmailAccountApp.AfterEmail;

public class EmailMainProgram {
    public static void main(String[] args) {
        IDepartmentChooser consoleIDepartmentChooser = new ConsoleIDepartmentChooser();
        IPasswordGenerator passwordGenerator = new SecureIPasswordGenerator();
        AfterEmailBackProgram emailAccount = new AfterEmailBackProgram("Joe", "Best", consoleIDepartmentChooser, passwordGenerator);

        // Display account info
        System.out.println(emailAccount.showInfo());
//        System.out.println(emailAccount.getPassword());

//         Optionally set alternate email and change password
//        emailAccount.setAlternateEmail("john.alt@domain.com");
//        emailAccount.changePassword("NewStrongPassword!");

//         Display updated info
//        System.out.println("\nUpdated Info:");
//        System.out.println("Alternate Email: " + emailAccount.getAlternateEmail());
//        System.out.println("New Password: " + emailAccount.getPassword());
    }
}