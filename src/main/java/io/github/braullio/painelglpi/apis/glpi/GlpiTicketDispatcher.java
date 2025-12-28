package io.github.braullio.painelglpi.apis.glpi;

import io.github.braullio.painelglpi.enums.GlpiTicketStatus;
import io.github.braullio.painelglpi.exceptions.GlpiIntegrationException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class GlpiTicketDispatcher {

    private final GlpiClient client;
    private final GlpiProperties properties;

    public List<Map<String, Object>> buscarChamadosAbertos() {

        String url = new GlpiTicketRequest(properties.getBaseUrl())
                .withStatus(GlpiTicketStatus.OPEN)
                .build();

        Map<String, Object> response = client.get(url);

        if (response == null || !response.containsKey("data")) {
            throw new GlpiIntegrationException("Resposta inesperada do GLPI");
        }

        return (List<Map<String, Object>>) response.get("data");
    }
}
