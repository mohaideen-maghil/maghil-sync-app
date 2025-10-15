package com.example.sync.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.math.BigDecimal;
import java.sql.Timestamp;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
public class MhTransactionsDTO {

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
    String cashierLogId;
    String cashDrawerDeviceId;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    Timestamp createdTime;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    Timestamp modifiedTime;
    String cardName;
    String cardLast4;
    String cardType;
    String cardInfo;

    @Builder
    public MhTransactionsDTO(String id, String locationId, String paymentProviderId, String orderId,
                                String message, String request, String response, String statusCode,
                                String authorizationCode, BigDecimal transactionAmount,
                                BigDecimal amountTendered, String tenderType, String transactionType,
                                String cashierLogId, String cashDrawerDeviceId, Timestamp createdTime,
                             Timestamp modifiedTime,
                                String cardName,String cardLast4,String cardType, String cardInfo) {
        this.id = id;
        this.locationId = locationId;
        this.paymentProviderId = paymentProviderId;
        this.orderId = orderId;
        this.message = message;
        this.request = request;
        this.response = response;
        this.statusCode = statusCode;
        this.authorizationCode = authorizationCode;
        this.transactionAmount = transactionAmount;
        this.amountTendered = amountTendered;
        this.tenderType = tenderType;
        this.transactionType = transactionType;
        this.cashierLogId = cashierLogId;
        this.cashDrawerDeviceId = cashDrawerDeviceId;
        this.createdTime = createdTime;
        this.modifiedTime = modifiedTime;
        this.cardName = cardName;
        this.cardLast4 = cardLast4;
        this.cardType = cardType;
        this.cardInfo = cardInfo;
    }


    public MhTransactionsDTO(MhTransactionsDTO mhTransactionsEntity) {
        this.id = mhTransactionsEntity.id;
        this.locationId = mhTransactionsEntity.locationId;
        this.paymentProviderId = mhTransactionsEntity.paymentProviderId;
        this.orderId = mhTransactionsEntity.orderId;
        this.message = mhTransactionsEntity.message;
        this.request = mhTransactionsEntity.request;
        this.response = mhTransactionsEntity.response;
        this.statusCode = mhTransactionsEntity.statusCode;
        this.authorizationCode = mhTransactionsEntity.authorizationCode;
        this.transactionAmount = mhTransactionsEntity.transactionAmount;
        this.amountTendered = mhTransactionsEntity.amountTendered;
        this.tenderType = mhTransactionsEntity.tenderType;
        this.transactionType = mhTransactionsEntity.transactionType;
        this.cashierLogId = mhTransactionsEntity.cashierLogId;
        this.cashDrawerDeviceId = mhTransactionsEntity.cashDrawerDeviceId;
        this.createdTime = mhTransactionsEntity.createdTime;
        this.modifiedTime = mhTransactionsEntity.modifiedTime;
        this.cardName = mhTransactionsEntity.cardName;
        this.cardLast4 = mhTransactionsEntity.cardLast4;
        this.cardType = mhTransactionsEntity.cardType;
        this.cardInfo = mhTransactionsEntity.cardInfo;
    }
}
