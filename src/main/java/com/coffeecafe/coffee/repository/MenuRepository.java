package com.coffeecafe.coffee.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.coffeecafe.coffee.model.Menu;   // IMPORTANT

import java.util.List;

public interface MenuRepository extends JpaRepository<Menu, Long> {
    List<Menu> findByCategory(String category);
    List<Menu> findByNameContainingIgnoreCase(String name);
}
