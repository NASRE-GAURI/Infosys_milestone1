package com.coffeecafe.coffee.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import com.coffeecafe.coffee.repository.MenuRepository;
import com.coffeecafe.coffee.model.Menu;

@Service
public class MenuService {

    @Autowired
    private MenuRepository menuRepository;

    public List<Menu> getAllMenu() {
        return menuRepository.findAll();
    }

    public List<Menu> getMenuByCategory(String category) {
        return menuRepository.findByCategory(category);
    }

    public Menu addMenu(Menu menu) {
        return menuRepository.save(menu);
    }

    public Optional<Menu> getMenuById(Long id) {
        return menuRepository.findById(id);
    }

    public Menu updateMenu(Long id, Menu menuDetails) {
        Optional<Menu> menu = menuRepository.findById(id);
        if (menu.isPresent()) {
            Menu menuItem = menu.get();
            menuItem.setName(menuDetails.getName());
            menuItem.setDescription(menuDetails.getDescription());
            menuItem.setPrice(menuDetails.getPrice());
            menuItem.setCategory(menuDetails.getCategory());
            menuItem.setImageUrl(menuDetails.getImageUrl());
            return menuRepository.save(menuItem);
        }
        return null;
    }

    public void deleteMenu(Long id) {
        menuRepository.deleteById(id);
    }

    public List<Menu> searchMenu(String name) {
        return menuRepository.findByNameContainingIgnoreCase(name);
    }
}

