package com.medisync.service;

import com.medisync.dto.*;
import com.medisync.entity.PasswordReset;
import com.medisync.entity.User;
import com.medisync.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepo;
    private final PharmacyRepository pharmacyRepo;
    private final NurseRepository nurseRepo;
    private final PasswordResetRepository resetRepo;
    private final PasswordEncoder encoder;

    public AuthResponse register(RegisterRequest req) {
        if (userRepo.existsByEmail(req.getEmail()))
            throw new RuntimeException("Email already registered");
        if (userRepo.existsByUsername(req.getUsername()))
            throw new RuntimeException("Username already taken");

        User user = new User();
        user.setUsername(req.getUsername());
        user.setEmail(req.getEmail());
        user.setPasswordHash(encoder.encode(req.getPassword()));
        user.setPhone(req.getPhone());
        user.setRole("customer");
        user.setStatus("active");
        user.setIsActive(true);
        userRepo.save(user);

        return new AuthResponse("registered", "customer");
    }

    public AuthResponse login(LoginRequest req) {
        // Check users table
        var user = userRepo.findByEmail(req.getEmail());
        if (user.isPresent()) {
            if (!encoder.matches(req.getPassword(), user.get().getPasswordHash()))
                throw new RuntimeException("Invalid credentials");
            if (!user.get().getIsActive())
                throw new RuntimeException("Account is deactivated");
            return new AuthResponse("login-success", user.get().getRole());
        }

        // Check pharmacies table
        var pharmacy = pharmacyRepo.findByEmail(req.getEmail());
        if (pharmacy.isPresent()) {
            if (!encoder.matches(req.getPassword(), pharmacy.get().getPasswordHash()))
                throw new RuntimeException("Invalid credentials");
            return new AuthResponse("login-success", "pharmacy");
        }

        // Check nurses table
        var nurse = nurseRepo.findByEmail(req.getEmail());
        if (nurse.isPresent()) {
            if (!encoder.matches(req.getPassword(), nurse.get().getPasswordHash()))
                throw new RuntimeException("Invalid credentials");
            return new AuthResponse("login-success", "nurse");
        }

        throw new RuntimeException("Invalid credentials");
    }

    public String forgotPassword(ForgotPasswordRequest req) {
        User user = userRepo.findByEmail(req.getEmail())
                .orElseThrow(() -> new RuntimeException("Email not found"));

        String otp = String.format("%06d", new Random().nextInt(999999));
        PasswordReset reset = new PasswordReset();
        reset.setUser(user);
        reset.setOtpCode(otp);
        reset.setExpiresAt(LocalDateTime.now().plusMinutes(10));
        reset.setIsUsed(false);
        resetRepo.save(reset);

        return "OTP sent to " + req.getEmail() + " (OTP: " + otp + ")";
    }

    public String resetPassword(ResetPasswordRequest req) {
        User user = userRepo.findByEmail(req.getEmail())
                .orElseThrow(() -> new RuntimeException("Email not found"));

        PasswordReset reset = resetRepo.findTopByUserUserIdAndIsUsedFalseOrderByCreatedAtDesc(user.getUserId())
                .orElseThrow(() -> new RuntimeException("No OTP request found"));

        if (reset.getExpiresAt().isBefore(LocalDateTime.now()))
            throw new RuntimeException("OTP expired");
        if (!reset.getOtpCode().equals(req.getOtp()))
            throw new RuntimeException("Invalid OTP");

        reset.setIsUsed(true);
        resetRepo.save(reset);

        user.setPasswordHash(encoder.encode(req.getNewPassword()));
        userRepo.save(user);
        return "Password reset successful";
    }
}
