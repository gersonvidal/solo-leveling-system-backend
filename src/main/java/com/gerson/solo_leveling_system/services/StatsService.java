package com.gerson.solo_leveling_system.services;

import com.gerson.solo_leveling_system.domain.dto.StatAllocationRequest;
import com.gerson.solo_leveling_system.domain.dto.StatusDto;

public interface StatsService {

    StatusDto getStatus(Long userId);

    void allocatePoints(Long userId, StatAllocationRequest request);

}