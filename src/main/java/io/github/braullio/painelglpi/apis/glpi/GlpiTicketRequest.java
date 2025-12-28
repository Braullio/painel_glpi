package io.github.braullio.painelglpi.apis.glpi;

import io.github.braullio.painelglpi.enums.*;
import org.springframework.web.util.UriComponentsBuilder;

class GlpiTicketRequest {

    private final UriComponentsBuilder builder;
    private int criteriaIndex = 0;

    GlpiTicketRequest(String baseUrl) {
        this.builder = UriComponentsBuilder
                .fromHttpUrl(baseUrl)
                .path("/Ticket");
    }

    GlpiTicketRequest withStatus(GlpiTicketStatus value) {
        return withEquals(GlpiTicketCriteria.STATUS, value);
    }

    GlpiTicketRequest withPriority(GlpiTicketPriority value) {
        return withEquals(GlpiTicketCriteria.PRIORITY, value);
    }

    GlpiTicketRequest withUrgency(GlpiTicketUrgency value) {
        return withEquals(GlpiTicketCriteria.URGENCY, value);
    }

    GlpiTicketRequest withImpact(GlpiTicketImpact value) {
        return withEquals(GlpiTicketCriteria.IMPACT, value);
    }

    GlpiTicketRequest withType(GlpiTicketType value) {
        return withEquals(GlpiTicketCriteria.TYPE, value);
    }

    private GlpiTicketRequest withEquals(GlpiTicketCriteria criteria, GlpiCriteriaValue value) {
        builder.queryParam("criteria[" + criteriaIndex + "][field]", criteria.getCode())
                .queryParam("criteria[" + criteriaIndex + "][searchtype]", "equals")
                .queryParam("criteria[" + criteriaIndex + "][value]", value.value());

        criteriaIndex++;
        return this;
    }


    String build() {
        return builder.toUriString();
    }
}