package com.coffeecafe.coffee.repository;

import com.coffeecafe.coffee.entity.Staff;
import com.coffeecafe.coffee.entity.Cafe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StaffRepository extends JpaRepository<Staff, Long> {
    List<Staff> findByCafe(Cafe cafe);
    List<Staff> findByCafeAndRole(Cafe cafe, String role);
    Optional<Staff> findByEmail(String email);
    int countByCafe(Cafe cafe);
}
