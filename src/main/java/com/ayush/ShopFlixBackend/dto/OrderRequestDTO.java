package com.ayush.ShopFlixBackend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class OrderRequestDTO {
    @NotNull
    private Long userId;

    @NotNull
    private Long addressId;

    @NotEmpty
    private List<OrderItemDTO> items;

    @NotBlank
    private String paymentMethod;  // e.g. "COD", "CARD"
}
