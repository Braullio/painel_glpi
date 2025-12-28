package io.github.braullio.painelglpi.apis.glpi;

import io.github.braullio.painelglpi.exceptions.apis.GlpiIntegrationException;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.Collections;
import java.util.Map;

@Component
class GlpiClient {

    private final GlpiProperties properties;
    private final RestTemplate restTemplate = new RestTemplate();

    GlpiClient(GlpiProperties properties) {
        this.properties = properties;
    }

    Map<String, Object> get(String url) {
        try {
            ResponseEntity<Map> response = restTemplate.exchange(url, HttpMethod.GET, new HttpEntity<>(defaultHeaders()), Map.class);
            return response.getBody();
        } catch (RestClientException e) {
            throw new GlpiIntegrationException("Erro ao chamar API do GLPI", e);
        }
    }

    private HttpHeaders defaultHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.set("App-Token", properties.getAppToken());
        headers.set("Authorization", "user_token " + properties.getUserToken());
        headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
        return headers;
    }
}
