package io.github.braullio.painelglpi.exceptions;

public class GlpiTicketNotFoundException extends RuntimeException {

    public GlpiTicketNotFoundException(String ticketId) {
        super("GlpiTicket não encontrado para o ticketId: " + ticketId);
    }
}
