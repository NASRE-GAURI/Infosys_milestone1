package com.coffeecafe.coffee.controller;

import com.coffeecafe.coffee.entity.TableBooking;
import com.coffeecafe.coffee.service.TableBookingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "http://localhost:5173")
public class TableBookingController {

    private final TableBookingService service;

    public TableBookingController(TableBookingService service) {
        this.service = service;
    }

    // Customer books table
    @PostMapping
    public TableBooking bookTable(@RequestBody TableBooking booking) {
        return service.bookTable(booking);
    }

    // Cafe owner sees all bookings
    @GetMapping
    public List<TableBooking> getAllBookings() {
        return service.getAllBookings();
    }

    // Cafe owner updates booking status
    @PutMapping("/{id}")
    public TableBooking updateStatus(@PathVariable Long id,
                                     @RequestParam String status) {
        return service.updateStatus(id, status);
    }
}
