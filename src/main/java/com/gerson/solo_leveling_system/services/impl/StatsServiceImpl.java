package com.gerson.solo_leveling_system.services.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.gerson.solo_leveling_system.domain.Stats;
import com.gerson.solo_leveling_system.domain.User;
import com.gerson.solo_leveling_system.domain.dto.StatAllocationRequest;
import com.gerson.solo_leveling_system.domain.dto.StatusDto;
import com.gerson.solo_leveling_system.repositories.StatsRepository;
import com.gerson.solo_leveling_system.repositories.UserRepository;
import com.gerson.solo_leveling_system.services.StatsService;
import com.gerson.solo_leveling_system.services.policies.LevelingPolicy;
import com.gerson.solo_leveling_system.services.policies.StatRulePolicy;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StatsServiceImpl implements StatsService {

    private final UserRepository userRepository;
    private final StatsRepository statsRepository;
    private final LevelingPolicy levelingPolicy;
    private final StatRulePolicy statRulePolicy;

    @Override
    public StatusDto getStatus(Long userId) {
        User user = userRepository.findById(userId).orElseThrow();
        Stats stats = statsRepository.findByUser(user).orElseThrow();

        return new StatusDto(
                user.getUsername(), user.getLevel(), user.getXp(),
                levelingPolicy.calculateXpNeededForLevel(user.getLevel()),
                user.getGold(), user.getStatPoints(),
                stats.getHpCurrent(), stats.getHpMax(),
                stats.getMpCurrent(), stats.getMpMax(),
                stats.getStrength(),
                stats.getAgility(),
                stats.getPerception(),
                stats.getVitality(),
                stats.getIntelligence());
    }

    @Override
    @Transactional
    public void allocatePoints(Long userId, StatAllocationRequest request) {
        User user = userRepository.findById(userId).orElseThrow();
        Stats stats = statsRepository.findByUser(user).orElseThrow();

        int addedStrengthPoints = Math.max(0, request.strength());
        int addedAgilityPoints = Math.max(0, request.agility());
        int addedPerceptionPoints = Math.max(0, request.perception());
        int addedVitalityPoints = Math.max(0, request.vitality());
        int addedIntelligencePoints = Math.max(0, request.intelligence());

        int totalPointsAllocated = addedStrengthPoints + addedAgilityPoints + addedPerceptionPoints
                + addedVitalityPoints + addedIntelligencePoints;
        if (totalPointsAllocated > user.getStatPoints()) {
            throw new IllegalStateException("Not enough stat points");
        }

        // Apply stats
        stats.setStrength(stats.getStrength() + addedStrengthPoints);
        stats.setAgility(stats.getAgility() + addedAgilityPoints);
        stats.setPerception(stats.getPerception() + addedPerceptionPoints);
        stats.setVitality(stats.getVitality() + addedVitalityPoints);
        stats.setIntelligence(stats.getIntelligence() + addedIntelligencePoints);

        // Vitality points added -> increases max hp
        if (addedVitalityPoints > 0) {
            int hpToAdd = addedVitalityPoints * statRulePolicy.getHpPerVitalityPoint();
            stats.setHpMax(stats.getHpMax() + hpToAdd);
        }

        user.setStatPoints(user.getStatPoints() - totalPointsAllocated);

        statsRepository.save(stats);
        userRepository.save(user);
    }

}