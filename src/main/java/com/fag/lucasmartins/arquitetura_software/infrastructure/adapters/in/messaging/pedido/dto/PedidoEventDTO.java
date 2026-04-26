package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.pedido.dto;

import java.time.ZonedDateTime;
import java.util.List;

public class PedidoEventDTO {

    private String zipCode;
    private String customerId;
    private List<OrderItemDTO> orderItems;
    private String origin;
    private ZonedDateTime ocurredAt;

    public void setZipCode(String zipCode){
        this.zipCode = zipCode;
    }
    public String getZipCode(){
        return zipCode;
    }
    public void setCustomerId(String customerId){
        this.customerId = customerId;

    }
    public String getCustomerId(){
        return customerId;
    }

    public void setOrderItems(List<OrderItemDTO> orderItems){
        this.orderItems = orderItems;
    }
    public List<OrderItemDTO> getOrderItems(){
        return orderItems;
    }
    public void setOrigin(String origin){
        this.origin = origin;
    }
    public String getOrigin(){
        return origin;
    }
    public void setOcurredAt(ZonedDateTime ocurredAt){
        this.ocurredAt = ocurredAt;

    }
    public ZonedDateTime getOcurredAt(){
        return ocurredAt;
    }
    public static class OrderItemDTO {

        private Integer sku;
        private Integer amount;
        public Integer getSku(){
            return sku;
        }
        public Integer getAmount(){
            return amount;
        }
        public void setSku(Integer sku){
            this.sku = sku;
        }
        public void setAmount(Integer amount){
            this.amount = amount;

        }
        
}
}
