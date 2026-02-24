package com.coffeecafe.coffee.service;

import com.coffeecafe.coffee.entity.CustomerProfile;
import com.coffeecafe.coffee.entity.User;
import com.coffeecafe.coffee.repository.CustomerProfileRepository;
import com.coffeecafe.coffee.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class CustomerProfileService {

    @Autowired
    private CustomerProfileRepository customerProfileRepository;

    @Autowired
    private UserRepository userRepository;

    public CustomerProfile createProfile(Long userId) {
        Optional<User> user = userRepository.findById(userId);
        if (user.isPresent()) {
            CustomerProfile profile = new CustomerProfile();
            profile.setUser(user.get());
            profile.setMemberSince(LocalDate.now());
            return customerProfileRepository.save(profile);
        }
        return null;
    }

    public Optional<CustomerProfile> getProfileByUser(User user) {
        return customerProfileRepository.findByUser(user);
    }

    public Optional<CustomerProfile> getProfileByEmail(String email) {
        Optional<User> user = userRepository.findByEmail(email);
        if (user.isPresent()) {
            return customerProfileRepository.findByUser(user.get());
        }
        return Optional.empty();
    }

    public Optional<CustomerProfile> getProfileById(Long profileId) {
        return customerProfileRepository.findById(profileId);
    }

    public CustomerProfile updateProfile(Long profileId, CustomerProfile updatedProfile) {
        Optional<CustomerProfile> existingProfile = customerProfileRepository.findById(profileId);
        if (existingProfile.isPresent()) {
            CustomerProfile profile = existingProfile.get();
            profile.setBio(updatedProfile.getBio());
            profile.setProfileImageUrl(updatedProfile.getProfileImageUrl());
            profile.setPreferences(updatedProfile.getPreferences());
            profile.setIsActive(updatedProfile.getIsActive());
            return customerProfileRepository.save(profile);
        }
        return null;
    }

    public CustomerProfile addLoyaltyPoints(Long profileId, Integer points) {
        Optional<CustomerProfile> profile = customerProfileRepository.findById(profileId);
        if (profile.isPresent()) {
            CustomerProfile p = profile.get();
            p.setLoyaltyPoints(p.getLoyaltyPoints() + points);
            return customerProfileRepository.save(p);
        }
        return null;
    }

    public CustomerProfile addSpending(Long profileId, Double amount) {
        Optional<CustomerProfile> profile = customerProfileRepository.findById(profileId);
        if (profile.isPresent()) {
            CustomerProfile p = profile.get();
            p.setTotalSpent(p.getTotalSpent() + amount);
            return customerProfileRepository.save(p);
        }
        return null;
    }

    public List<CustomerProfile> getAllProfiles() {
        return customerProfileRepository.findAll();
    }

    public void deleteProfile(Long profileId) {
        customerProfileRepository.deleteById(profileId);
    }
}
