package io.github.braullio.painelglpi.ticket.web;

import io.github.braullio.painelglpi.enums.GlpiTicketPriority;
import io.github.braullio.painelglpi.enums.GlpiTicketStatus;

public record TicketRequest(GlpiTicketStatus status, GlpiTicketPriority priority) {

    static TicketRequest of(GlpiTicketStatus status, GlpiTicketPriority priority) {
        return new TicketRequest(status, priority);
    }
}