package com.example.project.utils;

import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class InputValidatorTest {

    @Test
    public void validEmail_passesValidation() {
        assertFalse(InputValidator.isInvalidEmail("user@example.com"));
    }

    @Test
    public void invalidEmail_failsValidation() {
        assertTrue(InputValidator.isInvalidEmail("invalid-email"));
    }

    @Test
    public void validCanadianPostalCode_passesValidation() {
        assertFalse(InputValidator.isInvalidPostalCode("N2L 3G1"));
    }

    @Test
    public void shortCardNumber_failsValidation() {
        assertTrue(InputValidator.isInvalidCardNumber("1234567"));
    }

    @Test
    public void validCardNumber_passesValidation() {
        assertFalse(InputValidator.isInvalidCardNumber("4242424242424242"));
    }

    @Test
    public void pastExpiry_failsValidation() {
        assertTrue(InputValidator.isInvalidExpiry("01/20"));
    }
}
