package com.ayush.ShopFlixBackend.entity;

public enum PaymentMethod {
    CREDIT_CARD,
    UPI,
    NET_BANKING,
    WALLET,
    PAY_LATER;

    public static PaymentMethod fromRazorpay(String method) {
        String m = method == null ? "" : method.toLowerCase().replace("_", "");
        return switch (m) {
            case "card"       -> CREDIT_CARD;
            case "upi"        -> UPI;
            case "netbanking" -> NET_BANKING;
            case "wallet"     -> WALLET;
            case "paylater"   -> PAY_LATER;
            default           -> throw new IllegalArgumentException("Unexpected payment method: " + method);
        };
    }
}

