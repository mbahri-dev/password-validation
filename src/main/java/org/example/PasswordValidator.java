package org.example;

import java.util.Locale;
import java.util.Set;
import java.util.ArrayList;
import java.util.List;
import java.security.SecureRandom;

public final class PasswordValidator {

    private static final int MIN_PASSWORD_LENGTH = 8;
    private static final String ALLOWED_SPECIAL_CHARS = "!@#$%^&*?_-+";
    private static final SecureRandom RANDOM = new SecureRandom();

    //Checks & Requirements
    public static boolean hasMinLength(String password, int min) {
        if (password == null) {
            return false;
        }
        return password.length() >= min;
    }

    public static boolean containsDigit(String password) {
        if (password == null) {
            return false;
        }

        char[] chars = password.toCharArray();

        for (char c : chars) {
            if (Character.isDigit(c)) {
                return true;
            }
        }

        return false;
    }

    public static boolean containsUpperAndLower(String password) {
        if (!containsUpperCase(password)) {
            return false;
        }

        return containsLowerCase(password);
    }

    public static boolean isCommonPassword(String password) {
        if (password == null) {
            return false;
        }

        String normalizedPassword = password.trim().toLowerCase(Locale.ROOT);

        return COMMON_PASSWORDS.contains(normalizedPassword);
    }

    private static final Set<String> COMMON_PASSWORDS = Set.of("password", "passwort1", "12345678", "aa345678");

    public static boolean containsSpecialChar(String password, String allowed) {
        if (password == null || allowed == null) {
            return false;
        }

        char[] chars = password.toCharArray();

        for (char c : chars) {
            if (allowed.indexOf(c) >= 0) {
                return true;
            }
        }

        return false;
    }

    public static boolean isValid(String password) {
        if (!hasMinLength(password, MIN_PASSWORD_LENGTH)) {
            return false;
        }

        if (!containsDigit(password)) {
            return false;
        }

        if (!containsUpperAndLower(password)) {
            return false;
        }

        if (isCommonPassword(password)) {
            return false;
        }

        if (!containsSpecialChar(password, ALLOWED_SPECIAL_CHARS)) {
            return false;
        }

        return true;
    }


    //Password Generator
    public static String generateSecurePassword(int length, String allowedSpecials) {
        if (length < MIN_PASSWORD_LENGTH) {
            throw new IllegalArgumentException("Password length is too short");
        }

        if (allowedSpecials == null || allowedSpecials.isEmpty()) {
            throw new IllegalArgumentException("Special characters are required");
        }

        for (char c : allowedSpecials.toCharArray()) {
            if (ALLOWED_SPECIAL_CHARS.indexOf(c) == -1) {
                throw new IllegalArgumentException("Invalid special character");
            }
        }

        String uppercase = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String lowercase = "abcdefghijklmnopqrstuvwxyz";
        String digits = "0123456789";

        String allChars = uppercase + lowercase + digits + allowedSpecials;

        String password;

        do {
            StringBuilder builder = new StringBuilder(length);

            for (int i = 0; i < length; i++) {
                int randomIndex = RANDOM.nextInt(allChars.length());
                char randomChar = allChars.charAt(randomIndex);

                builder.append(randomChar);
            }

            password = builder.toString();

        } while (!isValid(password));

        return password;
    }

    //Errors
    public static ValidationResult validate(String password) {
        List<String> reasons = new ArrayList<>();

        if (password == null) {
            reasons.add("Passwort darf nicht nichts sein.");
            return new ValidationResult(reasons);
        }

        if (!hasMinLength(password, MIN_PASSWORD_LENGTH)) {
            reasons.add("Passwort ist zu kurz.");
        }

        if (!containsDigit(password)) {
            reasons.add("Mindestens eine Ziffer fehlt.");
        }

        if (!containsUpperCase(password)) {
            reasons.add("Mindestens ein Großbuchstabe fehlt.");
        }

        if (!containsLowerCase(password)) {
            reasons.add("Mindestens ein Kleinbuchstabe fehlt.");
        }

        if (isCommonPassword(password)) {
            reasons.add("Passwort ist zu unsicher.");
        }

        if (!containsSpecialChar(password, ALLOWED_SPECIAL_CHARS)) {
            reasons.add("Mindestens ein Sonderzeichen fehlt.");
        }

        return new ValidationResult(reasons);
    }

    private static boolean containsUpperCase(String password) {
        if (password == null) {
            return false;
        }

        char[] chars = password.toCharArray();

        for (char c : chars) {
            if (Character.isUpperCase(c)) {
                return true;
            }
        }

        return false;
    }

    private static boolean containsLowerCase(String password) {
        if (password == null) {
            return false;
        }

        char[] chars = password.toCharArray();

        for (char c : chars) {
            if (Character.isLowerCase(c)) {
                return true;
            }
        }

        return false;
    }

}
