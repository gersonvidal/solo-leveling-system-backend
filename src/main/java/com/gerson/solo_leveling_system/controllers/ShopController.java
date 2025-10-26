package com.gerson.solo_leveling_system.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gerson.solo_leveling_system.domain.dto.BuyRequest;
import com.gerson.solo_leveling_system.domain.dto.ShopItemDto;
import com.gerson.solo_leveling_system.services.ShopService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/shop")
public class ShopController {

    private final ShopService shopService;

    @GetMapping
    public ResponseEntity<List<ShopItemDto>> getShop() {
        return ResponseEntity.ok(shopService.getShop());
    }

    @PostMapping("/buy")
    public ResponseEntity<Void> buy(@RequestBody BuyRequest buyRequest) {
        shopService.buy(buyRequest.userId(), buyRequest.itemId(), buyRequest.quantity());
        return ResponseEntity.ok().build();
    }

}