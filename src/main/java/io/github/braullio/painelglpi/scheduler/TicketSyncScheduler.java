package io.github.braullio.painelglpi.scheduler;

import io.github.braullio.painelglpi.apis.glpi.GlpiTicketDispatcher;
import io.github.braullio.painelglpi.apis.glpi.GlpiTicketDTO;
import io.github.braullio.painelglpi.apis.glpi.GlpiTicketMapper;
import io.github.braullio.painelglpi.ticket.TicketService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Slf4j
@Component
@RequiredArgsConstructor
public class TicketSyncScheduler {

    private final GlpiTicketDispatcher dispatcher;
    private final TicketService syncService;

    /**
     * Sincroniza os tickets abertos do GLPI com a base local.
     *
     * Premissas:
     * - GLPI é a fonte da verdade
     * - Base local é projeção/cache
     * - Tickets já fechados localmente não são atualizados
     */
    @Scheduled(fixedDelayString = "${glpi.sync.delay:300000}")
    public void sincronizarTicketsAbertos() {

        log.info("[GLPI][SYNC] Iniciando sincronização de tickets abertos");

        List<Map<String, Object>> tickets;

        try {
            tickets = dispatcher.buscarChamadosAbertos();
        } catch (Exception ex) {
            log.error("[GLPI][SYNC] Erro ao consultar GLPI", ex);
            return;
        }

        if (tickets.isEmpty()) {
            log.info("[GLPI][SYNC] Nenhum ticket aberto encontrado");
            return;
        }

        log.info("[GLPI][SYNC] {} tickets retornados do GLPI", tickets.size());

        for (Map<String, Object> raw : tickets) {
            try {
                GlpiTicketDTO dto = GlpiTicketMapper.fromMap(raw);
                syncService.sincronizar(dto);
            } catch (Exception ex) {
                log.error("[GLPI][SYNC] Erro ao processar ticket {}", raw.get("id"), ex);
            }
        }

        log.info("[GLPI][SYNC] Sincronização finalizada");
    }
}