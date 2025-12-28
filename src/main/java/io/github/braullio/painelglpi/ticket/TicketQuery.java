package io.github.braullio.painelglpi.ticket;

import io.github.braullio.painelglpi.ticket.web.TicketResponse;
import io.github.braullio.painelglpi.exceptions.GlpiTicketNotFoundException;
import io.github.braullio.painelglpi.ticket.web.TicketRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TicketQuery {

    private final TicketRepository repository;

    public TicketResponse getByTicketId(String ticketId) {
        Specification<Ticket> spec = TicketSpecification.builder().withTicketId(ticketId).build();

        return repository.findOne(spec)
                .map(TicketResponse::of)
                .orElseThrow(() -> new GlpiTicketNotFoundException(ticketId));

    }

    public Page<TicketResponse> findAll(TicketRequest request, Pageable pageable) {
        TicketSpecification specBuilder = TicketSpecification.builder();

        if (request.status() != null) {
            specBuilder.withStatus(request.status());
        }

        if (request.priority() != null) {
            specBuilder.withPriority(request.priority());
        }

        return repository.findAll(specBuilder.build(), pageable)
                .map(TicketResponse::of);
    }
}