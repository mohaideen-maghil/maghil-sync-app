package com.example.sync.dto;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

/**
 * Request for a offline payment
 */
@Data
@NoArgsConstructor
public class OfflinePaymentRequest extends PaymentRequest {

    @NotNull(message = "Amount tendered is required")
    private BigDecimal amountTendered;

    @NotNull(message = "Tender type is required")
    private String tenderType;

    private String staffId;

    private String cashierLogId;

    private String cashDrawerDeviceId;

    private boolean isTransactionUpdate;

    private double refundedAmount;

    private String refundReason;

    private String locationId;

    /**
     * Indicates whether the order status needs to be updated or not.
     *
     * <p>
     * The value of this variable determines if the order status needs to be updated.
     * If the value is true, it means that the order status needs to be updated.
     * If the value is false, it means that the order status does not need to be updated.
     * </p>
     *
     *
     */
    private boolean needToUpdateOrderStatus = true;

    private String oldTransactionId;
    private double auditLogTotalAmount;

    private String splitId;

    private String customerId;
    private String discountType;
    private double discountAmount;

    //private boolean isToValidateRecaptchaToken;

    @Builder
    public OfflinePaymentRequest(String orderId, BigDecimal totalPaymentAmount,
                                 String paymentCurrency,
                                 BigDecimal amountTendered,
                                 String tenderType,
                                 String staffId,
                                 boolean isTransactionUpdate,
                                 double refundedAmount,
                                 String refundReason,
                                 String locationId,
                                 boolean needToUpdateOrderStatus,
                                 String oldTransactionId,
                                 double auditLogTotalAmount,
                                 String splitId,
                                 String customerId,
                                 String discountType,double discountAmount) {
        super(orderId, totalPaymentAmount, paymentCurrency);
        this.amountTendered = amountTendered;
        this.tenderType = tenderType;
        this.staffId = staffId;
        this.isTransactionUpdate = isTransactionUpdate;
        this.refundedAmount = refundedAmount;
        this.refundReason = refundReason;
        this.locationId = locationId;
        this.needToUpdateOrderStatus = needToUpdateOrderStatus;
        this.oldTransactionId = oldTransactionId;
        this.auditLogTotalAmount = auditLogTotalAmount;
        this.splitId = splitId;
        this.customerId = customerId;
        this.discountType = discountType;
        this.discountAmount = discountAmount;
    }

}