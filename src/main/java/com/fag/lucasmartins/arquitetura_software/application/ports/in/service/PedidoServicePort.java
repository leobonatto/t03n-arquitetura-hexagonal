package com.fag.lucasmartins.arquitetura_software.application.ports.in.service;

import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PedidoBO;

public interface PedidoServicePort {

    PedidoBO criarPedido(PedidoBO pedidoBO);

    void process(Object dto);
}
