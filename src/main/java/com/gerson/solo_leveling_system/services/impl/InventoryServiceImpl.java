package com.gerson.solo_leveling_system.services.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.gerson.solo_leveling_system.domain.Inventory;
import com.gerson.solo_leveling_system.domain.User;
import com.gerson.solo_leveling_system.domain.dto.InventoryItemDto;
import com.gerson.solo_leveling_system.repositories.InventoryRepository;
import com.gerson.solo_leveling_system.repositories.UserRepository;
import com.gerson.solo_leveling_system.services.InventoryService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class InventoryServiceImpl implements InventoryService {

    private final UserRepository userRepository;
    private final InventoryRepository inventoryRepository;

    @Override
    public List<InventoryItemDto> getInventory(Long userId) {
        User user = userRepository.findById(userId).orElseThrow();

        List<Inventory> inventoryRegistries = inventoryRepository.findByUser(user);
        return inventoryRegistries.stream().map(registry -> new InventoryItemDto(
                registry.getItem().getId(),
                registry.getItem().getName(),
                registry.getItem().getType(),
                registry.getItem().getDescription(),
                registry.getQuantity(),
                registry.getItem().getAttackBonus(),
                registry.getItem().getDefenseBonus(),
                registry.getItem().getHpRestore(),
                registry.getItem().getMpRestore())).toList();
    }

}