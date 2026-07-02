package com.medisync.controller;

import com.medisync.dto.AddressRequest;
import com.medisync.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/addresses")
@RequiredArgsConstructor
public class AddressController {

    private final UserService userService;

    @GetMapping
    public ResponseEntity<?> list(@RequestHeader("X-User-Email") String email) {
        return ResponseEntity.ok(userService.getAddresses(email));
    }

    @PostMapping
    public ResponseEntity<?> add(@RequestHeader("X-User-Email") String email, @Valid @RequestBody AddressRequest req) {
        return ResponseEntity.ok(userService.addAddress(email, req));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@RequestHeader("X-User-Email") String email, @PathVariable Long id, @Valid @RequestBody AddressRequest req) {
        return ResponseEntity.ok(userService.updateAddress(email, id, req));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@RequestHeader("X-User-Email") String email, @PathVariable Long id) {
        userService.deleteAddress(email, id);
        return ResponseEntity.noContent().build();
    }
}
