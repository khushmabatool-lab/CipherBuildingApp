package com.cipherstudio.app;

import java.nio.charset.StandardCharsets;

public class XORCipher implements CipherAlgorithm {

    @Override
    public String encrypt(String text, String key) {

        if (key == null || key.isEmpty()) {
            throw new IllegalArgumentException("Key cannot be empty.");
        }

        byte[] textBytes = text.getBytes(StandardCharsets.UTF_8);
        byte[] keyBytes = key.getBytes(StandardCharsets.UTF_8);

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < textBytes.length; i++) {

            byte encrypted = (byte) (
                textBytes[i] ^ keyBytes[i % keyBytes.length]
            );

            result.append(String.format("%02X", encrypted & 0xFF));
        }

        return result.toString();
    }

    @Override
    public String decrypt(String text, String key) {

        if (key == null || key.isEmpty()) {
            throw new IllegalArgumentException("Key cannot be empty.");
        }

        if (text == null || text.length() % 2 != 0 || !text.matches("[0-9A-Fa-f]*")) {
            throw new IllegalArgumentException("Invalid XOR ciphertext.");
        }

        byte[] keyBytes = key.getBytes(StandardCharsets.UTF_8);
        byte[] encryptedBytes = new byte[text.length() / 2];

        for (int i = 0; i < encryptedBytes.length; i++) {
            encryptedBytes[i] = (byte) Integer.parseInt(
                text.substring(i * 2, i * 2 + 2), 16
            );
        }

        byte[] decrypted = new byte[encryptedBytes.length];

        for (int i = 0; i < encryptedBytes.length; i++) {
            decrypted[i] = (byte) (
                encryptedBytes[i] ^ keyBytes[i % keyBytes.length]
            );
        }

        return new String(decrypted, StandardCharsets.UTF_8);
    }
}