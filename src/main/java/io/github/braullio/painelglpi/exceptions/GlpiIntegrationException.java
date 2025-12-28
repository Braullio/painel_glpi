package io.github.braullio.painelglpi.exceptions;

public class GlpiIntegrationException extends RuntimeException {

    public GlpiIntegrationException(String message) {
        super(message);
    }

    public GlpiIntegrationException(String message, Throwable cause) {
        super(message, cause);
    }
}
