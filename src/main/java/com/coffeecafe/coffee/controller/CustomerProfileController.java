package com.coffeecafe.coffee.controller;

import com.coffeecafe.coffee.entity.CustomerProfile;
import com.coffeecafe.coffee.service.CustomerProfileService;
import com.coffeecafe.coffee.dto.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/customer-profile")
@CrossOrigin(origins = "http://localhost:5173")
public class CustomerProfileController {

    @Autowired
    private CustomerProfileService customerProfileService;

    @PostMapping("/create/{userId}")
    public ResponseEntity<?> createProfile(@PathVariable Long userId) {
        try {
            CustomerProfile profile = customerProfileService.createProfile(userId);
            if (profile != null) {
                return ResponseEntity.ok(profile);
            }
            return ResponseEntity.badRequest().body(new ApiResponse("User not found"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse("Error creating profile: " + e.getMessage()));
        }
    }

    @GetMapping("/{profileId}")
    public ResponseEntity<?> getProfile(@PathVariable Long profileId) {
        Optional<CustomerProfile> profile = customerProfileService.getProfileById(profileId);
        if (profile.isPresent()) {
            return ResponseEntity.ok(profile.get());
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/user/{email}")
    public ResponseEntity<?> getProfileByEmail(@PathVariable String email) {
        Optional<CustomerProfile> profile = customerProfileService.getProfileByEmail(email);
        if (profile.isPresent()) {
            return ResponseEntity.ok(profile.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/{profileId}")
    public ResponseEntity<?> updateProfile(@PathVariable Long profileId, @RequestBody CustomerProfile profile) {
        try {
            CustomerProfile updatedProfile = customerProfileService.updateProfile(profileId, profile);
            if (updatedProfile != null) {
                return ResponseEntity.ok(updatedProfile);
            }
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse("Error updating profile: " + e.getMessage()));
        }
    }

    @PostMapping("/{profileId}/loyalty-points/{points}")
    public ResponseEntity<?> addLoyaltyPoints(@PathVariable Long profileId, @PathVariable Integer points) {
        try {
            CustomerProfile profile = customerProfileService.addLoyaltyPoints(profileId, points);
            return ResponseEntity.ok(profile);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse("Error adding loyalty points: " + e.getMessage()));
        }
    }

    @PostMapping("/{profileId}/spending/{amount}")
    public ResponseEntity<?> addSpending(@PathVariable Long profileId, @PathVariable Double amount) {
        try {
            CustomerProfile profile = customerProfileService.addSpending(profileId, amount);
            return ResponseEntity.ok(profile);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse("Error updating spending: " + e.getMessage()));
        }
    }

    @GetMapping
    public ResponseEntity<?> getAllProfiles() {
        List<CustomerProfile> profiles = customerProfileService.getAllProfiles();
        return ResponseEntity.ok(profiles);
    }

    @DeleteMapping("/{profileId}")
    public ResponseEntity<?> deleteProfile(@PathVariable Long profileId) {
        try {
            customerProfileService.deleteProfile(profileId);
            return ResponseEntity.ok(new ApiResponse("Profile deleted successfully"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse("Error deleting profile: " + e.getMessage()));
        }
    }
}
