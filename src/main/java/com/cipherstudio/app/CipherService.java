package com.cipherstudio.app;

import org.springframework.stereotype.Service;

@Service
public class CipherService {

    private final CaesarCipher caesarCipher = new CaesarCipher();
    private final XORCipher xorCipher = new XORCipher();
    private final VigenereCipher vigenereCipher = new VigenereCipher();
    private final RailFenceCipher railFenceCipher = new RailFenceCipher();
    private final DoubleColumnarTranspositionCipher doubleColumnarCipher =
            new DoubleColumnarTranspositionCipher();

    public String encrypt(String algorithm, String text, String key) {

        CipherAlgorithm cipher = getAlgorithm(algorithm);

        return cipher.encrypt(text, key);
    }

    public String decrypt(String algorithm, String text, String key) {

        CipherAlgorithm cipher = getAlgorithm(algorithm);

        return cipher.decrypt(text, key);
    }

    private CipherAlgorithm getAlgorithm(String algorithm) {

        if (algorithm == null) {
            throw new IllegalArgumentException("Please select an algorithm.");
        }

        return switch (algorithm.toLowerCase().trim()) {

            case "caesar" -> caesarCipher;

            case "xor" -> xorCipher;

            case "vigenere" -> vigenereCipher;

            case "rail-fence" -> railFenceCipher;

            case "double-columnar" -> doubleColumnarCipher;

            default -> throw new IllegalArgumentException(
                    "Invalid algorithm selected."
            );
        };
    }
}