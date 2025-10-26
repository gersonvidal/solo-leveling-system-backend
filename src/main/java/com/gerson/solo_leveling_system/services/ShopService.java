package com.gerson.solo_leveling_system.services;

import java.util.List;

import com.gerson.solo_leveling_system.domain.dto.ShopItemDto;

public interface ShopService {

    List<ShopItemDto> getShop();

    void buy(Long userId, Long itemId, int quantity);

}