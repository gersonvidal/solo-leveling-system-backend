package com.gerson.solo_leveling_system.services.impl;

import org.springframework.stereotype.Service;

import com.gerson.solo_leveling_system.domain.User;
import com.gerson.solo_leveling_system.services.ProgressionService;
import com.gerson.solo_leveling_system.services.policies.LevelingPolicy;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProgressionServiceImpl implements ProgressionService {

    private final LevelingPolicy levelingPolicy;

    @Override
    public void grantXpAndLevelIfNeeded(User user, int gainedXp) {
        user.setXp(user.getXp() + gainedXp);

        boolean leveled;
        do {
            int needed = levelingPolicy.calculateXpNeededForLevel(user.getLevel());
            leveled = user.getXp() >= needed;
            if (leveled) {
                user.setXp(user.getXp() - needed);
                user.setLevel(user.getLevel() + 1);
                user.setStatPoints(user.getStatPoints() + levelingPolicy.getStatPointsPerLevel());
            }
        } while (leveled);

    }

}