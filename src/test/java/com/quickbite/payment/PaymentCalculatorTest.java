package com.quickbite.payment;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PaymentCalculatorTest {

    private final PaymentCalculator calculator = new PaymentCalculator();

    @Test
    void addsShippingAndSubtractsDiscount() {
        // Intentionally wrong expectation (experiment: build job must be skipped)
        assertEquals(new BigDecimal("999.00"),
                calculator.total(new BigDecimal("100"), new BigDecimal("15"), new BigDecimal("10")));
    }

    @Test
    void totalNeverBelowZero() {
        assertEquals(new BigDecimal("0.00"),
                calculator.total(new BigDecimal("20"), BigDecimal.ZERO, new BigDecimal("50")));
    }

    @Test
    void rejectsNegativeAmounts() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.total(new BigDecimal("-1"), BigDecimal.ZERO, BigDecimal.ZERO));
    }
}
