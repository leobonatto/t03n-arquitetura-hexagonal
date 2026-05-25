package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.pedidoevents.listener;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import com.fag.lucasmartins.arquitetura_software.application.ports.in.service.PedidoServicePort;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PedidoBO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.pedidoevents.dto.PedidoEventDTO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.pedidoevents.exceptions.ConsumerSQSException;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.pedidoevents.mapper.PedidoEventMapper;

import io.awspring.cloud.sqs.annotation.SqsListener;

/**
 * Adapter que escuta eventos de pedidos na fila SQS
 * 
 * Responsabilidades:
 * 1. Escutar a fila SQS de pedidos
 * 2. Receber e desserializar o evento JSON
 * 3. Mapear o evento para um objeto de domínio (PedidoBO)
 * 4. Chamar o serviço de pedidos para persistência
 * 5. Registrar em log todas as operações
 */
@Component
public class SqsPedidoAdapter {

    private static final Logger log = LoggerFactory.getLogger(SqsPedidoAdapter.class);

    private final PedidoServicePort pedidoServicePort;

    public SqsPedidoAdapter(PedidoServicePort pedidoServicePort) {
        this.pedidoServicePort = pedidoServicePort;
    }

    /**
     * Escuta e processa eventos de pedidos da fila SQS
     * 
     * @param evento evento do pedido recebido do SNS/SQS
     * @throws ConsumerSQSException se houver erro no processamento
     */
    @SqsListener("${queue.order-events}")
    public void receberMensagemPedido(PedidoEventDTO evento) {
        try {
            log.info("📥 Evento de pedido recebido do SQS");
            log.info("   Cliente ID: {}", evento.getCustomerId());
            log.info("   CEP: {}", evento.getZipCode());
            log.info("   Itens: {}", evento.getOrderItems() != null ? evento.getOrderItems().size() : 0);
            log.info("   Origem: {}", evento.getOrigin());
            log.info("   Ocorrido em: {}", evento.getOccurredAt());

            // Converter o evento para objeto de domínio
            final PedidoBO pedidoBO = PedidoEventMapper.toBo(evento);
            
            log.debug("Evento mapeado para PedidoBO, prosseguindo com persistência...");

            // Chamar o serviço para criar e persistir o pedido
            PedidoBO pedidoSalvo = pedidoServicePort.criarPedido(pedidoBO);

            log.info("✅ Pedido processado com sucesso");
            log.info("   ID do Pedido: {}", pedidoSalvo.getId());
            log.info("   Cliente: {}", evento.getCustomerId());
            log.info("   Valor Total: R$ {}", pedidoSalvo.getValorTotal());

        } catch (Exception e) {
            log.error("❌ Erro ao processar evento de pedido para o cliente {}", evento.getCustomerId(), e);
            throw new ConsumerSQSException("Erro ao processar o evento de pedido para o cliente " + evento.getCustomerId(), e);
        }
    }
}