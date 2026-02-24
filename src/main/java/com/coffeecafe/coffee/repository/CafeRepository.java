package com.coffeecafe.coffee.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.coffeecafe.coffee.entity.Cafe;
import com.coffeecafe.coffee.entity.User;

@Repository
public interface CafeRepository extends JpaRepository<Cafe, Long> {
    Optional<Cafe> findByOwner(User owner);
    Optional<Cafe> findByCafeName(String cafeName);
    Optional<Cafe> findByEmail(String email);
}
