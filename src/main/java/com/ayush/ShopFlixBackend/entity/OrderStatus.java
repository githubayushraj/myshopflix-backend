package com.ayush.ShopFlixBackend.entity;

public enum OrderStatus {
    PLACED,           // newly created
    PROCESSING,
    SHIPPED,
    OUT_FOR_DELIVERY,
    DELIVERED,
    RETURN_REQUESTED,
    RETURNED,
    CANCELLED
}
