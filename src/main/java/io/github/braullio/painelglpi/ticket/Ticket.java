package io.github.braullio.painelglpi.ticket;

import io.github.braullio.painelglpi.core.persistence.BaseEntity;
import io.github.braullio.painelglpi.enums.*;
import jakarta.persistence.*;
import lombok.*;

import java.time.Duration;
import java.time.LocalDateTime;

@Entity
@Getter
@EqualsAndHashCode(onlyExplicitlyIncluded = true, callSuper = false)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(
        name = "ticket",
        indexes = {
                @Index(name = "idx_ticket_glpi_ticket_id", columnList = "glpiTicketId", unique = true),
                @Index(name = "idx_ticket_status", columnList = "status"),
                @Index(name = "idx_ticket_prioridade", columnList = "prioridade"),
                @Index(name = "idx_ticket_responsavel", columnList = "responsavel"),
                @Index(name = "idx_ticket_data_abertura", columnList = "dataAbertura")
        }
)
public class Ticket extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    @Column(nullable = false, updatable = false)
    private String glpiTicketId;

    @Column(nullable = false)
    private String titulo;

    @Column(length = 4000)
    private String descricao;

    @Setter
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private GlpiTicketStatus status;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private GlpiTicketPriority prioridade;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private GlpiTicketUrgency urgencia;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private GlpiTicketImpact impacto;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private GlpiTicketType tipo;

    private String solicitante;

    @Setter
    private String responsavel;

    @Setter
    private String grupoResponsavel;

    @Column(nullable = false)
    private LocalDateTime dataAbertura;

    @Setter
    private LocalDateTime dataUltimaAtualizacao;

    @Setter
    private LocalDateTime dataFechamento;

    private String tempoAbertoEmMinutos;

    @Setter
    @Column(nullable = false)
    private LocalDateTime dataUltimaSincronizacao;

    @Builder
    private Ticket(
            String glpiTicketId,
            String titulo,
            String descricao,
            GlpiTicketStatus status,
            GlpiTicketPriority prioridade,
            GlpiTicketUrgency urgencia,
            GlpiTicketImpact impacto,
            GlpiTicketType tipo,
            String solicitante,
            String responsavel,
            String grupoResponsavel,
            LocalDateTime dataAbertura,
            LocalDateTime dataUltimaAtualizacao,
            LocalDateTime dataFechamento,
            String tempoAbertoEmMinutos,
            LocalDateTime dataUltimaSincronizacao
    ) {
        this.glpiTicketId = glpiTicketId;
        this.titulo = titulo;
        this.descricao = descricao;
        this.status = status;
        this.prioridade = prioridade;
        this.urgencia = urgencia;
        this.impacto = impacto;
        this.tipo = tipo;
        this.solicitante = solicitante;
        this.responsavel = responsavel;
        this.grupoResponsavel = grupoResponsavel;
        this.dataAbertura = dataAbertura;
        this.dataUltimaAtualizacao = dataUltimaAtualizacao;
        this.dataFechamento = dataFechamento;
        this.tempoAbertoEmMinutos = tempoAbertoEmMinutos;
        this.dataUltimaSincronizacao = dataUltimaSincronizacao;
    }

    public void recalcularTempoAberto() {
        tempoAbertoEmMinutos = formatarDuracaoEmDiasHorasMinutos(calcularDuracao());
    }

    private Duration calcularDuracao() {
        if (dataAbertura == null) {
            return Duration.ZERO;
        }
        LocalDateTime fim = dataFechamento != null ? dataFechamento : LocalDateTime.now();
        return Duration.between(dataAbertura, fim);
    }

    private String formatarDuracaoEmDiasHorasMinutos(Duration duration) {
        long totalMinutos = Math.max(duration.toMinutes(), 0);

        long dias = totalMinutos / 1440;
        long horas = (totalMinutos % 1440) / 60;
        long minutos = totalMinutos % 60;

        StringBuilder sb = new StringBuilder();

        if (dias > 0) sb.append(dias).append(dias > 1 ? " dias " : " dia ");
        if (horas > 0) sb.append(horas).append(horas > 1 ? " horas " : " hora ");
        if (minutos > 0 || sb.length() == 0) sb.append(minutos).append(" min");

        return sb.toString().trim();
    }


}
