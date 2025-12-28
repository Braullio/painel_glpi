package io.github.braullio.painelglpi.ticket;

import io.github.braullio.painelglpi.enums.GlpiTicketPriority;
import io.github.braullio.painelglpi.enums.GlpiTicketStatus;
import org.springframework.data.jpa.domain.Specification;

import java.util.Objects;

public final class TicketSpecification {

    private Specification<Ticket> spec;

    private TicketSpecification() {
        this.spec = Specification.where(null);
    }

    public static TicketSpecification builder() {
        return new TicketSpecification();
    }

    public TicketSpecification withTicketId(String ticketId) {
        Objects.requireNonNull(ticketId, "ticketId não pode ser null");

        spec = spec.and((root, query, cb) ->
                cb.equal(root.get("glpiTicketId"), ticketId));

        return this;
    }

    public TicketSpecification withStatus(GlpiTicketStatus status) {
        Objects.requireNonNull(status, "status não pode ser null");

        spec = spec.and((root, query, cb) ->
                cb.equal(root.get("status"), status));

        return this;
    }

    public TicketSpecification withPriority(GlpiTicketPriority priority) {
        Objects.requireNonNull(priority, "priority não pode ser null");

        spec = spec.and((root, query, cb) ->
                cb.equal(root.get("prioridade"), priority));

        return this;
    }

    public Specification<Ticket> build() {
        return spec;
    }
}
