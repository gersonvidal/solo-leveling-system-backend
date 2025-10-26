package com.gerson.solo_leveling_system.domain.dto;

public record StatusDto(
        String username,
        int level,
        int xp,
        int xpNeeded,
        int gold,
        int statPoints,
        int hpCurrent,
        int hpMax,
        int mpCurrent,
        int mpMax,
        int strength,
        int agility,
        int perception,
        int vitality,
        int intelligence) {
}