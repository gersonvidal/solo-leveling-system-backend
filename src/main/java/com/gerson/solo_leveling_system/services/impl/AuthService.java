package com.gerson.solo_leveling_system.services.impl;

import org.springframework.stereotype.Service;

import com.gerson.solo_leveling_system.domain.User;
import com.gerson.solo_leveling_system.domain.dto.LoginRequest;
import com.gerson.solo_leveling_system.domain.dto.LoginResponse;
import com.gerson.solo_leveling_system.repositories.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;

    public LoginResponse login(LoginRequest request) {
        User existingUser = userRepository.findByUsername(request.username())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        return new LoginResponse(existingUser.getId(), existingUser.getUsername());
    }

}