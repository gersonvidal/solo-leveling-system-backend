package com.gerson.solo_leveling_system.services.policies;

import org.springframework.stereotype.Component;

@Component
public class DefaultLevelingPolicy implements LevelingPolicy {

    @Override
    public int calculateXpNeededForLevel(int level) {
        // Each level requires more experience than the previous one: starts at 100 XP
        // and adds 50 XP per additional level.
        // Example: Level 1 -> 100 XP, Level 2 -> 150 XP, Level 3 -> 200 XP, etc.
        // User needs 100 XP to get out of level 1 and go on to the next level (2)
        return 100 + (level - 1) * 50;
    }

    @Override
    public int getStatPointsPerLevel() {
        return 5;
    }

}