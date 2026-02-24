package com.coffeecafe.coffee.service;

import com.coffeecafe.coffee.entity.Staff;
import com.coffeecafe.coffee.entity.Cafe;
import com.coffeecafe.coffee.repository.StaffRepository;
import com.coffeecafe.coffee.repository.CafeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StaffService {

    @Autowired
    private StaffRepository staffRepository;

    @Autowired
    private CafeRepository cafeRepository;

    public Staff addStaff(Long cafeId, Staff staff) {
        Optional<Cafe> cafe = cafeRepository.findById(cafeId);
        if (cafe.isPresent()) {
            staff.setCafe(cafe.get());
            return staffRepository.save(staff);
        }
        return null;
    }

    public Optional<Staff> getStaffById(Long staffId) {
        return staffRepository.findById(staffId);
    }

    public List<Staff> getStaffByCafe(Long cafeId) {
        Optional<Cafe> cafe = cafeRepository.findById(cafeId);
        if (cafe.isPresent()) {
            return staffRepository.findByCafe(cafe.get());
        }
        return List.of();
    }

    public List<Staff> getStaffByRole(Long cafeId, String role) {
        Optional<Cafe> cafe = cafeRepository.findById(cafeId);
        if (cafe.isPresent()) {
            return staffRepository.findByCafeAndRole(cafe.get(), role);
        }
        return List.of();
    }

    public Staff updateStaff(Long staffId, Staff updatedStaff) {
        Optional<Staff> existingStaff = staffRepository.findById(staffId);
        if (existingStaff.isPresent()) {
            Staff staff = existingStaff.get();
            staff.setFirstName(updatedStaff.getFirstName());
            staff.setLastName(updatedStaff.getLastName());
            staff.setEmail(updatedStaff.getEmail());
            staff.setPhoneNumber(updatedStaff.getPhoneNumber());
            staff.setRole(updatedStaff.getRole());
            staff.setStatus(updatedStaff.getStatus());
            staff.setSalary(updatedStaff.getSalary());
            staff.setExperienceYears(updatedStaff.getExperienceYears());
            return staffRepository.save(staff);
        }
        return null;
    }

    public void removeStaff(Long staffId) {
        staffRepository.deleteById(staffId);
    }

    public int getStaffCountByCafe(Long cafeId) {
        Optional<Cafe> cafe = cafeRepository.findById(cafeId);
        if (cafe.isPresent()) {
            return staffRepository.countByCafe(cafe.get());
        }
        return 0;
    }
}
