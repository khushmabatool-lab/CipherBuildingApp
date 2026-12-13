package com.cipherstudio.app;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VigenereCipherTest {

    private final VigenereCipher cipher = new VigenereCipher();

    @Test
    void testEncryption() {
        assertEquals(
            "LXFOPV EF RNHR!",
            cipher.encrypt("ATTACK AT DAWN!", "LEMON")
        );
    }

    @Test
    void testDecryption() {
        assertEquals(
            "ATTACK AT DAWN!",
            cipher.decrypt("LXFOPV EF RNHR!", "LEMON")
        );
    }

    @Test
    void testEncryptionAndDecryption() {
        String original = "Hello Pakistan!";
        String encrypted = cipher.encrypt(original, "KEY");
        String decrypted = cipher.decrypt(encrypted, "KEY");

        assertEquals(original, decrypted);
    }

    @Test
    void testUpperAndLowerCase() {
        assertEquals(
            "Lxfopv Ef Rnhr!",
            cipher.encrypt("Attack At Dawn!", "LEMON")
        );
    }

    @Test
    void testSpacesAndNumbers() {
        String original = "Hello 123 World!";
        String encrypted = cipher.encrypt(original, "KEY");
        String decrypted = cipher.decrypt(encrypted, "KEY");

        assertEquals(original, decrypted);
    }

    @Test
    void testEmptyText() {
        assertEquals("", cipher.encrypt("", "KEY"));
    }

    @Test
    void testEmptyKey() {
        assertThrows(
            IllegalArgumentException.class,
            () -> cipher.encrypt("HELLO", "")
        );
    }

    @Test
    void testInvalidKey() {
        assertThrows(
            IllegalArgumentException.class,
            () -> cipher.encrypt("HELLO", "KEY123")
        );
    }

    @Test
    void testNullKey() {
        assertThrows(
            IllegalArgumentException.class,
            () -> cipher.encrypt("HELLO", null)
        );
    }

    @Test
    void testDecryptionWithInvalidKey() {
        assertThrows(
            IllegalArgumentException.class,
            () -> cipher.decrypt("HELLO", "123")
        );
    }
}
