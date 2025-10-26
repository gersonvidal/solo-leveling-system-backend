package com.gerson.solo_leveling_system.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gerson.solo_leveling_system.domain.dto.InventoryItemDto;
import com.gerson.solo_leveling_system.services.InventoryService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    @GetMapping("/users/{userId}")
    public ResponseEntity<List<InventoryItemDto>> getInventory(@PathVariable Long userId) {
        return ResponseEntity.ok(inventoryService.getInventory(userId));
    }
}