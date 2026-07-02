package com.medisync.controller;

import com.medisync.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    @PutMapping("/pharmacies/{id}/approve")
    public ResponseEntity<?> approvePharmacy(@RequestHeader("X-User-Email") String email, @PathVariable Long id, @RequestParam String status) {
        return ResponseEntity.ok(adminService.approvePharmacy(id, status, email));
    }

    @PutMapping("/nurses/{id}/approve")
    public ResponseEntity<?> approveNurse(@RequestHeader("X-User-Email") String email, @PathVariable Long id, @RequestParam String status) {
        return ResponseEntity.ok(adminService.approveNurse(id, status, email));
    }

    @GetMapping("/users")
    public ResponseEntity<?> getAllUsers() {
        return ResponseEntity.ok(adminService.getAllUsers());
    }

    @PutMapping("/users/{id}/block")
    public ResponseEntity<?> blockUser(@RequestHeader("X-User-Email") String email, @PathVariable Long id) {
        return ResponseEntity.ok(adminService.blockUser(id, email));
    }

    @PutMapping("/users/{id}/unblock")
    public ResponseEntity<?> unblockUser(@RequestHeader("X-User-Email") String email, @PathVariable Long id) {
        return ResponseEntity.ok(adminService.unblockUser(id, email));
    }

    @GetMapping("/dashboard")
    public ResponseEntity<?> getDashboard() {
        return ResponseEntity.ok(adminService.getDashboard());
    }

    @GetMapping("/logs")
    public ResponseEntity<?> getLogs() {
        return ResponseEntity.ok(adminService.getLogs());
    }

    @GetMapping("/reports")
    public ResponseEntity<?> getReports() {
        return ResponseEntity.ok(adminService.getReports());
    }
}
