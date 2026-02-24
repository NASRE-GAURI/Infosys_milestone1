package com.coffeecafe.coffee.repository;

import com.coffeecafe.coffee.entity.CustomerProfile;
import com.coffeecafe.coffee.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerProfileRepository extends JpaRepository<CustomerProfile, Long> {
    Optional<CustomerProfile> findByUser(User user);
}
