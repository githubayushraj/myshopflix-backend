package com.ayush.ShopFlixBackend.entity;

public enum PaymentStatus {
    PENDING,    // Payment initiated but not yet completed
    COMPLETED,  // Payment successfully completed
    FAILED,     // Payment attempt failed
    REFUNDED,   // Payment has been refunded
    CANCELLED   // Order or payment was cancelled before completion
}
