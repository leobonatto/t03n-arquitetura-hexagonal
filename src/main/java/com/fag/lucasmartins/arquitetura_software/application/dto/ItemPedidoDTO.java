package com.fag.lucasmartins.arquitetura_software.application.dto;

public class ItemPedidoDTO {

    private Long sku;
    private Integer quantidade;

    public Long getSku() { return sku; }
    public void setSku(Long sku) { this.sku = sku; }

    public Integer getQuantidade() { return quantidade; }
    public void setQuantidade(Integer quantidade) { this.quantidade = quantidade; }
}