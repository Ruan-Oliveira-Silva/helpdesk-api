package com.ruanoliveira.helpdesk.api.repository;

import com.ruanoliveira.helpdesk.api.domain.Ticket;
import com.ruanoliveira.helpdesk.api.domain.TicketStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket, Long> {

    List<Ticket> findByClientId(Long clientId);

    List<Ticket> findByTechnicianId(Long technicianId);

    List<Ticket> findByStatus(TicketStatus status);
}