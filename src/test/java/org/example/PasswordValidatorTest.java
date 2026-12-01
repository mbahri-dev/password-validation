package org.example;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PasswordValidatorTest {

    //hasMinLength Tests----------------------------------------------------
    @Test
    void hasMinLength_shouldReturnFalse_whenPasswordHasSevenCharacters() {
        //GIVEN
        boolean expected = false;
        String password = "Abc1def";
        int min = 8;

        //WHEN
        boolean actual = PasswordValidator.hasMinLength(password, min);

        //THEN
        assertEquals(expected, actual);

        // Kurzvariante
        // assertFalse(PasswordValidator.hasMinLength("Abc1def", 8));
    }

    @Test
    void hasMinLength_shouldReturnTrue_whenPasswordHasEightCharacters() {
        //GIVEN
        boolean expected = true;
        String password = "Abc1defg";
        int min = 8;

        //WHEN
        boolean actual = PasswordValidator.hasMinLength(password, min);

        //THEN
        assertEquals(expected, actual);

        // Kurzvariante
        // assertTrue(PasswordValidator.hasMinLength("Abc1defg", 8));
    }

    @Test
    void hasMinLength_shouldReturnTrue_whenPasswordHasNineCharacters() {
        //GIVEN
        boolean expected = true;
        String password = "Abc1defgh";
        int min = 8;

        //WHEN
        boolean actual = PasswordValidator.hasMinLength(password, min);

        //THEN
        assertEquals(expected, actual);

        // Kurzvariante
        // assertTrue(PasswordValidator.hasMinLength("Abc1defgh", 8));
    }

    @Test
    void hasMinLength_shouldReturnFalse_whenPasswordIsEmpty() {
        //GIVEN
        boolean expected = false;
        String password = "";
        int min = 8;

        //WHEN
        boolean actual = PasswordValidator.hasMinLength(password, min);

        //THEN
        assertEquals(expected, actual);

        // Kurzvariante
        // assertFalse(PasswordValidator.hasMinLength("", 8));
    }

    @Test
    void hasMinLength_shouldReturnFalse_whenPasswordIsNull() {
        //GIVEN
        boolean expected = false;
        String password = null;
        int min = 8;

        //WHEN
        boolean actual = PasswordValidator.hasMinLength(password, min);

        //THEN
        assertEquals(expected, actual);

        // Kurzvariante
        // assertFalse(PasswordValidator.hasMinLength(null, 8));
    }


    //containsDigit Tests----------------------------------------------------
    @Test
    void containsDigit_shouldReturnFalse_whenPasswordHasNoDigits() {
        //GIVEN
        boolean expected = false;
        String password = "Abcdefgh";

        //WHEN
        boolean actual = PasswordValidator.containsDigit(password);

        //THEN
        assertEquals(expected, actual);

        // Kurzvariante
        // assertFalse(PasswordValidator.containsDigit("Abcdefgh"));
    }

    @Test
    void containsDigit_shouldReturnTrue_whenPasswordHasOneDigit() {
        //GIVEN
        boolean expected = true;
        String password = "Abcdefg1";

        //WHEN
        boolean actual = PasswordValidator.containsDigit(password);

        //THEN
        assertEquals(expected, actual);

        // Kurzvariante
        // assertTrue(PasswordValidator.containsDigit("Abcdefg1"));
    }

    @Test
    void containsDigit_shouldReturnTrue_whenPasswordHasMultipleDigits() {
        //GIVEN
        boolean expected = true;
        String password = "Abcd1234";

        //WHEN
        boolean actual = PasswordValidator.containsDigit(password);

        //THEN
        assertEquals(expected, actual);

        // Kurzvariante
        // assertTrue(PasswordValidator.containsDigit("Abcd1234"));
    }

    @Test
    void containsDigit_shouldReturnTrue_whenPasswordContainsOnlyDigits() {
        //GIVEN
        boolean expected = true;
        String password = "12345678";

        //WHEN
        boolean actual = PasswordValidator.containsDigit(password);

        //THEN
        assertEquals(expected, actual);

        // Kurzvariante
        // assertTrue(PasswordValidator.containsDigit("12345678"));
    }


    //containsUpperAndLower Tests----------------------------------------------------
    @Test
    void containsUpperAndLower_shouldReturnFalse_whenPasswordHasOnlyUppercase() {
        //GIVEN
        boolean expected = false;
        String password = "ABCDEFGH";

        //WHEN
        boolean actual = PasswordValidator.containsUpperAndLower(password);

        //THEN
        assertEquals(expected, actual);

        // Kurzvariante
        // assertFalse(PasswordValidator.containsUpperAndLower("ABCDEFGH"));
    }

    @Test
    void containsUpperAndLower_shouldReturnFalse_whenPasswordHasOnlyLowercase() {
        //GIVEN
        boolean expected = false;
        String password = "abcdefgh";

        //WHEN
        boolean actual = PasswordValidator.containsUpperAndLower(password);

        //THEN
        assertEquals(expected, actual);

        // Kurzvariante
        // assertFalse(PasswordValidator.containsUpperAndLower("abcdefgh"));
    }

    @Test
    void containsUpperAndLower_shouldReturnTrue_whenPasswordHasUpperAndLowercase() {
        //GIVEN
        boolean expected = true;
        String password = "Abcdefgh";

        //WHEN
        boolean actual = PasswordValidator.containsUpperAndLower(password);

        //THEN
        assertEquals(expected, actual);

        // Kurzvariante
        // assertTrue(PasswordValidator.containsUpperAndLower("Abcdefgh"));
    }

    @Test
    void containsUpperAndLower_shouldReturnFalse_whenPasswordHasOnlyOneLetter() {
        //GIVEN
        boolean expected = false;
        String password = "A";

        //WHEN
        boolean actual = PasswordValidator.containsUpperAndLower(password);

        //THEN
        assertEquals(expected, actual);

        // Kurzvariante
        // assertFalse(PasswordValidator.containsUpperAndLower("A"));
    }


    //isCommonPassword Tests----------------------------------------------------
    @Test
    void isCommonPassword_shouldReturnTrue_whenPasswordIsPassword() {
        //GIVEN
        boolean expected = true;
        String password = "password";

        //WHEN
        boolean actual = PasswordValidator.isCommonPassword(password);

        //THEN
        assertEquals(expected, actual);

        // Kurzvariante
        // assertTrue(PasswordValidator.isCommonPassword("password"));
    }

    @Test
    void isCommonPassword_shouldReturnTrue_whenPasswordIsPasswort1() {
        //GIVEN
        boolean expected = true;
        String password = "Passwort1";

        //WHEN
        boolean actual = PasswordValidator.isCommonPassword(password);

        //THEN
        assertEquals(expected, actual);

        // Kurzvariante
        // assertTrue(PasswordValidator.isCommonPassword("Passwort1"));
    }

    @Test
    void isCommonPassword_shouldReturnTrue_whenPasswordIs12345678() {
        //GIVEN
        boolean expected = true;
        String password = "12345678";

        //WHEN
        boolean actual = PasswordValidator.isCommonPassword(password);

        //THEN
        assertEquals(expected, actual);

        // Kurzvariante
        // assertTrue(PasswordValidator.isCommonPassword("12345678"));
    }

    @Test
    void isCommonPassword_shouldReturnTrue_whenPasswordIsAa345678() {
        //GIVEN
        boolean expected = true;
        String password = "Aa345678";

        //WHEN
        boolean actual = PasswordValidator.isCommonPassword(password);

        //THEN
        assertEquals(expected, actual);

        // Kurzvariante
        // assertTrue(PasswordValidator.isCommonPassword("Aa345678"));
    }

    @Test
    void isCommonPassword_shouldReturnTrue_whenCommonPasswordIsUppercase() {
        //GIVEN
        boolean expected = true;
        String password = "PASSWORD";

        //WHEN
        boolean actual = PasswordValidator.isCommonPassword(password);

        //THEN
        assertEquals(expected, actual);

        // Kurzvariante
        // assertTrue(PasswordValidator.isCommonPassword("PASSWORD"));
    }

    @Test
    void isCommonPassword_shouldReturnTrue_whenCommonPasswordHasOuterSpaces() {
        //GIVEN
        boolean expected = true;
        String password = " password ";

        //WHEN
        boolean actual = PasswordValidator.isCommonPassword(password);

        //THEN
        assertEquals(expected, actual);

        // Kurzvariante
        // assertTrue(PasswordValidator.isCommonPassword(" password "));
    }

    @Test
    void isCommonPassword_shouldReturnFalse_whenPasswordIsNotInCommonList() {
        //GIVEN
        boolean expected = false;
        String password = "Abcdef1g";

        //WHEN
        boolean actual = PasswordValidator.isCommonPassword(password);

        //THEN
        assertEquals(expected, actual);

        // Kurzvariante
        // assertFalse(PasswordValidator.isCommonPassword("Abcdef1g"));
    }


    //containsSpecialChar Tests----------------------------------------------------
    @Test
    void containsSpecialChar_shouldReturnFalse_whenPasswordHasNoSpecialChar() {
        //GIVEN
        boolean expected = false;
        String password = "Abcdefg1";
        String allowed = "!@#$%^&*?_-+";

        //WHEN
        boolean actual = PasswordValidator.containsSpecialChar(password, allowed);

        //THEN
        assertEquals(expected, actual);

        // Kurzvariante
        // assertFalse(PasswordValidator.containsSpecialChar("Abcdefg1", "!@#$%^&*?_-+"));
    }

    @Test
    void containsSpecialChar_shouldReturnTrue_whenPasswordHasAllowedSpecialChar() {
        //GIVEN
        boolean expected = true;
        String password = "Abcdefg1!";
        String allowed = "!@#$%^&*?_-+";

        //WHEN
        boolean actual = PasswordValidator.containsSpecialChar(password, allowed);

        //THEN
        assertEquals(expected, actual);

        // Kurzvariante
        // assertTrue(PasswordValidator.containsSpecialChar("Abcdefg1!", "!@#$%^&*?_-+"));
    }

    @Test
    void containsSpecialChar_shouldReturnFalse_whenPasswordHasDisallowedSpecialChar() {
        //GIVEN
        boolean expected = false;
        String password = "Abcdefg1.";
        String allowed = "!@#$%^&*?_-+";

        //WHEN
        boolean actual = PasswordValidator.containsSpecialChar(password, allowed);

        //THEN
        assertEquals(expected, actual);

        // Kurzvariante
        // assertFalse(PasswordValidator.containsSpecialChar("Abcdefg1.", "!@#$%^&*?_-+"));
    }

    //isValid Tests----------------------------------------------------
    @Test
    void isValid_shouldReturnFalse_whenPasswordIsTooShort() {
        //GIVEN
        boolean expected = false;
        String password = "Abc1de!";

        //WHEN
        boolean actual = PasswordValidator.isValid(password);

        //THEN
        assertEquals(expected, actual);

        // Kurzvariante
        // assertFalse(PasswordValidator.isValid("Abc1de!"));
    }

    @Test
    void isValid_shouldReturnFalse_whenPasswordHasNoDigits() {
        //GIVEN
        boolean expected = false;
        String password = "Abcdefg!";

        //WHEN
        boolean actual = PasswordValidator.isValid(password);

        //THEN
        assertEquals(expected, actual);

        // Kurzvariante
        // assertFalse(PasswordValidator.isValid("Abcdefg!"));
    }

    @Test
    void isValid_shouldReturnFalse_whenPasswordHasNoUppercase() {
        //GIVEN
        boolean expected = false;
        String password = "abcdef1!";

        //WHEN
        boolean actual = PasswordValidator.isValid(password);

        //THEN
        assertEquals(expected, actual);

        // Kurzvariante
        // assertFalse(PasswordValidator.isValid("abcdef1!"));
    }

    @Test
    void isValid_shouldReturnFalse_whenPasswordHasNoLowercase() {
        //GIVEN
        boolean expected = false;
        String password = "ABCDEF1!";

        //WHEN
        boolean actual = PasswordValidator.isValid(password);

        //THEN
        assertEquals(expected, actual);

        // Kurzvariante
        // assertFalse(PasswordValidator.isValid("ABCDEF1!"));
    }

    @Test
    void isValid_shouldReturnFalse_whenPasswordIsCommon() {
        //GIVEN
        boolean expected = false;
        String password = "Passwort1";

        //WHEN
        boolean actual = PasswordValidator.isValid(password);

        //THEN
        assertEquals(expected, actual);

        // Kurzvariante
        // assertFalse(PasswordValidator.isValid("Passwort1"));
    }

    @Test
    void isValid_shouldReturnTrue_whenPasswordMeetsAllCriteria() {
        //GIVEN
        boolean expected = true;
        String password = "Abcdef1g!";

        //WHEN
        boolean actual = PasswordValidator.isValid(password);

        //THEN
        assertEquals(expected, actual);

        // Kurzvariante
        // assertTrue(PasswordValidator.isValid("Abcdef1g!"));
    }

    @Test
    void isValid_shouldReturnTrue_whenPasswordIsVeryLongAndValid() {
        //GIVEN
        boolean expected = true;
        String password = "Abc1!".repeat(20);

        //WHEN
        boolean actual = PasswordValidator.isValid(password);

        //THEN
        assertEquals(expected, actual);

        // Kurzvariante
        // assertTrue(PasswordValidator.isValid("Abc1!".repeat(250)));
    }

    @Test
    void isValid_shouldReturnFalse_whenPasswordIsNull() {
        //GIVEN
        boolean expected = false;
        String password = null;

        //WHEN
        boolean actual = PasswordValidator.isValid(password);

        //THEN
        assertEquals(expected, actual);

        // Kurzvariante
        // assertFalse(PasswordValidator.isValid(null));
    }

    @Test
    void isValid_shouldReturnFalse_whenPasswordHasNoSpecialChar() {
        //GIVEN
        boolean expected = false;
        String password = "Abcdef1g";

        //WHEN
        boolean actual = PasswordValidator.isValid(password);

        //THEN
        assertEquals(expected, actual);

        // Kurzvariante
        // assertFalse(PasswordValidator.isValid("Abcdef1g"));
    }


    //generateSecurePassword Tests----------------------------------------------------
    @Test
    void generateSecurePassword_shouldReturnCorrectLength_whenLengthIsTwelve() {
        //GIVEN
        int expected = 12;
        int length = 12;
        String allowedSpecials = "!@#$%^&*?_-+";

        //WHEN
        String password = PasswordValidator.generateSecurePassword(length, allowedSpecials);
        int actual = password.length();

        //THEN
        assertEquals(expected, actual);

        // Kurzvariante
        // assertEquals(12, PasswordValidator.generateSecurePassword(12, "!@#$%^&*?_-+").length());
    }

    @Test
    void generateSecurePassword_shouldReturnValidPassword_whenLengthIsEight() {
        //GIVEN
        boolean expected = true;
        int length = 8;
        String allowedSpecials = "!@#$%^&*?_-+";

        //WHEN
        String password = PasswordValidator.generateSecurePassword(length, allowedSpecials);
        boolean actual = PasswordValidator.isValid(password);

        //THEN
        assertEquals(expected, actual);

        // Kurzvariante
        // assertTrue(PasswordValidator.isValid(PasswordValidator.generateSecurePassword(8, "!@#$%^&*?_-+")));
    }

    @Test
    void generateSecurePassword_shouldContainAllowedSpecialChar_whenOnlyExclamationMarkIsAllowed() {
        //GIVEN
        boolean expected = true;
        int length = 12;
        String allowedSpecials = "!";

        //WHEN
        String password = PasswordValidator.generateSecurePassword(length, allowedSpecials);
        boolean actual = PasswordValidator.containsSpecialChar(password, allowedSpecials);

        //THEN
        assertEquals(expected, actual);

        // Kurzvariante
        // assertTrue(PasswordValidator.containsSpecialChar(PasswordValidator.generateSecurePassword(12, "!"), "!"));
    }

    //validate Tests----------------------------------------------------
    @Test
    void validate_shouldReturnNoReasons_whenPasswordIsValid() {
        //GIVEN
        List<String> expected = List.of();
        String password = "Abcdef1g!";

        //WHEN
        ValidationResult result = PasswordValidator.validate(password);
        List<String> actual = result.getReasons();

        //THEN
        assertEquals(expected, actual);
        assertTrue(result.isValid());

        // Kurzvariante
        // assertTrue(PasswordValidator.validate("Abcdef1g!").isValid());
        // assertEquals(List.of(), PasswordValidator.validate("Abcdef1g!").getReasons());
    }

    @Test
    void validate_shouldReturnMultipleReasons_whenPasswordIsInvalid() {
        //GIVEN
        List<String> expected = List.of(
                "Passwort ist zu kurz.",
                "Mindestens eine Ziffer fehlt.",
                "Mindestens ein Großbuchstabe fehlt.",
                "Mindestens ein Sonderzeichen fehlt."
        );

        String password = "abc";

        //WHEN
        ValidationResult result = PasswordValidator.validate(password);
        List<String> actual = result.getReasons();

        //THEN
        assertEquals(expected, actual);
        assertFalse(result.isValid());

        // Kurzvariante
        // assertEquals(expected, PasswordValidator.validate("abc").getReasons());
        // assertFalse(PasswordValidator.validate("abc").isValid());
    }

    @Test
    void validate_shouldReturnReasons_whenPasswordIsCommonAndHasNoSpecialChar() {
        //GIVEN
        List<String> expected = List.of(
                "Passwort ist zu unsicher.",
                "Mindestens ein Sonderzeichen fehlt."
        );

        String password = "Passwort1";

        //WHEN
        ValidationResult result = PasswordValidator.validate(password);
        List<String> actual = result.getReasons();

        //THEN
        assertEquals(expected, actual);
        assertFalse(result.isValid());

        // Kurzvariante
        // assertEquals(expected, PasswordValidator.validate("Passwort1").getReasons());
        // assertFalse(PasswordValidator.validate("Passwort1").isValid());
    }
}