package com.coffeecafe.coffee.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;
import com.coffeecafe.coffee.service.MenuService;
import com.coffeecafe.coffee.model.Menu;
import com.coffeecafe.coffee.dto.ApiResponse;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/menu")
public class MenuController {

    @Autowired
    private MenuService menuService;

    // Get all menu items
    @GetMapping
    public ResponseEntity<?> getAllMenu() {
        try {
            List<Menu> menus = menuService.getAllMenu();
            return ResponseEntity.ok(menus);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse("Error fetching menu: " + e.getMessage()));
        }
    }

    // Get menu by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getMenuById(@PathVariable Long id) {
        Optional<Menu> menu = menuService.getMenuById(id);
        if (menu.isPresent()) {
            return ResponseEntity.ok(menu.get());
        }
        return ResponseEntity.notFound().build();
    }

    // Get menu by category
    @GetMapping("/category/{category}")
    public ResponseEntity<?> getByCategory(@PathVariable String category) {
        try {
            List<Menu> menus = menuService.getMenuByCategory(category);
            return ResponseEntity.ok(menus);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse("Error fetching menu by category: " + e.getMessage()));
        }
    }

    // Add new menu item
    @PostMapping
    public ResponseEntity<?> addMenu(@RequestBody Menu menu) {
        try {
            Menu createdMenu = menuService.addMenu(menu);
            return ResponseEntity.ok(createdMenu);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse("Error adding menu item: " + e.getMessage()));
        }
    }

    // Update menu item
    @PutMapping("/{id}")
    public ResponseEntity<?> updateMenu(@PathVariable Long id, @RequestBody Menu menu) {
        try {
            Menu updatedMenu = menuService.updateMenu(id, menu);
            if (updatedMenu != null) {
                return ResponseEntity.ok(updatedMenu);
            }
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse("Error updating menu item: " + e.getMessage()));
        }
    }

    // Delete menu item
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteMenu(@PathVariable Long id) {
        try {
            menuService.deleteMenu(id);
            return ResponseEntity.ok(new ApiResponse("Menu item deleted successfully"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse("Error deleting menu item: " + e.getMessage()));
        }
    }

    // Search menu items
    @GetMapping("/search/{name}")
    public ResponseEntity<?> searchMenu(@PathVariable String name) {
        try {
            List<Menu> menus = menuService.searchMenu(name);
            return ResponseEntity.ok(menus);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse("Error searching menu: " + e.getMessage()));
        }
    }
}

