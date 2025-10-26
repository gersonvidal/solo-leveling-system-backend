package com.gerson.solo_leveling_system.domain.dto;

public record StatAllocationRequest(
        int strength,
        int agility,
        int perception,
        int vitality,
        int intelligence) {
}