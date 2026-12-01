package org.example;

public final class PasswordValidator {

    public static boolean hasMinLength(String password, int min) {
        if (password == null) {
            return false;
        }
        return password.length() >= min;
    }

    public static boolean containsDigit(String password) {
        return true;
    }

    //public static boolean containsUpperAndLower(String password)

    //public static boolean isCommonPassword(String password)

    //public static boolean containsSpecialChar(String password, String allowed)

    //public static boolean isValid(String password)

}
