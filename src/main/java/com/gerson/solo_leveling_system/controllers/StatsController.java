package com.gerson.solo_leveling_system.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gerson.solo_leveling_system.domain.dto.StatAllocationRequest;
import com.gerson.solo_leveling_system.domain.dto.StatusDto;
import com.gerson.solo_leveling_system.services.StatsService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/stats")
public class StatsController {

    private final StatsService statsService;

    @GetMapping("/users/{userId}")
    public ResponseEntity<StatusDto> getStatus(@PathVariable Long userId) {
        return ResponseEntity.ok(statsService.getStatus(userId));
    }

    @PostMapping("/users/{userId}/allocate")
    public ResponseEntity<Void> allocate(
            @PathVariable Long userId,
            @RequestBody StatAllocationRequest statAllocationRequest) {
        statsService.allocatePoints(userId, statAllocationRequest);
        return ResponseEntity.ok().build();
    }

}