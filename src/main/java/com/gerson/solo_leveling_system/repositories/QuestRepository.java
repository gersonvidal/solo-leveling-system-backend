package com.gerson.solo_leveling_system.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.gerson.solo_leveling_system.domain.Quest;

@Repository
public interface QuestRepository extends JpaRepository<Quest, Long> {

    List<Quest> findByType(String type); // "daily" o "main"

}