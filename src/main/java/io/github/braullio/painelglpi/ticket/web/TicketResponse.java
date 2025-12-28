package io.github.braullio.painelglpi.ticket.web;

import io.github.braullio.painelglpi.enums.GlpiTicketPriority;
import io.github.braullio.painelglpi.enums.GlpiTicketStatus;
import io.github.braullio.painelglpi.ticket.Ticket;

import java.time.LocalDateTime;

public record TicketResponse(String ticketId, String titulo, GlpiTicketStatus status, GlpiTicketPriority prioridade,
                             String responsavel, LocalDateTime dataAbertura, String tempoAbertoEmMinutos) {

    public static TicketResponse of(Ticket ticket) {
        ticket.recalcularTempoAberto();
        return new TicketResponse(ticket.getGlpiTicketId(), ticket.getTitulo(), ticket.getStatus(),
                ticket.getPrioridade(), ticket.getResponsavel(), ticket.getDataAbertura(), ticket.getTempoAbertoEmMinutos());
    }
}
