package com.gerson.solo_leveling_system.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.gerson.solo_leveling_system.domain.Item;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {
}