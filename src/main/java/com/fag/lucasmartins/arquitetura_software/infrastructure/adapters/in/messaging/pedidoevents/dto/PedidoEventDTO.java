package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.pedidoevents.dto;

import java.util.List;

public class PedidoEventDTO {

    private String zipCode;
    private Long customerId;
    private List<ItemDTO> orderItems;
    private String origin;
    private String occurredAt;

    public PedidoEventDTO() {}

    public String getZipCode() { return zipCode; }
    public void setZipCode(String zipCode) { this.zipCode = zipCode; }

    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }

    public List<ItemDTO> getOrderItems() { return orderItems; }
    public void setOrderItems(List<ItemDTO> orderItems) { this.orderItems = orderItems; }

    public String getOrigin() { return origin; }
    public void setOrigin(String origin) { this.origin = origin; }

    public String getOccurredAt() { return occurredAt; }
    public void setOccurredAt(String occurredAt) { this.occurredAt = occurredAt; }

    public static class ItemDTO {
        private Long sku;
        private Integer amount;

        public ItemDTO() {}

        public Long getSku() { return sku; }
        public void setSku(Long sku) { this.sku = sku; }

        public Integer getAmount() { return amount; }
        public void setAmount(Integer amount) { this.amount = amount; }
    }
}