package io.github.braullio.painelglpi.apis.glpi;

import lombok.Getter;
import lombok.ToString;

import java.time.LocalDateTime;

@Getter
@ToString
public class GlpiTicketDTO {

    private final String glpiTicketId;
    private final String titulo;
    private final String descricao;

    private final String status;
    private final String prioridade;
    private final String urgencia;
    private final String impacto;
    private final String tipo;

    private final String solicitante;
    private final String responsavel;
    private final String grupoResponsavel;

    private final LocalDateTime dataAbertura;
    private final LocalDateTime dataUltimaAtualizacao;
    private final LocalDateTime dataFechamento;

    public GlpiTicketDTO(
            String glpiTicketId,
            String titulo,
            String descricao,
            String status,
            String prioridade,
            String urgencia,
            String impacto,
            String tipo,
            String solicitante,
            String responsavel,
            String grupoResponsavel,
            LocalDateTime dataAbertura,
            LocalDateTime dataUltimaAtualizacao,
            LocalDateTime dataFechamento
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
    }
}
