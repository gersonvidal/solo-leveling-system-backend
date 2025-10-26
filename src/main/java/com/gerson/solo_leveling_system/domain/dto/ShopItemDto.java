package com.gerson.solo_leveling_system.domain.dto;

public record ShopItemDto(
        Long itemId,
        String name,
        String type,
        String description,
        int stock,
        int price,
        int attackBonus,
        int defenseBonus,
        int hpRestore,
        int mpRestore) {
}