package com.gerson.solo_leveling_system.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.gerson.solo_leveling_system.domain.Item;
import com.gerson.solo_leveling_system.domain.Shop;

@Repository
public interface ShopRepository extends JpaRepository<Shop, Long> {

    Optional<Shop> findByItem(Item item);

}