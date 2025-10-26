package com.gerson.solo_leveling_system.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.gerson.solo_leveling_system.domain.Quest;
import com.gerson.solo_leveling_system.domain.User;
import com.gerson.solo_leveling_system.domain.UserQuest;

@Repository
public interface UserQuestRepository extends JpaRepository<UserQuest, Long> {

    List<UserQuest> findByUser(User user);

    Optional<UserQuest> findByUserAndQuest(User user, Quest quest);

}