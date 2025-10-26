package com.gerson.solo_leveling_system.domain.dto;

public record QuestDto(
        Long questId,
        String name,
        String type,
        int goal,
        int rewardGold,
        int rewardXp,
        int progress,
        boolean completed) {
}