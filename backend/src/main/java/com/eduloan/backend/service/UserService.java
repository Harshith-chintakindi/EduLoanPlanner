package com.eduloan.backend.service;

import com.eduloan.backend.dto.*;
import com.eduloan.backend.entity.User;
import com.eduloan.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.eduloan.backend.dto.OTPData;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private EmailService emailService;
    @Autowired
    private JwtService jwtService;
    @Autowired
    private PasswordEncoder passwordEncoder;

    private final Map<String, OTPData> otpStorage =
            new HashMap<>();

    public String registerUser(
            UserRegistrationDTO request) {

        if (userRepository.existsByEmail(
                request.getEmail())) {

            return "Email already registered";
        }

        User user = new User();

        user.setFullName(
                request.getFullName());

        user.setEmail(
                request.getEmail());

        user.setPassword(
                passwordEncoder.encode(
                        request.getPassword()));
        user.setRole("USER");

        userRepository.save(user);

        return "User registered successfully";
    }

    public LoginResponseDTO loginUser(
            LoginRequestDTO request) {

        User user = userRepository
                .findByEmail(request.getEmail())
                .orElse(null);

        if (user == null) {

            return new LoginResponseDTO(
                    false,
                    "User not found",
                    null
            );
        }

        if (!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword())) {

            return new LoginResponseDTO(
                    false,
                    "Invalid password",
                    null
            );
        }

        String otp = String.valueOf(
                100000 + new Random().nextInt(900000)
        );

        System.out.println("================================");
        System.out.println("OTP GENERATED SUCCESSFULLY");
        System.out.println("Email : " + request.getEmail());
        System.out.println("OTP   : " + otp);
        System.out.println("================================");

        otpStorage.put(
                request.getEmail(),
                new OTPData(
                        otp,
                        System.currentTimeMillis()
                )
        );

        // Email temporarily disabled
         emailService.sendOtpEmail(
                 request.getEmail(),
                 otp
         );

        return new LoginResponseDTO(
                true,
                "Login successful. OTP generated.",
                request.getEmail()
        );
    }
    public OTPVerificationResponseDTO verifyOtp(
            OTPVerificationDTO request) {

        OTPData otpData = otpStorage.get(
                request.getEmail());

        if (otpData == null) {

            return new OTPVerificationResponseDTO(
                    false,
                    "OTP not found",
                    null
            );
        }

        long currentTime = System.currentTimeMillis();

        if (currentTime - otpData.getGeneratedTime()
                > 5 * 60 * 1000) {

            otpStorage.remove(request.getEmail());

            return new OTPVerificationResponseDTO(
                    false,
                    "OTP expired",
                    null
            );
        }

        if (!otpData.getOtp().equals(
                request.getOtp())) {

            return new OTPVerificationResponseDTO(
                    false,
                    "Invalid OTP",
                    null
            );
        }

        User user = userRepository
                .findByEmail(request.getEmail())
                .orElse(null);

        String token = jwtService.generateToken(
                user.getEmail(),
                user.getRole()
        );
        otpStorage.remove(request.getEmail());

        return new OTPVerificationResponseDTO(
                true,
                "OTP verified successfully",
                token
        );
    }
}