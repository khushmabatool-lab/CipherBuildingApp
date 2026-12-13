package com.cipherstudio.app;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RailFenceCipherTest {

    private final RailFenceCipher cipher = new RailFenceCipher();

    @Test
    void testEncryptionWithThreeRails() {
        String result = cipher.encrypt(
            "WEAREDISCOVEREDFLEEATONCE", "3"
        );

        assertEquals("WECRLTEERDSOEEFEAOCAIVDEN", result);
    }

    @Test
    void testDecryptionWithThreeRails() {
        String result = cipher.decrypt(
            "WECRLTEERDSOEEFEAOCAIVDEN", "3"
        );

        assertEquals("WEAREDISCOVEREDFLEEATONCE", result);
    }

    @Test
    void testEncryptionDecryptionRoundTrip() {
        String original = "HELLO WORLD";

        String encrypted = cipher.encrypt(original, "3");
        String decrypted = cipher.decrypt(encrypted, "3");

        assertEquals(original, decrypted);
    }

    @Test
    void testSingleRail() {
        String original = "HELLO WORLD";

        assertEquals(original, cipher.encrypt(original, "1"));
        assertEquals(original, cipher.decrypt(original, "1"));
    }

    @Test
    void testSingleCharacter() {
        assertEquals("A", cipher.encrypt("A", "3"));
        assertEquals("A", cipher.decrypt("A", "3"));
    }

    @Test
    void testRailsGreaterThanTextLength() {
        String original = "ABC";

        String encrypted = cipher.encrypt(original, "5");
        String decrypted = cipher.decrypt(encrypted, "5");

        assertEquals(original, decrypted);
    }

    @Test
    void testInvalidNonNumericKey() {
        assertThrows(
            IllegalArgumentException.class,
            () -> cipher.encrypt("HELLO", "abc")
        );
    }

    @Test
    void testInvalidRailsBelowRange() {
        assertThrows(
            IllegalArgumentException.class,
            () -> cipher.encrypt("HELLO", "0")
        );
    }

    @Test
    void testInvalidRailsAboveRange() {
        assertThrows(
            IllegalArgumentException.class,
            () -> cipher.encrypt("HELLO", "1001")
        );
    }
}
