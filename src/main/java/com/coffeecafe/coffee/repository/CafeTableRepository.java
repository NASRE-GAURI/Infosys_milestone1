package com.coffeecafe.coffee.repository;

import com.coffeecafe.coffee.entity.CafeTable;
import com.coffeecafe.coffee.entity.Cafe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CafeTableRepository extends JpaRepository<CafeTable, Long> {
    List<CafeTable> findByCafe(Cafe cafe);
    Optional<CafeTable> findByCafeAndTableNumber(Cafe cafe, String tableNumber);
    List<CafeTable> findByCafeAndStatus(Cafe cafe, String status);
    int countByCafeAndStatus(Cafe cafe, String status);
}
