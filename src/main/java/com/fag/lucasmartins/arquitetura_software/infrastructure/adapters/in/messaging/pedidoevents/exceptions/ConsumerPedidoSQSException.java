package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.pedidoevents.exceptions;

public class ConsumerPedidoSQSException extends RuntimeException {

    public ConsumerPedidoSQSException(String message, Exception e) {
        super(message, e);
    }
}
