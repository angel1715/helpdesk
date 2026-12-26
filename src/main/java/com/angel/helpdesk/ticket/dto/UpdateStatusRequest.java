package com.angel.helpdesk.ticket.dto;

import com.angel.helpdesk.ticket.TicketStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateStatusRequest(
        @NotNull
        TicketStatus status // Nuevo estado
) {}