package com.gerson.solo_leveling_system.services;

import com.gerson.solo_leveling_system.domain.User;

public interface ProgressionService {

    void grantXpAndLevelIfNeeded(User user, int gainedXp);

}