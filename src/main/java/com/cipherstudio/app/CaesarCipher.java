package com.cipherstudio.app;

public class CaesarCipher implements CipherAlgorithm {

    @Override
    public String encrypt(String text, String key) {

        int shift = Integer.parseInt(key);
        StringBuilder result = new StringBuilder();

        for (char ch : text.toCharArray()) {

            if (Character.isUpperCase(ch)) {
                char encrypted = (char) ('A' + (ch - 'A' + shift % 26 + 26) % 26);
                result.append(encrypted);
            }

            else if (Character.isLowerCase(ch)) {
                char encrypted = (char) ('a' + (ch - 'a' + shift % 26 + 26) % 26);
                result.append(encrypted);
            }

            else {
                result.append(ch);
            }
        }

        return result.toString();
    }

    @Override
    public String decrypt(String text, String key) {

        int shift = Integer.parseInt(key);

        return encrypt(text, String.valueOf(-shift));
    }
}
