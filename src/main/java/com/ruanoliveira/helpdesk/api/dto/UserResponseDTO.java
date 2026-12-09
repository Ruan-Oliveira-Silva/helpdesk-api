package com.ruanoliveira.helpdesk.api.dto;

import com.ruanoliveira.helpdesk.api.domain.Profile;
import com.ruanoliveira.helpdesk.api.domain.User;

public record UserResponseDTO(
        Long id,
        String name,
        String email,
        Profile profile
) {
    public UserResponseDTO(User user) {
        this(user.getId(), user.getName(), user.getEmail(), user.getProfile());
    }
}