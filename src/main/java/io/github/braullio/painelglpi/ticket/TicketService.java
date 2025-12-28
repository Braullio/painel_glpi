package io.github.braullio.painelglpi.ticket;

import io.github.braullio.painelglpi.apis.glpi.GlpiTicketDTO;
import io.github.braullio.painelglpi.apis.glpi.GlpiTicketMapper;
import io.github.braullio.painelglpi.enums.GlpiTicketStatus;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Optional;

import static java.lang.Integer.parseInt;

@Slf4j
@Service
@RequiredArgsConstructor
public class TicketService {

    private final TicketRepository repository;

    @Transactional
    public void sincronizar(GlpiTicketDTO dto) {

        Optional<Ticket> optional = repository.findByGlpiTicketId(dto.getGlpiTicketId());

        if (optional.isEmpty()) {
            criar(dto);
            return;
        }

        Ticket ticket = optional.get();

        if (ticket.getStatus() == GlpiTicketStatus.CLOSED) {
            log.debug("[GLPI][SYNC] Ticket {} ignorado (já fechado)", dto.getGlpiTicketId());
            return;
        }

        atualizarSeNecessario(ticket, dto);
    }

    private void criar(GlpiTicketDTO dto) {

        Ticket ticket = GlpiTicketMapper.toEntity(dto);
        repository.save(ticket);

        log.info("[GLPI][SYNC] Ticket {} criado", dto.getGlpiTicketId());
    }

    private void atualizarSeNecessario(Ticket ticket, GlpiTicketDTO dto) {
        boolean alterado = false;

        if (!Objects.equals(ticket.getStatus(), GlpiTicketStatus.of(parseInt(dto.getStatus())))) {
            ticket.setStatus(GlpiTicketStatus.of(parseInt(dto.getStatus())));
            alterado = true;
        }

        if (!Objects.equals(ticket.getResponsavel(), dto.getResponsavel())) {
            ticket.setResponsavel(dto.getResponsavel());
            alterado = true;
        }

        if (!Objects.equals(ticket.getGrupoResponsavel(), dto.getGrupoResponsavel())) {
            ticket.setGrupoResponsavel(dto.getGrupoResponsavel());
            alterado = true;
        }

        if (!Objects.equals(ticket.getDataUltimaAtualizacao(), dto.getDataUltimaAtualizacao())) {
            ticket.setDataUltimaAtualizacao(dto.getDataUltimaAtualizacao());
            alterado = true;
        }

        if (!Objects.equals(ticket.getDataFechamento(), dto.getDataFechamento())) {
            ticket.setDataFechamento(dto.getDataFechamento());
            alterado = true;
        }

        if (alterado) {
            ticket.setDataUltimaSincronizacao(LocalDateTime.now());
            ticket.recalcularTempoAberto();
            repository.save(ticket);
            log.info("[GLPI][SYNC] Ticket {} atualizado", ticket.getGlpiTicketId());
        } else {
            ticket.setDataUltimaSincronizacao(LocalDateTime.now());
        }
    }
}
