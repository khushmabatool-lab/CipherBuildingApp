package com.cipherstudio.app;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cipher")
@CrossOrigin(origins = "*")
public class CipherController {

    private final CipherService cipherService;

    public CipherController(CipherService cipherService) {
        this.cipherService = cipherService;
    }

    @PostMapping("/encrypt")
    public ResponseEntity<?> encrypt(@RequestBody CipherRequest request) {

        try {
            validateRequest(request);

            String result = cipherService.encrypt(
                    request.getAlgorithm(),
                    request.getText(),
                    request.getKey()
            );

            return ResponseEntity.ok(
                    new CipherResponse(result, "Encryption successful")
            );

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(
                    new ErrorResponse(e.getMessage())
            );
        }
    }

    @PostMapping("/decrypt")
    public ResponseEntity<?> decrypt(@RequestBody CipherRequest request) {

        try {
            validateRequest(request);

            String result = cipherService.decrypt(
                    request.getAlgorithm(),
                    request.getText(),
                    request.getKey()
            );

            return ResponseEntity.ok(
                    new CipherResponse(result, "Decryption successful")
            );

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(
                    new ErrorResponse(e.getMessage())
            );
        }
    }

    private void validateRequest(CipherRequest request) {

        if (request == null
                || request.getAlgorithm() == null
                || request.getText() == null
                || request.getKey() == null) {

            throw new IllegalArgumentException(
                    "Algorithm, text and key are required."
            );
        }

        if (request.getText().isEmpty()) {
            throw new IllegalArgumentException(
                    "Please enter some text."
            );
        }

        if (request.getKey().isEmpty()) {
            throw new IllegalArgumentException(
                    "Please enter a key."
            );
        }
    }

    public static class CipherRequest {

        private String algorithm;
        private String text;
        private String key;

        public String getAlgorithm() {
            return algorithm;
        }

        public void setAlgorithm(String algorithm) {
            this.algorithm = algorithm;
        }

        public String getText() {
            return text;
        }

        public void setText(String text) {
            this.text = text;
        }

        public String getKey() {
            return key;
        }

        public void setKey(String key) {
            this.key = key;
        }
    }

    public record CipherResponse(String result, String message) {}

    public record ErrorResponse(String error) {}
}