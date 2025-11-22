package model;

import java.util.Random;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class RandomPasswordGenerator {

    public static String compatiblePassword() {
        String regexPattern = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=]).{8,}$";
        Pattern pattern = Pattern.compile(regexPattern);
        Random random = new Random();

        String randomPassword = generateRandomPassword(random);

        while (!pattern.matcher(randomPassword).matches()) {
            randomPassword = generateRandomPassword(random);
        }
        return randomPassword;
    }

    public static String generateRandomPassword(Random random) {
        String uppercaseLetters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String lowercaseLetters = "abcdefghijklmnopqrstuvwxyz";
        String digits = "0123456789";
        String specialChars = "@#$%^&+=";
        String validChars = uppercaseLetters + lowercaseLetters + digits + specialChars;

        StringBuilder password = new StringBuilder();

        password.append(uppercaseLetters.charAt(random.nextInt(uppercaseLetters.length()))); // At least one uppercase letter
        password.append(lowercaseLetters.charAt(random.nextInt(lowercaseLetters.length()))); // At least one lowercase letter
        password.append(digits.charAt(random.nextInt(digits.length()))); // At least one digit
        password.append(specialChars.charAt(random.nextInt(specialChars.length()))); // At least one special character

        for (int i = 4; i < 8; i++) { // Remaining characters - 4 because we already added 4 different types of characters
            int randomIndex = random.nextInt(validChars.length());
            password.append(validChars.charAt(randomIndex));
        }

        // Shuffle the password to make the order of characters random
        char[] passwordArray = password.toString().toCharArray();
        for (int i = 0; i < passwordArray.length; i++) {
            int randomIndex = random.nextInt(passwordArray.length);
            char temp = passwordArray[i];
            passwordArray[i] = passwordArray[randomIndex];
            passwordArray[randomIndex] = temp;
        }

        return new String(passwordArray);
    }
}

