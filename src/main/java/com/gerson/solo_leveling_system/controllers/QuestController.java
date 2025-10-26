package com.gerson.solo_leveling_system.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gerson.solo_leveling_system.domain.dto.ProgressRequest;
import com.gerson.solo_leveling_system.domain.dto.QuestDto;
import com.gerson.solo_leveling_system.services.QuestService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/quests")
public class QuestController {

    private final QuestService questService;

    @GetMapping("/daily/users/{userId}")
    public ResponseEntity<List<QuestDto>> getDailyQuests(@PathVariable Long userId) {
        return ResponseEntity.ok(questService.getDailyQuests(userId));
    }

    @PostMapping("/daily/{questId}/users/{userId}/progress")
    public ResponseEntity<Void> progressDaily(
            @PathVariable Long questId,
            @PathVariable Long userId,
            @RequestBody ProgressRequest progressRequest) {
        questService.progressDaily(userId, questId, progressRequest.amount());
        return ResponseEntity.ok().build();
    }

}