package com.example.sync.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

@NoArgsConstructor
@AllArgsConstructor
@Data
public abstract class PaymentRequest {
    /**
     * This order Id is created by Magilhub and this is unique across all merchants/locations.
     */
    @NotNull(message = "Order Id is required")
    protected String orderId;

    //Total payment on the bill
    @NotNull(message = "Total payment amount is required")
    protected BigDecimal totalPaymentAmount;

    //Currency of payment
    @NotNull(message = "Payment currency is required")
    protected String paymentCurrency;

}
