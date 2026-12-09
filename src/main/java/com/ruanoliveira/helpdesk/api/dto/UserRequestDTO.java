package com.ruanoliveira.helpdesk.api.dto;

import com.ruanoliveira.helpdesk.api.domain.Profile;

public record UserRequestDTO(
        String name,
        String email,
        String password,
        Profile profile
) {
}