package com.coffeecafe.coffee.service;

import com.coffeecafe.coffee.entity.Cafe;
import com.coffeecafe.coffee.entity.User;
import com.coffeecafe.coffee.repository.CafeRepository;
import com.coffeecafe.coffee.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CafeService {

    @Autowired
    private CafeRepository cafeRepository;

    @Autowired
    private UserRepository userRepository;

    public Cafe createCafe(Cafe cafe) {
        return cafeRepository.save(cafe);
    }

    public Optional<Cafe> getCafeById(Long cafeId) {
        return cafeRepository.findById(cafeId);
    }

    public Optional<Cafe> getCafeByOwner(User owner) {
        return cafeRepository.findByOwner(owner);
    }

    public Optional<Cafe> getCafeByOwnerEmail(String ownerEmail) {
        Optional<User> user = userRepository.findByEmail(ownerEmail);
        if (user.isPresent()) {
            return cafeRepository.findByOwner(user.get());
        }
        return Optional.empty();
    }

    public List<Cafe> getAllCafes() {
        return cafeRepository.findAll();
    }

    public Cafe updateCafe(Long cafeId, Cafe updatedCafe) {
        Optional<Cafe> existingCafe = cafeRepository.findById(cafeId);
        if (existingCafe.isPresent()) {
            Cafe cafe = existingCafe.get();
            cafe.setCafeName(updatedCafe.getCafeName());
            cafe.setDescription(updatedCafe.getDescription());
            cafe.setEmail(updatedCafe.getEmail());
            cafe.setPhoneNumber(updatedCafe.getPhoneNumber());
            cafe.setStreet(updatedCafe.getStreet());
            cafe.setPlotNo(updatedCafe.getPlotNo());
            cafe.setCity(updatedCafe.getCity());
            cafe.setPincode(updatedCafe.getPincode());
            cafe.setLogoUrl(updatedCafe.getLogoUrl());
            cafe.setStatus(updatedCafe.getStatus());
            return cafeRepository.save(cafe);
        }
        return null;
    }

    public void deleteCafe(Long cafeId) {
        cafeRepository.deleteById(cafeId);
    }

    public Optional<Cafe> getCafeByCafeName(String cafeName) {
        return cafeRepository.findByCafeName(cafeName);
    }

    public Optional<Cafe> getCafeByEmail(String email) {
        return cafeRepository.findByEmail(email);
    }
}
