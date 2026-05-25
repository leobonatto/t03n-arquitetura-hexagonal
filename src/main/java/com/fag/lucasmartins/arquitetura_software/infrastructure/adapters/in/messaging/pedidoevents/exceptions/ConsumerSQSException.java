package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.pedidoevents.exceptions;

public class ConsumerSQSException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public ConsumerSQSException(String message) {
        super(message);
    }

    public ConsumerSQSException(String message, Throwable cause) {
        super(message, cause);
    }
}
