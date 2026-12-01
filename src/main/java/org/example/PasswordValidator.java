package org.example;

import java.util.Locale;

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

        String[] commonPasswords = {"password", "passwort1", "12345678", "aa345678"};

        String normalizedPassword = password.trim().toLowerCase(Locale.ROOT);

        for (String commonPassword : commonPasswords) {
            if (normalizedPassword.equals(commonPassword)) {
                return true;
            }
        }

        return false;
    }

    //public static boolean containsSpecialChar(String password, String allowed)

    //public static boolean isValid(String password)

}
