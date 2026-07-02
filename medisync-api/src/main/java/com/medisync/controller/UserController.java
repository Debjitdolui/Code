package com.medisync.controller;

import com.medisync.dto.UpdateProfileRequest;
import com.medisync.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/me")
    public ResponseEntity<?> getProfile(@RequestHeader("X-User-Email") String email) {
        return ResponseEntity.ok(userService.getProfile(email));
    }

    @PutMapping("/profile")
    public ResponseEntity<?> updateProfile(@RequestHeader("X-User-Email") String email, @Valid @RequestBody UpdateProfileRequest req) {
        return ResponseEntity.ok(userService.updateProfile(email, req));
    }

    @PostMapping("/deactivate")
    public ResponseEntity<?> deactivate(@RequestHeader("X-User-Email") String email) {
        userService.deactivate(email);
        return ResponseEntity.ok(Map.of("message", "Account deactivated"));
    }

    @PostMapping("/reactivate")
    public ResponseEntity<?> reactivate(@RequestBody Map<String, String> body) {
        userService.reactivate(body.get("email"), body.get("password"));
        return ResponseEntity.ok(Map.of("message", "Account reactivated"));
    }
}
