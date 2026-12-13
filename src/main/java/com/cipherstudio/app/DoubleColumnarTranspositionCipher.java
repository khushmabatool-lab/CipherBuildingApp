package com.cipherstudio.app;

import java.util.Arrays;

public class DoubleColumnarTranspositionCipher implements CipherAlgorithm {

    @Override
    public String encrypt(String text, String key) {

        String[] keys = validateKey(key);

        // First transposition
        String firstPass = encryptOnce(text, keys[0]);

        // Second transposition
        return encryptOnce(firstPass, keys[1]);
    }

    @Override
    public String decrypt(String text, String key) {

        String[] keys = validateKey(key);

        // Reverse the second transposition first
        String firstPass = decryptOnce(text, keys[1]);

        // Reverse the first transposition
        return decryptOnce(firstPass, keys[0]);
    }

    private String encryptOnce(String text, String keyword) {

        int columns = keyword.length();
        int rows = (int) Math.ceil((double) text.length() / columns);

        int[] order = getColumnOrder(keyword);

        StringBuilder result = new StringBuilder();

        for (int col : order) {
            for (int row = 0; row < rows; row++) {

                int index = row * columns + col;

                if (index < text.length()) {
                    result.append(text.charAt(index));
                }
            }
        }

        return result.toString();
    }

    private String decryptOnce(String text, String keyword) {

        int columns = keyword.length();
        int length = text.length();

        int rows = (int) Math.ceil((double) length / columns);

        int[] order = getColumnOrder(keyword);

        char[][] grid = new char[rows][columns];

        int index = 0;

        for (int col : order) {

            for (int row = 0; row < rows; row++) {

                int position = row * columns + col;

                if (position < length) {
                    grid[row][col] = text.charAt(index++);
                }
            }
        }

        StringBuilder result = new StringBuilder();

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < columns; col++) {

                int position = row * columns + col;

                if (position < length) {
                    result.append(grid[row][col]);
                }
            }
        }

        return result.toString();
    }

    private int[] getColumnOrder(String keyword) {

        Integer[] order = new Integer[keyword.length()];

        for (int i = 0; i < order.length; i++) {
            order[i] = i;
        }

        Arrays.sort(order, (a, b) -> {

            char first = Character.toUpperCase(keyword.charAt(a));
            char second = Character.toUpperCase(keyword.charAt(b));

            if (first != second) {
                return Character.compare(first, second);
            }

            return Integer.compare(a, b);
        });

        int[] result = new int[order.length];

        for (int i = 0; i < order.length; i++) {
            result[i] = order[i];
        }

        return result;
    }

    private String[] validateKey(String key) {

        if (key == null) {
            throw new IllegalArgumentException(
                "Two keywords are required."
            );
        }

        String[] keys = key.split(",", -1);

        if (keys.length != 2) {
            throw new IllegalArgumentException(
                "Enter two keywords separated by a comma."
            );
        }

        keys[0] = keys[0].trim();
        keys[1] = keys[1].trim();

        if (keys[0].isEmpty() || keys[1].isEmpty()) {
            throw new IllegalArgumentException(
                "Both keywords must be provided."
            );
        }

        return keys;
    }
}