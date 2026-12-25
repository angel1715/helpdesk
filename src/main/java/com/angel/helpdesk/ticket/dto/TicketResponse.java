package com.angel.helpdesk.ticket.dto;

import com.angel.helpdesk.ticket.Priority;
import com.angel.helpdesk.ticket.Ticket;
import com.angel.helpdesk.ticket.TicketStatus;

import java.time.Instant;

public record TicketResponse(
        Long id, String title, String description,
        TicketStatus status, Priority priority, Instant createdAt
) {

    public static TicketResponse from(Ticket t) {   // Convierte entidad en respuesta
        return new TicketResponse(t.getId(), t.getTitle(), t.getDescription(),
                t.getStatus(), t.getPriority(), t.getCreatedAt());
    }
}
