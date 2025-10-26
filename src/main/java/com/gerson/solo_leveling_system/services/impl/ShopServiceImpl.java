package com.gerson.solo_leveling_system.services.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.gerson.solo_leveling_system.domain.Inventory;
import com.gerson.solo_leveling_system.domain.Shop;
import com.gerson.solo_leveling_system.domain.User;
import com.gerson.solo_leveling_system.domain.dto.ShopItemDto;
import com.gerson.solo_leveling_system.repositories.InventoryRepository;
import com.gerson.solo_leveling_system.repositories.ItemRepository;
import com.gerson.solo_leveling_system.repositories.ShopRepository;
import com.gerson.solo_leveling_system.repositories.UserRepository;
import com.gerson.solo_leveling_system.services.ShopService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ShopServiceImpl implements ShopService {

    private final ShopRepository shopRepository;
    private final UserRepository userRepository;
    private final InventoryRepository inventoryRepository;
    private final ItemRepository itemRepository;

    @Override
    public List<ShopItemDto> getShop() {
        return shopRepository.findAll().stream().map(shopRegistry -> new ShopItemDto(
                shopRegistry.getItem().getId(),
                shopRegistry.getItem().getName(),
                shopRegistry.getItem().getType(),
                shopRegistry.getItem().getDescription(),
                shopRegistry.getStock(),
                shopRegistry.getPrice(),
                shopRegistry.getItem().getAttackBonus(),
                shopRegistry.getItem().getDefenseBonus(),
                shopRegistry.getItem().getHpRestore(),
                shopRegistry.getItem().getMpRestore())).toList();
    }

    @Override
    @Transactional
    public void buy(Long userId, Long itemId, int quantity) {
        if (quantity <= 0)
            throw new IllegalArgumentException("quantity must be > 0");

        User user = userRepository.findById(userId).orElseThrow();
        Shop shopRegistry = shopRepository.findByItem(itemRepository.findById(itemId).orElseThrow())
                .orElseThrow(() -> new IllegalStateException("Item not found in shop"));

        if (shopRegistry.getStock() < quantity)
            throw new IllegalStateException("Insufficient stock");

        int cost = shopRegistry.getPrice() * quantity;
        if (user.getGold() < cost)
            throw new IllegalStateException("Not enough gold");

        // Update balances
        user.setGold(user.getGold() - cost);
        shopRegistry.setStock(shopRegistry.getStock() - quantity);

        // Upsert inventory line
        Inventory inventoryRegistry = inventoryRepository.findByUserAndItem(user, shopRegistry.getItem())
                .orElseGet(() -> {
                    Inventory newInventoryRegistry = new Inventory();
                    newInventoryRegistry.setUser(user);
                    newInventoryRegistry.setItem(shopRegistry.getItem());
                    newInventoryRegistry.setQuantity(0);
                    return newInventoryRegistry;
                });
        inventoryRegistry.setQuantity(inventoryRegistry.getQuantity() + quantity);

        inventoryRepository.save(inventoryRegistry);
        userRepository.save(user);
        shopRepository.save(shopRegistry);
    }

}