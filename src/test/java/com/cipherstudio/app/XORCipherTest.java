package com.cipherstudio.app;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class XORCipherTest {

    private final XORCipher cipher = new XORCipher();

    @Test
    void testEncryption() {
        String result = cipher.encrypt("HELLO", "KEY");

        assertNotNull(result);
        assertEquals(10, result.length());
    }

    @Test
    void testDecryption() {
        String encrypted = cipher.encrypt("HELLO", "KEY");
        String decrypted = cipher.decrypt(encrypted, "KEY");

        assertEquals("HELLO", decrypted);
    }

    @Test
    void testEncryptionAndDecryptionWithSpaces() {
        String original = "Hello World!";
        String encrypted = cipher.encrypt(original, "Secret");
        String decrypted = cipher.decrypt(encrypted, "Secret");

        assertEquals(original, decrypted);
    }

    @Test
    void testEmptyText() {
        String result = cipher.encrypt("", "KEY");

        assertEquals("", result);
    }

    @Test
    void testEmptyKey() {
        assertThrows(
            IllegalArgumentException.class,
            () -> cipher.encrypt("HELLO", "")
        );
    }

    @Test
    void testInvalidCiphertext() {
        assertThrows(
            IllegalArgumentException.class,
            () -> cipher.decrypt("XYZ", "KEY")
        );
    }

    @Test
    void testInvalidCiphertextCharacters() {
        assertThrows(
            IllegalArgumentException.class,
            () -> cipher.decrypt("GH12", "KEY")
        );
    }

    @Test
    void testUnicodeText() {
        String original = "Hello Pakistan!";
        String encrypted = cipher.encrypt(original, "KEY");
        String decrypted = cipher.decrypt(encrypted, "KEY");

        assertEquals(original, decrypted);
    }
}  