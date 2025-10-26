package com.gerson.solo_leveling_system.domain.dto;

public record BuyRequest(
        Long userId,
        Long itemId,
        Integer quantity) {
}