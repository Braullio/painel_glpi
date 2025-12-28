package io.github.braullio.painelglpi.apis.glpi;

import io.github.braullio.painelglpi.ticket.Ticket;
import io.github.braullio.painelglpi.enums.*;
import lombok.experimental.UtilityClass;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

@UtilityClass
public class GlpiTicketMapper {

    private static final DateTimeFormatter GLPI_DATE_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static GlpiTicketDTO fromMap(Map<String, Object> source) {

        return new GlpiTicketDTO(
                asString(source.get("id")),
                asString(source.get("name")),
                asString(source.get("content")),

                asString(source.get("status")),
                asString(source.get("priority")),
                asString(source.get("urgency")),
                asString(source.get("impact")),
                asString(source.get("type")),

                asString(source.get("users_id_recipient")),
                asString(source.get("users_id_assign")),
                asString(source.get("groups_id_assign")),

                asDate(source.get("date")),
                asDate(source.get("date_mod")),
                asDate(source.get("closedate"))
        );
    }

    public static Ticket toEntity(GlpiTicketDTO dto) {

        Ticket ticket = Ticket.builder()
                .glpiTicketId(dto.getGlpiTicketId())
                .titulo(dto.getTitulo())
                .descricao(dto.getDescricao())

                .status(GlpiTicketStatus.of(Integer.parseInt(dto.getStatus())))
                .prioridade(GlpiTicketPriority.of(Integer.parseInt(dto.getPrioridade())))
                .urgencia(GlpiTicketUrgency.of(Integer.parseInt(dto.getUrgencia())))
                .impacto(GlpiTicketImpact.of(Integer.parseInt(dto.getImpacto())))
                .tipo(GlpiTicketType.of(Integer.parseInt(dto.getTipo())))

                .solicitante(dto.getSolicitante())
                .responsavel(dto.getResponsavel())
                .grupoResponsavel(dto.getGrupoResponsavel())

                .dataAbertura(dto.getDataAbertura())
                .dataUltimaAtualizacao(dto.getDataUltimaAtualizacao())
                .dataFechamento(dto.getDataFechamento())

                .dataUltimaSincronizacao(LocalDateTime.now())
                .build();

        ticket.recalcularTempoAberto();
        return ticket;
    }

    private static String asString(Object value) {
        return value != null ? value.toString() : null;
    }

    private static LocalDateTime asDate(Object value) {
        if (value == null) return null;
        return LocalDateTime.parse(value.toString(), GLPI_DATE_FORMAT);
    }
}
