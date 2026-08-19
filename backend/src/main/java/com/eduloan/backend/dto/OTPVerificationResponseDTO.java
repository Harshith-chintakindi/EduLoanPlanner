package com.eduloan.backend.dto;

public class OTPVerificationResponseDTO {

    private boolean success;
    private String message;
    private String token;

    public OTPVerificationResponseDTO(
            boolean success,
            String message,
            String token) {

        this.success = success;
        this.message = message;
        this.token = token;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public String getToken() {
        return token;
    }
}