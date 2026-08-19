package com.eduloan.backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendOtpEmail(String toEmail, String otp) {

        try {

            System.out.println("====================================");
            System.out.println("EMAIL SERVICE STARTED");
            System.out.println("To Email : " + toEmail);
            System.out.println("OTP      : " + otp);

            SimpleMailMessage message = new SimpleMailMessage();

            message.setFrom("harshithchintakindi444@gmail.com");
            message.setTo(toEmail);
            message.setSubject("EduLoan OTP Verification");
            message.setText("Your OTP is: " + otp);

            System.out.println("Before mailSender.send()");

            mailSender.send(message);

            System.out.println("After mailSender.send()");
            System.out.println("EMAIL SENT SUCCESSFULLY");
            System.out.println("====================================");

        } catch (Exception e) {

            System.out.println("====================================");
            System.out.println("EMAIL ERROR OCCURRED");
            System.out.println("Message : " + e.getMessage());
            e.printStackTrace();
            System.out.println("====================================");

        }
    }
}