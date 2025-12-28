package io.github.braullio.painelglpi.ticket;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Validator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
@RequiredArgsConstructor
public class TicketCommand {

    private final TicketRepository repository;
    private final Validator validator;

    public Ticket create(Ticket ticket) {
        validate(ticket);
        return repository.findByGlpiTicketId(ticket.getGlpiTicketId()).orElseGet(() -> repository.save(ticket));
    }

    private void validate(Ticket ticket) {
        Set<ConstraintViolation<Ticket>> violations = validator.validate(ticket);
        if (!violations.isEmpty()) {
            throw new ConstraintViolationException(violations);
        }
    }
}