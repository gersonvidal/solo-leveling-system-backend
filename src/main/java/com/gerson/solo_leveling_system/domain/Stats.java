package com.gerson.solo_leveling_system.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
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
@Table(name = "stats")
public class Stats {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Column(name = "hp_current")
    private int hpCurrent = 100;

    @Column(name = "hp_max")
    private int hpMax = 100;

    @Column(name = "mp_current")
    private int mpCurrent = 10;

    @Column(name = "mp_max")
    private int mpMax = 10;

    private int strength = 5;
    private int agility = 5;
    private int perception = 5;
    private int vitality = 5;
    private int intelligence = 5;
}