package com.coffeecafe.coffee.service;

import com.coffeecafe.coffee.entity.TableBooking;
import com.coffeecafe.coffee.repository.TableBookingRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TableBookingService {

    private final TableBookingRepository repository;

    public TableBookingService(TableBookingRepository repository) {
        this.repository = repository;
    }

    public TableBooking bookTable(TableBooking booking) {
        booking.setStatus("PENDING");
        return repository.save(booking);
    }

    public List<TableBooking> getAllBookings() {
        return repository.findAll();
    }

    public TableBooking updateStatus(Long id, String status) {
        TableBooking booking = repository.findById(id).orElseThrow();
        booking.setStatus(status);
        return repository.save(booking);
    }
}
