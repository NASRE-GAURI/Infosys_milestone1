package com.coffeecafe.coffee.repository;

import com.coffeecafe.coffee.entity.TableBooking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TableBookingRepository extends JpaRepository<TableBooking, Long> {
}

