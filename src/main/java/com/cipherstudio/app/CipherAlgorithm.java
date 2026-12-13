package com.cipherstudio.app;

public interface CipherAlgorithm {

    String encrypt(String text, String key);

    String decrypt(String text, String key);

}