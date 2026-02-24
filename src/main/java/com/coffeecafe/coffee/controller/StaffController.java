package com.coffeecafe.coffee.controller;

import com.coffeecafe.coffee.entity.Staff;
import com.coffeecafe.coffee.service.StaffService;
import com.coffeecafe.coffee.dto.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/staff")
@CrossOrigin(origins = "http://localhost:5173")
public class StaffController {

    @Autowired
    private StaffService staffService;

    @PostMapping("/cafe/{cafeId}")
    public ResponseEntity<?> addStaff(@PathVariable Long cafeId, @RequestBody Staff staff) {
        try {
            Staff addedStaff = staffService.addStaff(cafeId, staff);
            if (addedStaff != null) {
                return ResponseEntity.ok(addedStaff);
            }
            return ResponseEntity.badRequest().body(new ApiResponse("Cafe not found"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse("Error adding staff: " + e.getMessage()));
        }
    }

    @GetMapping("/{staffId}")
    public ResponseEntity<?> getStaff(@PathVariable Long staffId) {
        Optional<Staff> staff = staffService.getStaffById(staffId);
        if (staff.isPresent()) {
            return ResponseEntity.ok(staff.get());
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/cafe/{cafeId}")
    public ResponseEntity<?> getStaffByCafe(@PathVariable Long cafeId) {
        List<Staff> staffMembers = staffService.getStaffByCafe(cafeId);
        return ResponseEntity.ok(staffMembers);
    }

    @GetMapping("/cafe/{cafeId}/role/{role}")
    public ResponseEntity<?> getStaffByRole(@PathVariable Long cafeId, @PathVariable String role) {
        List<Staff> staffMembers = staffService.getStaffByRole(cafeId, role);
        return ResponseEntity.ok(staffMembers);
    }

    @PutMapping("/{staffId}")
    public ResponseEntity<?> updateStaff(@PathVariable Long staffId, @RequestBody Staff staff) {
        try {
            Staff updatedStaff = staffService.updateStaff(staffId, staff);
            if (updatedStaff != null) {
                return ResponseEntity.ok(updatedStaff);
            }
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse("Error updating staff: " + e.getMessage()));
        }
    }

    @DeleteMapping("/{staffId}")
    public ResponseEntity<?> removeStaff(@PathVariable Long staffId) {
        try {
            staffService.removeStaff(staffId);
            return ResponseEntity.ok(new ApiResponse("Staff member removed successfully"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse("Error removing staff: " + e.getMessage()));
        }
    }

    @GetMapping("/cafe/{cafeId}/count")
    public ResponseEntity<?> getStaffCount(@PathVariable Long cafeId) {
        int count = staffService.getStaffCountByCafe(cafeId);
        return ResponseEntity.ok(new ApiResponse("Total staff: " + count));
    }
}
