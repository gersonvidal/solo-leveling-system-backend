package com.gerson.solo_leveling_system.services;

import java.util.List;

import com.gerson.solo_leveling_system.domain.dto.QuestDto;

public interface QuestService {
    List<QuestDto> getDailyQuests(Long userId);

    void progressDaily(Long userId, Long questId, int amount);
}