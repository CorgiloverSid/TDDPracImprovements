package org.example.EmailAccountApp.AfterEmail;

public class AfterEmailBackProgram {
    private final String firstname;
    private final String lastname;
    private String password;
    private String department;
    private final String email;
    private int mailboxCapacity = 500;
    private String alternateEmail;

    private static final int DEFAULT_PASSWORD_LENGTH = 10;
    private static final String COMPANY_SUFFIX = "xyzemail.com";

    // Interfaces for dependency injection
    // Constructor with injected dependencies
    public AfterEmailBackProgram(String firstname, String lastname, IDepartmentChooser IDepartmentChooser, IPasswordGenerator IPasswordGenerator) {

        this.firstname = firstname;
        this.lastname = lastname;
        this.department = IDepartmentChooser.chooseDepartment();
        this.password = IPasswordGenerator.generatePassword(DEFAULT_PASSWORD_LENGTH);
        this.email = firstname.toLowerCase() + "." + lastname.toLowerCase() +
                "@" + (department.isEmpty() ? "" : department.toLowerCase() + ".") + COMPANY_SUFFIX;
    }
    public void setMailboxCapacity(int capacity) {
        this.mailboxCapacity = capacity;
    }
    public void setAlternateEmail(String altEmail) {
        this.alternateEmail = altEmail;
    }
    public void changePassword(String password) {
        this.password = password;
    }

    // Getters
    public int getMailboxCapacity() {
        return mailboxCapacity;
    }

    public String getAlternateEmail() {
        return alternateEmail;
    }

    public String getPassword() {
        return password;
    }

    public String getEmail() {
        return email;
    }
    public String showInfo() {
        return "Display Name: " + firstname + " " + lastname +
                "\nCompany Email: " + email +
                "\nMailbox Capacity: " + mailboxCapacity + "mb" +
                "\nPassword: " + password;
    }
}