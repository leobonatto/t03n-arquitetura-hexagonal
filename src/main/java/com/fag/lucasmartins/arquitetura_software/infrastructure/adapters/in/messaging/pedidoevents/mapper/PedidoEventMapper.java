package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.pedidoevents.mapper;

import java.util.ArrayList;
import java.util.List;

import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PedidoBO;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PedidoProdutoBO;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PessoaBO;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.ProdutoBO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.pedidoevents.dto.PedidoEventDTO;

public class PedidoEventMapper {

    /**
     * Converte um evento SQS PedidoEventDTO para um objeto de negócio PedidoBO
     * 
     * O mapeamento realiza:
     * - zipCode (evento) → cep (pedido)
     * - customerId (evento) → pessoa.id (pedido)
     * - orderItems (evento) → itens (pedido)
     *   - sku (item) → produto.id
     *   - amount (item) → quantidade
     * 
     * @param event evento recebido do SQS
     * @return PedidoBO pronto para ser persistido
     */
    public static PedidoBO toBo(PedidoEventDTO event) {
        PedidoBO pedidoBO = new PedidoBO();

        // Mapear cliente (customerId → pessoa)
        // A pessoa será carregada do repositório pela PedidoService
        PessoaBO pessoaBO = new PessoaBO();
        if (event.getCustomerId() != null) {
            pessoaBO.setId(event.getCustomerId().intValue());
        }
        pedidoBO.setPessoa(pessoaBO);

        // Mapear CEP
        pedidoBO.setCep(event.getZipCode());

        // Mapear itens do pedido
        List<PedidoProdutoBO> itens = new ArrayList<>();
        if (event.getOrderItems() != null && !event.getOrderItems().isEmpty()) {
            for (PedidoEventDTO.ItemDTO itemDTO : event.getOrderItems()) {
                PedidoProdutoBO item = new PedidoProdutoBO();

                // Criar produto com apenas o ID
                // O produto será carregado do repositório pela PedidoService
                ProdutoBO produto = new ProdutoBO();
                if (itemDTO.getSku() != null) {
                    produto.setId(itemDTO.getSku().intValue());
                }
                item.setProduto(produto);

                // Mapear quantidade
                item.setQuantidade(itemDTO.getAmount());

                itens.add(item);
            }
        }
        pedidoBO.setItens(itens);

        return pedidoBO;
    }
}