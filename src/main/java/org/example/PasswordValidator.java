package org.example;

import java.util.Locale;
import java.util.Set;

public final class PasswordValidator {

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
        if (password == null) {
            return false;
        }

        boolean hasUpper = false;
        boolean hasLower = false;

        char[] chars = password.toCharArray();

        for (char c : chars) {
            if (Character.isUpperCase(c)) {
                hasUpper = true;
            }

            if (Character.isLowerCase(c)) {
                hasLower = true;
            }

            if (hasUpper && hasLower) {
                return true;
            }
        }

        return hasUpper && hasLower;
    }

    public static boolean isCommonPassword(String password) {
        if (password == null) {
            return false;
        }

        String normalizedPassword = password.trim().toLowerCase(Locale.ROOT);

        return COMMON_PASSWORDS.contains(normalizedPassword);
    }

    private static final Set<String> COMMON_PASSWORDS = Set.of("password", "passwort1", "12345678", "aa345678");

    //public static boolean containsSpecialChar(String password, String allowed)

    public static boolean isValid(String password) {
        if (!hasMinLength(password, 8)) {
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

        return true;
    }

}
