package com.coffeecafe.coffee.controller;

import com.coffeecafe.coffee.entity.Cafe;
import com.coffeecafe.coffee.service.CafeService;
import com.coffeecafe.coffee.dto.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/cafes")
@CrossOrigin(origins = "http://localhost:5173")
public class CafeController {

    @Autowired
    private CafeService cafeService;

    @PostMapping
    public ResponseEntity<?> createCafe(@RequestBody Cafe cafe) {
        try {
            Cafe createdCafe = cafeService.createCafe(cafe);
            return ResponseEntity.ok(createdCafe);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse("Error creating cafe: " + e.getMessage()));
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCafe(@PathVariable Long id) {
        Optional<Cafe> cafe = cafeService.getCafeById(id);
        if (cafe.isPresent()) {
            return ResponseEntity.ok(cafe.get());
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/owner/{ownerEmail}")
    public ResponseEntity<?> getCafeByOwnerEmail(@PathVariable String ownerEmail) {
        Optional<Cafe> cafe = cafeService.getCafeByOwnerEmail(ownerEmail);
        if (cafe.isPresent()) {
            return ResponseEntity.ok(cafe.get());
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<?> getAllCafes() {
        List<Cafe> cafes = cafeService.getAllCafes();
        return ResponseEntity.ok(cafes);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateCafe(@PathVariable Long id, @RequestBody Cafe cafe) {
        try {
            Cafe updatedCafe = cafeService.updateCafe(id, cafe);
            if (updatedCafe != null) {
                return ResponseEntity.ok(updatedCafe);
            }
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse("Error updating cafe: " + e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCafe(@PathVariable Long id) {
        try {
            cafeService.deleteCafe(id);
            return ResponseEntity.ok(new ApiResponse("Cafe deleted successfully"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse("Error deleting cafe: " + e.getMessage()));
        }
    }
}
