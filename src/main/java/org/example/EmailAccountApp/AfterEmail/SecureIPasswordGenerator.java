package org.example.EmailAccountApp.AfterEmail;

import java.security.SecureRandom;

public class SecureIPasswordGenerator implements IPasswordGenerator {
    @Override
    public String generatePassword(int length) {
        final String CHAR_SET = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%&*^";
        SecureRandom random = new SecureRandom();
        StringBuilder password = new StringBuilder(length);

        for (int i = 0; i < length; i++) {
            int randIndex = random.nextInt(CHAR_SET.length());
            password.append(CHAR_SET.charAt(randIndex));
        }
        return password.toString();
    }
}