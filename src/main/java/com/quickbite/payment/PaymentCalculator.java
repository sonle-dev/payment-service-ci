package com.quickbite.payment;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class PaymentCalculator {

    /** Total = subtotal + shipping - discount, never below zero, rounded to 2 decimals. */
    public BigDecimal total(BigDecimal subtotal, BigDecimal shippingFee, BigDecimal discount) {
        if (subtotal.signum() < 0 || shippingFee.signum() < 0 || discount.signum() < 0) {
            throw new IllegalArgumentException("Amounts must not be negative");
        }
        BigDecimal total = subtotal.add(shippingFee).subtract(discount);
        return total.max(BigDecimal.ZERO).setScale(2, RoundingMode.HALF_UP);
    }
}
