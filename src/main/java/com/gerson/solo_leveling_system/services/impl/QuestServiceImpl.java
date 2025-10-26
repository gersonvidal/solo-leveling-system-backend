package com.gerson.solo_leveling_system.services.impl;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.gerson.solo_leveling_system.domain.Quest;
import com.gerson.solo_leveling_system.domain.User;
import com.gerson.solo_leveling_system.domain.UserQuest;
import com.gerson.solo_leveling_system.domain.dto.QuestDto;
import com.gerson.solo_leveling_system.repositories.QuestRepository;
import com.gerson.solo_leveling_system.repositories.UserQuestRepository;
import com.gerson.solo_leveling_system.repositories.UserRepository;
import com.gerson.solo_leveling_system.services.ProgressionService;
import com.gerson.solo_leveling_system.services.QuestService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class QuestServiceImpl implements QuestService {

    private final QuestRepository questRepository;
    private final UserQuestRepository userQuestRepository;
    private final UserRepository userRepository;
    private final ProgressionService progressionService;

    private void ensureDailyReset(UserQuest userQuestRegistry) {
        if (userQuestRegistry.getLastResetDate().isBefore(LocalDate.now())) {
            userQuestRegistry.setProgress(0);
            userQuestRegistry.setCompleted(false);
            userQuestRegistry.setLastResetDate(LocalDate.now());
        }
    }

    @Override
    @Transactional
    public List<QuestDto> getDailyQuests(Long userId) {
        User user = userRepository.findById(userId).orElseThrow();

        // Initialize dailies if missing
        List<Quest> dailyQuests = questRepository.findByType("daily");
        for (Quest dailyQuest : dailyQuests) {
            UserQuest userQuestRegistry = userQuestRepository.findByUserAndQuest(user, dailyQuest).orElse(null);
            if (userQuestRegistry == null) {
                userQuestRegistry = new UserQuest();
                userQuestRegistry.setUser(user);
                userQuestRegistry.setQuest(dailyQuest);
                userQuestRegistry.setProgress(0);
                userQuestRegistry.setCompleted(false);
                userQuestRegistry.setLastResetDate(LocalDate.now());
                userQuestRepository.save(userQuestRegistry);
            } else {
                ensureDailyReset(userQuestRegistry);
            }
        }

        return userQuestRepository.findByUser(user).stream()
                .filter(userQuestRegistry -> "daily".equalsIgnoreCase(userQuestRegistry.getQuest().getType()))
                .map(userQuestRegistry -> new QuestDto(
                        userQuestRegistry.getQuest().getId(),
                        userQuestRegistry.getQuest().getName(),
                        userQuestRegistry.getQuest().getType(),
                        userQuestRegistry.getQuest().getGoal(),
                        userQuestRegistry.getQuest().getRewardGold(),
                        userQuestRegistry.getQuest().getRewardXp(),
                        userQuestRegistry.getProgress(),
                        userQuestRegistry.isCompleted()))
                .toList();
    }

    @Override
    @Transactional
    public void progressDaily(Long userId, Long questId, int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("amount must be > 0");
        }

        User user = userRepository.findById(userId).orElseThrow();
        Quest quest = questRepository.findById(questId).orElseThrow();
        if (!"daily".equalsIgnoreCase(quest.getType())) {
            throw new IllegalStateException("Not a daily quest");
        }

        UserQuest userQuestRegistry = userQuestRepository.findByUserAndQuest(user, quest)
                .orElseThrow(() -> new IllegalStateException("Quest not initialized for user"));

        ensureDailyReset(userQuestRegistry);

        int newProgress = userQuestRegistry.getProgress() + amount;
        userQuestRegistry.setProgress(newProgress);

        if (!userQuestRegistry.isCompleted() && newProgress >= quest.getGoal()) {
            userQuestRegistry.setCompleted(true);

            // Recompensas al completar por primera vez en el día
            user.setGold(user.getGold() + quest.getRewardGold());
            progressionService.grantXpAndLevelIfNeeded(user, quest.getRewardXp());
            userRepository.save(user);
        }

        userQuestRepository.save(userQuestRegistry);
    }

}