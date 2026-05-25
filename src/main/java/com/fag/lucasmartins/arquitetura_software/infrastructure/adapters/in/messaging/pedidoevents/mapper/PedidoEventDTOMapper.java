package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.pedidoevents.mapper;

import java.util.ArrayList;
import java.util.List;

import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PedidoBO;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PedidoProdutoBO;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PessoaBO;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.ProdutoBO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.pedidoevents.dto.PedidoEventDTO;

public class PedidoEventDTOMapper {

    public static PedidoBO toBo(PedidoEventDTO pedidoEventDTO) {
        PedidoBO pedidoBO = new PedidoBO();

        // Set customer (pessoa) with only ID - will be loaded from repository
        PessoaBO pessoaBO = new PessoaBO();
        if (pedidoEventDTO.getCustomerId() != null) {
            pessoaBO.setId(pedidoEventDTO.getCustomerId().intValue());
        }
        pedidoBO.setPessoa(pessoaBO);

        // Set ZIP code (CEP)
        pedidoBO.setCep(pedidoEventDTO.getZipCode());

        // Map order items
        List<PedidoProdutoBO> itens = new ArrayList<>();
        if (pedidoEventDTO.getOrderItems() != null) {
            for (PedidoEventDTO.ItemDTO itemDTO : pedidoEventDTO.getOrderItems()) {
                PedidoProdutoBO item = new PedidoProdutoBO();

                // Create product with only ID - will be loaded from repository
                ProdutoBO produto = new ProdutoBO();
                if (itemDTO.getSku() != null) {
                    produto.setId(itemDTO.getSku().intValue());
                }
                item.setProduto(produto);

                // Set quantity
                item.setQuantidade(itemDTO.getAmount());

                itens.add(item);
            }
        }
        pedidoBO.setItens(itens);

        return pedidoBO;
    }
}
