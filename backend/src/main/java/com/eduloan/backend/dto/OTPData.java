package com.eduloan.backend.dto;

public class OTPData {

    private String otp;
    private long generatedTime;

    public OTPData(String otp, long generatedTime) {
        this.otp = otp;
        this.generatedTime = generatedTime;
    }

    public String getOtp() {
        return otp;
    }

    public long getGeneratedTime() {
        return generatedTime;
    }
}