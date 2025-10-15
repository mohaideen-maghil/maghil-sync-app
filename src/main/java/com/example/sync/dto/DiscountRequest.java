package com.example.sync.dto;

import lombok.Data;

@Data
public class DiscountRequest {
    private String orderId;
    private double discount; //amt
    private String couponId;
    private String offerCode;
    private String offerReason;
    private String discountType;
    private String staffId;
    private Boolean isToAppendDiscount;
    private Boolean isToCommitTransaction; //false
    private String splitId;
}
