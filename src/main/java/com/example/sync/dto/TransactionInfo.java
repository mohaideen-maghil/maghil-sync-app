package com.example.sync.dto;

import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TransactionInfo {
    String id;
    String locationId;
    String paymentProviderId;
    String orderId;
    String message;
    String request;
    String response;
    String statusCode;
    String authorizationCode;
    BigDecimal transactionAmount;
    BigDecimal amountTendered;
    String tenderType;
    String transactionType;
    String cardName;
    String cardType;
    String cardLast4;
    String cardInfo;
    String createdTime;
    String modifiedTime;
    BigDecimal refundAmount;

    public TransactionInfo(TransactionInfo transactionInfo) {
        this.id = transactionInfo.id;
        this.amountTendered = transactionInfo.amountTendered;
        this.authorizationCode = transactionInfo.authorizationCode;
        this.locationId = transactionInfo.locationId;
        this.message = transactionInfo.message;
        this.paymentProviderId = transactionInfo.paymentProviderId;
        this.orderId = transactionInfo.orderId;
        this.request = transactionInfo.request;
        this.response = transactionInfo.response;
        this.statusCode = transactionInfo.statusCode;
        this.tenderType = transactionInfo.tenderType;
        this.transactionAmount = transactionInfo.transactionAmount;
        this.transactionType = transactionInfo.transactionType;
        this.cardName = transactionInfo.cardName;
        this.cardType = transactionInfo.cardType;
        this.cardLast4 = transactionInfo.cardLast4;
        this.createdTime = transactionInfo.createdTime;
        this.modifiedTime = transactionInfo.modifiedTime;
        this.cardInfo = transactionInfo.cardInfo;
        this.refundAmount = transactionInfo.refundAmount;
    }
}
