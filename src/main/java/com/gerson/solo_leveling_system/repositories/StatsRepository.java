package com.gerson.solo_leveling_system.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.gerson.solo_leveling_system.domain.Stats;
import com.gerson.solo_leveling_system.domain.User;

@Repository
public interface StatsRepository extends JpaRepository<Stats, Long> {

    Optional<Stats> findByUser(User user);

}