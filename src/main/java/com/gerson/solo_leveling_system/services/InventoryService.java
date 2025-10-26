package com.gerson.solo_leveling_system.services;

import java.util.List;

import com.gerson.solo_leveling_system.domain.dto.InventoryItemDto;

public interface InventoryService {
    List<InventoryItemDto> getInventory(Long userId);
}