package com.ah.hexago.verifiers;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class NameVerifierAdapterTest {

    private NameVerifierAdapter nameVerifierAdapter = new NameVerifierAdapter();

    @Test
    public void givenAZeroLengthName_returnsFalse() {
        assertFalse(nameVerifierAdapter.verifyName(""));
    }

    @Test
    public void givenANameOfWhitespaceOnly_returnsFalse() {
        assertFalse(nameVerifierAdapter.verifyName("   "));
    }


    @Test
    public void givenANameWithNonAlphabeticCharacters_returnsFalse() {
        assertFalse(nameVerifierAdapter.verifyName("Bob9"));
        assertFalse(nameVerifierAdapter.verifyName("11Bob"));
        assertFalse(nameVerifierAdapter.verifyName("123Bob9"));
        assertFalse(nameVerifierAdapter.verifyName("Hello my 7 name is"));
    }

    @Test
    public void givenANameWithOnlyAlphabeticCharacters_returnsTrue() {
        assertTrue(nameVerifierAdapter.verifyName("hello"));
        assertTrue(nameVerifierAdapter.verifyName("hello my name is"));
    }
}