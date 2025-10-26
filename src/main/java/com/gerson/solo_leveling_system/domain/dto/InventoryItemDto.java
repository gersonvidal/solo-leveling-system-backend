package com.gerson.solo_leveling_system.domain.dto;

public record InventoryItemDto(
        Long itemId,
        String name,
        String type,
        String description,
        int quantity,
        int attackBonus,
        int defenseBonus,
        int hpRestore,
        int mpRestore) {
}