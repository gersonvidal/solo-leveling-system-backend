package com.gerson.solo_leveling_system.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.gerson.solo_leveling_system.domain.Inventory;
import com.gerson.solo_leveling_system.domain.Item;
import com.gerson.solo_leveling_system.domain.User;

@Repository
public interface InventoryRepository extends JpaRepository<Inventory, Long> {

    List<Inventory> findByUser(User user);

    Optional<Inventory> findByUserAndItem(User user, Item item);

}