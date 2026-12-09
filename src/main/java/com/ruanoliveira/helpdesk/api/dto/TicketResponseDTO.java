package com.ruanoliveira.helpdesk.api.dto;

import com.ruanoliveira.helpdesk.api.domain.Ticket;
import com.ruanoliveira.helpdesk.api.domain.TicketPriority;
import com.ruanoliveira.helpdesk.api.domain.TicketStatus;

import java.time.LocalDateTime;

public record TicketResponseDTO(
        Long id,
        String title,
        String description,
        TicketStatus status,
        TicketPriority priority,
        LocalDateTime createdAt,
        LocalDateTime closedAt,
        Long clientId,
        String clientName,
        Long technicianId,
        String technicianName
) {
    public TicketResponseDTO(Ticket ticket) {
        this(
                ticket.getId(),
                ticket.getTitle(),
                ticket.getDescription(),
                ticket.getStatus(),
                ticket.getPriority(),
                ticket.getCreatedAt(),
                ticket.getClosedAt(),
                ticket.getClient().getId(),
                ticket.getClient().getName(),
                ticket.getTechnician() != null ? ticket.getTechnician().getId() : null,
                ticket.getTechnician() != null ? ticket.getTechnician().getName() : null
        );
    }
}