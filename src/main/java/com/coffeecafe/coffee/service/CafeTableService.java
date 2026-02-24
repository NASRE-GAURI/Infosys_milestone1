package com.coffeecafe.coffee.service;

import com.coffeecafe.coffee.entity.CafeTable;
import com.coffeecafe.coffee.entity.Cafe;
import com.coffeecafe.coffee.repository.CafeTableRepository;
import com.coffeecafe.coffee.repository.CafeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CafeTableService {

    @Autowired
    private CafeTableRepository cafeTableRepository;

    @Autowired
    private CafeRepository cafeRepository;

    public CafeTable addTable(Long cafeId, CafeTable table) {
        Optional<Cafe> cafe = cafeRepository.findById(cafeId);
        if (cafe.isPresent()) {
            table.setCafe(cafe.get());
            return cafeTableRepository.save(table);
        }
        return null;
    }

    public Optional<CafeTable> getTableById(Long tableId) {
        return cafeTableRepository.findById(tableId);
    }

    public List<CafeTable> getTablesByCafe(Long cafeId) {
        Optional<Cafe> cafe = cafeRepository.findById(cafeId);
        if (cafe.isPresent()) {
            return cafeTableRepository.findByCafe(cafe.get());
        }
        return List.of();
    }

    public List<CafeTable> getAvailableTables(Long cafeId) {
        Optional<Cafe> cafe = cafeRepository.findById(cafeId);
        if (cafe.isPresent()) {
            return cafeTableRepository.findByCafeAndStatus(cafe.get(), "AVAILABLE");
        }
        return List.of();
    }

    public CafeTable updateTableStatus(Long tableId, String status) {
        Optional<CafeTable> table = cafeTableRepository.findById(tableId);
        if (table.isPresent()) {
            CafeTable t = table.get();
            t.setStatus(status);
            return cafeTableRepository.save(t);
        }
        return null;
    }

    public CafeTable updateTable(Long tableId, CafeTable updatedTable) {
        Optional<CafeTable> existingTable = cafeTableRepository.findById(tableId);
        if (existingTable.isPresent()) {
            CafeTable table = existingTable.get();
            table.setTableNumber(updatedTable.getTableNumber());
            table.setCapacity(updatedTable.getCapacity());
            table.setLocation(updatedTable.getLocation());
            table.setStatus(updatedTable.getStatus());
            return cafeTableRepository.save(table);
        }
        return null;
    }

    public void removeTable(Long tableId) {
        cafeTableRepository.deleteById(tableId);
    }

    public int getAvailableTablesCount(Long cafeId) {
        Optional<Cafe> cafe = cafeRepository.findById(cafeId);
        if (cafe.isPresent()) {
            return cafeTableRepository.countByCafeAndStatus(cafe.get(), "AVAILABLE");
        }
        return 0;
    }
}
