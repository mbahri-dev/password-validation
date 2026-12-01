package org.example;

import org.junit.jupiter.api.Test;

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

    //METHODENNAME Tests----------------------------------------------------
}