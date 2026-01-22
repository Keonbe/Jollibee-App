package com.example.jollibeeapp;

import java.util.List;

public class Computation {
    private static final double VAT_RATE = 0.10; // 10% VAT

    public double calculateSubtotal(List<TransactionView.CartItem> cartItems) {
        double subtotal = 0.0;
        for (TransactionView.CartItem item : cartItems) {
            subtotal += item.total;
        }
        return subtotal;
    }

    public double calculateVAT(double subtotal) {
        return subtotal * VAT_RATE;
    }

    public double calculateTotal(double subtotal, double vat) {
        return subtotal + vat;
    }

    public double calculateTotal(double subtotal) {
        double vat = calculateVAT(subtotal);
        return subtotal + vat;
    }

    public String formatCurrency(double amount) {
        return String.format("₱ %.2f", amount);
    }
}