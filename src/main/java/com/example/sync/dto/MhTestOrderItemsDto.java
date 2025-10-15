package com.example.sync.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MhTestOrderItemsDto {
//    private String id;
    private String orderId;
    private String itemId;
    private String itemName;
    private String quantity;
    private String initialQuantity;
    private String price;
    private String subTotal;
    private String comment;
    private String cancelReason;
    private String taxFees;
    private Boolean isCompOff;
}
