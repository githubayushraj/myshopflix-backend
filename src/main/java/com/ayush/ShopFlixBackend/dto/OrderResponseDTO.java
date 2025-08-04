package com.ayush.ShopFlixBackend.dto;

import com.ayush.ShopFlixBackend.entity.Order;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Data
public class OrderResponseDTO {
    private Long id;
    private LocalDateTime orderDate;
    private LocalDateTime  deliveryDate;
    private String paymentMethod;
    private String paymentStatus;
    private String status;
    private BigDecimal totalAmount;
    private List<OrderItemResponseDTO> items;

    public OrderResponseDTO(Order order) {
        this.id = order.getId();
        this.orderDate = order.getOrderDate();
        this.deliveryDate = order.getDeliveryDate();
        this.paymentMethod = String.valueOf(order.getPaymentMethod());
        this.paymentStatus = String.valueOf(order.getPaymentStatus());
        this.status = String.valueOf(order.getStatus());
        this.totalAmount = order.getTotalAmount();
        this.items = order.getItems().stream()
                .map(OrderItemResponseDTO::new)
                .collect(Collectors.toList());
    }
}
