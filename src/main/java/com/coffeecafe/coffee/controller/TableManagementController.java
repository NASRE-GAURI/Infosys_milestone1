package com.coffeecafe.coffee.controller;

import com.coffeecafe.coffee.entity.CafeTable;
import com.coffeecafe.coffee.service.CafeTableService;
import com.coffeecafe.coffee.dto.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/tables")
@CrossOrigin(origins = "http://localhost:5173")
public class TableManagementController {

    @Autowired
    private CafeTableService cafeTableService;

    @PostMapping("/cafe/{cafeId}")
    public ResponseEntity<?> addTable(@PathVariable Long cafeId, @RequestBody CafeTable table) {
        try {
            CafeTable addedTable = cafeTableService.addTable(cafeId, table);
            if (addedTable != null) {
                return ResponseEntity.ok(addedTable);
            }
            return ResponseEntity.badRequest().body(new ApiResponse("Cafe not found"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse("Error adding table: " + e.getMessage()));
        }
    }

    @GetMapping("/{tableId}")
    public ResponseEntity<?> getTable(@PathVariable Long tableId) {
        Optional<CafeTable> table = cafeTableService.getTableById(tableId);
        if (table.isPresent()) {
            return ResponseEntity.ok(table.get());
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/cafe/{cafeId}/all")
    public ResponseEntity<?> getTablesByCafe(@PathVariable Long cafeId) {
        List<CafeTable> tables = cafeTableService.getTablesByCafe(cafeId);
        return ResponseEntity.ok(tables);
    }

    @GetMapping("/cafe/{cafeId}/available")
    public ResponseEntity<?> getAvailableTables(@PathVariable Long cafeId) {
        List<CafeTable> availableTables = cafeTableService.getAvailableTables(cafeId);
        return ResponseEntity.ok(availableTables);
    }

    @PutMapping("/{tableId}/status/{status}")
    public ResponseEntity<?> updateTableStatus(@PathVariable Long tableId, @PathVariable String status) {
        try {
            CafeTable updatedTable = cafeTableService.updateTableStatus(tableId, status);
            if (updatedTable != null) {
                return ResponseEntity.ok(updatedTable);
            }
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse("Error updating table status: " + e.getMessage()));
        }
    }

    @PutMapping("/{tableId}")
    public ResponseEntity<?> updateTable(@PathVariable Long tableId, @RequestBody CafeTable table) {
        try {
            CafeTable updatedTable = cafeTableService.updateTable(tableId, table);
            if (updatedTable != null) {
                return ResponseEntity.ok(updatedTable);
            }
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse("Error updating table: " + e.getMessage()));
        }
    }

    @DeleteMapping("/{tableId}")
    public ResponseEntity<?> removeTable(@PathVariable Long tableId) {
        try {
            cafeTableService.removeTable(tableId);
            return ResponseEntity.ok(new ApiResponse("Table removed successfully"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse("Error removing table: " + e.getMessage()));
        }
    }

    @GetMapping("/cafe/{cafeId}/available-count")
    public ResponseEntity<?> getAvailableTablesCount(@PathVariable Long cafeId) {
        int count = cafeTableService.getAvailableTablesCount(cafeId);
        return ResponseEntity.ok(new ApiResponse("Available tables: " + count));
    }
}
