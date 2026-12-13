package com.cipherstudio.app;

public class RailFenceCipher implements CipherAlgorithm {

    @Override
    public String encrypt(String text, String key) {

        int rails = validateKey(key);

        if (rails == 1 || text.length() <= 1) {
            return text;
        }

        StringBuilder[] fence = new StringBuilder[rails];

        for (int i = 0; i < rails; i++) {
            fence[i] = new StringBuilder();
        }

        int row = 0;
        int direction = 1;

        for (char ch : text.toCharArray()) {

            fence[row].append(ch);

            if (row == 0) {
                direction = 1;
            } else if (row == rails - 1) {
                direction = -1;
            }

            row += direction;
        }

        StringBuilder result = new StringBuilder();

        for (StringBuilder rail : fence) {
            result.append(rail);
        }

        return result.toString();
    }

    @Override
    public String decrypt(String text, String key) {

        int rails = validateKey(key);

        if (rails == 1 || text.length() <= 1) {
            return text;
        }

        int length = text.length();

        int[] pattern = new int[length];

        int row = 0;
        int direction = 1;

        int[] railCounts = new int[rails];

        for (int i = 0; i < length; i++) {

            pattern[i] = row;
            railCounts[row]++;

            if (row == 0) {
                direction = 1;
            } else if (row == rails - 1) {
                direction = -1;
            }

            row += direction;
        }

        String[] railData = new String[rails];

        int index = 0;

        for (int i = 0; i < rails; i++) {

            railData[i] = text.substring(
                index, index + railCounts[i]
            );

            index += railCounts[i];
        }

        int[] positions = new int[rails];

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < length; i++) {

            int currentRail = pattern[i];

            result.append(
                railData[currentRail].charAt(positions[currentRail])
            );

            positions[currentRail]++;
        }

        return result.toString();
    }

    private int validateKey(String key) {

        try {
            int rails = Integer.parseInt(key);

            if (rails < 1 || rails > 1000) {
                throw new IllegalArgumentException(
                    "Rails must be between 1 and 1000."
                );
            }

            return rails;

        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                "Key must be a valid number."
            );
        }
    }
}
