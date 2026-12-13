package com.cipherstudio.app;

public class VigenereCipher implements CipherAlgorithm {

    @Override
    public String encrypt(String text, String key) {
        validateKey(key);

        StringBuilder result = new StringBuilder();
        int keyIndex = 0;

        for (char ch : text.toCharArray()) {

            if (Character.isLetter(ch)) {

                char base = Character.isUpperCase(ch) ? 'A' : 'a';

                int shift = Character.toUpperCase(
                    key.charAt(keyIndex % key.length())
                ) - 'A';

                char encrypted = (char) (
                    base + (ch - base + shift) % 26
                );

                result.append(encrypted);
                keyIndex++;

            } else {
                result.append(ch);
            }
        }

        return result.toString();
    }

    @Override
    public String decrypt(String text, String key) {
        validateKey(key);

        StringBuilder result = new StringBuilder();
        int keyIndex = 0;

        for (char ch : text.toCharArray()) {

            if (Character.isLetter(ch)) {

                char base = Character.isUpperCase(ch) ? 'A' : 'a';

                int shift = Character.toUpperCase(
                    key.charAt(keyIndex % key.length())
                ) - 'A';

                char decrypted = (char) (
                    base + (ch - base - shift + 26) % 26
                );

                result.append(decrypted);
                keyIndex++;

            } else {
                result.append(ch);
            }
        }

        return result.toString();
    }

    private void validateKey(String key) {
        if (key == null || key.isEmpty()
                || !key.matches("[a-zA-Z]+")) {
            throw new IllegalArgumentException(
                "Key must contain English letters only."
            );
        }
    }
}