package io.github.braullio.painelglpi.exceptions.apis;

public class GlpiIntegrationException extends RuntimeException {

    GlpiIntegrationException(String message) {
        super(message);
    }

    public GlpiIntegrationException(String message, Throwable cause) {
        super(message, cause);
    }
}
