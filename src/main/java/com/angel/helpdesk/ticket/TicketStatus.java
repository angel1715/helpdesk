package com.angel.helpdesk.ticket;

public enum TicketStatus {
    OPEN, IN_PROGRESS, RESOLVED, CLOSED;

    public boolean canChangeTo(TicketStatus next) { // ¿Se permite este cambio?
        return switch (this) { // Según el estado actual
            case OPEN -> next == IN_PROGRESS || next == CLOSED;
            case IN_PROGRESS -> next == OPEN || next == RESOLVED;
            case RESOLVED -> next == IN_PROGRESS || next == CLOSED;
            case CLOSED -> false;
            // Cerrado es definitivo
        };
    }
}
