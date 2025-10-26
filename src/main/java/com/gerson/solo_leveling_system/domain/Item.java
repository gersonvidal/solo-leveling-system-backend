package com.gerson.solo_leveling_system.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "items")
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(length = 50)
    private String type; // 'weapon' | 'armor' | 'potion' | 'object'

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "attack_bonus")
    private int attackBonus = 0;

    @Column(name = "defense_bonus")
    private int defenseBonus = 0;

    @Column(name = "hp_restore")
    private int hpRestore = 0;

    @Column(name = "mp_restore")
    private int mpRestore = 0;
}