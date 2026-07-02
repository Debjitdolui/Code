package com.medisync.controller;

import com.medisync.dto.NurseRegisterRequest;
import com.medisync.service.NurseModuleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/nurses")
@RequiredArgsConstructor
public class NurseController {

    private final NurseModuleService nurseModuleService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody NurseRegisterRequest req) {
        return ResponseEntity.ok(nurseModuleService.register(req));
    }

    @PutMapping("/availability")
    public ResponseEntity<?> updateAvailability(@RequestHeader("X-User-Email") String email, @RequestParam String status) {
        return ResponseEntity.ok(nurseModuleService.updateAvailability(email, status));
    }

    @GetMapping("/available")
    public ResponseEntity<?> getAvailableNurses() {
        return ResponseEntity.ok(nurseModuleService.getAvailableNurses());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getNurseById(@PathVariable Long id) {
        return ResponseEntity.ok(nurseModuleService.getNurseById(id));
    }

    @GetMapping("/services")
    public ResponseEntity<?> getServices() {
        return ResponseEntity.ok(nurseModuleService.getServices());
    }
}
