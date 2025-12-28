package io.github.braullio.painelglpi.ticket;

import io.github.braullio.painelglpi.enums.GlpiTicketStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;
import java.util.Optional;

interface TicketRepository extends JpaRepository<Ticket, Long>, JpaSpecificationExecutor<Ticket> {
    Optional<Ticket> findByGlpiTicketId(String glpiTicketId);
    boolean existsByGlpiTicketId(String glpiTicketId);
    List<Ticket> findByStatusNot(GlpiTicketStatus status);
    List<Ticket> findByStatusIn(List<GlpiTicketStatus> status);
}
