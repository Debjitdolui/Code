package com.medisync.controller;

import com.medisync.dto.PharmacyRegisterRequest;
import com.medisync.entity.Pharmacy;
import com.medisync.service.PharmacyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/pharmacies")
@RequiredArgsConstructor
public class PharmacyController {

    private final PharmacyService pharmacyService;

    @PostMapping("/register")
    public ResponseEntity<Pharmacy> register(@Valid @RequestBody PharmacyRegisterRequest req) {
        return ResponseEntity.ok(pharmacyService.register(req));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pharmacy> getById(@PathVariable Long id) {
        return ResponseEntity.ok(pharmacyService.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pharmacy> update(@PathVariable Long id, @Valid @RequestBody PharmacyRegisterRequest req) {
        return ResponseEntity.ok(pharmacyService.update(id, req));
    }

    @GetMapping("/me/dashboard")
    public ResponseEntity<Map<String, Object>> getDashboard(@RequestHeader("X-User-Email") String email) {
        return ResponseEntity.ok(pharmacyService.getDashboard(email));
    }

    @GetMapping
    public ResponseEntity<List<Pharmacy>> listApproved() {
        return ResponseEntity.ok(pharmacyService.listApproved());
    }
}
