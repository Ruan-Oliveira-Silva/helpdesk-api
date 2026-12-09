package com.ruanoliveira.helpdesk.api.dto;

import com.ruanoliveira.helpdesk.api.domain.TicketPriority;

public record TicketRequestDTO(
        String title,
        String description,
        TicketPriority priority,
        Long clientId,
        Long technicianId
) {
}