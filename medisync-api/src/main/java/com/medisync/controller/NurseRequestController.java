package com.medisync.controller;

import com.medisync.dto.NurseRequestDto;
import com.medisync.service.NurseModuleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/nurse-requests")
@RequiredArgsConstructor
public class NurseRequestController {

    private final NurseModuleService nurseModuleService;

    @PostMapping
    public ResponseEntity<?> createRequest(@RequestHeader("X-User-Email") String email, @RequestBody NurseRequestDto dto) {
        return ResponseEntity.ok(nurseModuleService.createRequest(email, dto));
    }

    @GetMapping("/my")
    public ResponseEntity<?> getPatientRequests(@RequestHeader("X-User-Email") String email) {
        return ResponseEntity.ok(nurseModuleService.getPatientRequests(email));
    }

    @GetMapping("/nurse")
    public ResponseEntity<?> getNurseRequests(@RequestHeader("X-User-Email") String email) {
        return ResponseEntity.ok(nurseModuleService.getNurseRequests(email));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateRequestStatus(@PathVariable Long id, @RequestParam String status) {
        return ResponseEntity.ok(nurseModuleService.updateRequestStatus(id, status));
    }
}
