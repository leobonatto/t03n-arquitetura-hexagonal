package com.fag.lucasmartins.arquitetura_software.application.dto;

import java.util.List;

public class PedidoDTO {

    private String cep;
    private Long clienteId;
    private List<ItemPedidoDTO> itens;

    public String getCep() { return cep; }
    public void setCep(String cep) { this.cep = cep; }

    public Long getClienteId() { return clienteId; }
    public void setClienteId(Long clienteId) { this.clienteId = clienteId; }

    public List<ItemPedidoDTO> getItens() { return itens; }
    public void setItens(List<ItemPedidoDTO> itens) { this.itens = itens; }
}