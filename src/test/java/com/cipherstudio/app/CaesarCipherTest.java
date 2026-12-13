package com.cipherstudio.app;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CaesarCipherTest {

    private final CaesarCipher cipher = new CaesarCipher();

    @Test
    void testEncryption() {
        String result = cipher.encrypt("HELLO", "3");

        assertEquals("KHOOR", result);
    }

    @Test
    void testDecryption() {
        String result = cipher.decrypt("KHOOR", "3");

        assertEquals("HELLO", result);
    }

    @Test
    void testUpperAndLowerCase() {
        String result = cipher.encrypt("Hello World", "3");

        assertEquals("Khoor Zruog", result);
    }

    @Test
    void testSpacesAndSpecialCharacters() {
        String result = cipher.encrypt("Hello 123!", "3");

        assertEquals("Khoor 123!", result);
    }

    @Test
    void testNegativeShift() {
        String result = cipher.encrypt("ABC", "-3");

        assertEquals("XYZ", result);
    }

    @Test
    void testLargeShift() {
        String result = cipher.encrypt("ABC", "29");

        assertEquals("DEF", result);
    }

    @Test
    void testEmptyText() {
        String result = cipher.encrypt("", "3");

        assertEquals("", result);
    }
}
