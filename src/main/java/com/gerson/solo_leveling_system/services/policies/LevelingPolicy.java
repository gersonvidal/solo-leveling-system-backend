package com.gerson.solo_leveling_system.services.policies;

public interface LevelingPolicy {
    
    int calculateXpNeededForLevel(int level);

    int getStatPointsPerLevel();

}