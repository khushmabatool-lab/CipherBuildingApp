package com.cipherstudio.app;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DoubleColumnarTranspositionCipherTest {

    private final DoubleColumnarTranspositionCipher cipher =
            new DoubleColumnarTranspositionCipher();

    @Test
    void testEncryptionAndDecryption() {
        String original = "HELLOWORLD";
        String key = "ZEBRA, TIGER";

        String encrypted = cipher.encrypt(original, key);
        String decrypted = cipher.decrypt(encrypted, key);

        assertEquals(original, decrypted);
    }

    @Test
    void testEncryptionProducesDifferentText() {
        String original = "HELLOWORLD";

        String encrypted = cipher.encrypt(original, "ZEBRA,TIGER");

        assertNotEquals(original, encrypted);
    }

    @Test
    void testRoundTripWithSpaces() {
        String original = "HELLO WORLD FROM CIPHER STUDIO";

        String encrypted = cipher.encrypt(original, "SECRET,CIPHER");
        String decrypted = cipher.decrypt(encrypted, "SECRET,CIPHER");

        assertEquals(original, decrypted);
    }

    @Test
    void testRoundTripWithSingleCharacter() {
        String original = "A";

        String encrypted = cipher.encrypt(original, "KEY,CODE");

        assertEquals(original, cipher.decrypt(encrypted, "KEY,CODE"));
    }

    @Test
    void testRoundTripWithEmptyText() {
        String original = "";

        String encrypted = cipher.encrypt(original, "KEY,CODE");

        assertEquals(original, cipher.decrypt(encrypted, "KEY,CODE"));
    }

    @Test
    void testRoundTripWithRepeatedKeywordLetters() {
        String original = "INFORMATIONSECURITY";

        String encrypted = cipher.encrypt(original, "LETTER,APPLE");
        String decrypted = cipher.decrypt(encrypted, "LETTER,APPLE");

        assertEquals(original, decrypted);
    }

    @Test
    void testInvalidNullKey() {
        assertThrows(
            IllegalArgumentException.class,
            () -> cipher.encrypt("HELLO", null)
        );
    }

    @Test
    void testInvalidSingleKeyword() {
        assertThrows(
            IllegalArgumentException.class,
            () -> cipher.encrypt("HELLO", "SECRET")
        );
    }

    @Test
    void testInvalidEmptyKeyword() {
        assertThrows(
            IllegalArgumentException.class,
            () -> cipher.encrypt("HELLO", "SECRET,")
        );
    }

    @Test
    void testInvalidBothKeywordsEmpty() {
        assertThrows(
            IllegalArgumentException.class,
            () -> cipher.encrypt("HELLO", ",")
        );
    }
}
