package com.example.sync.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Value;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

@Value
@Builder
public class KotOrderSequenceItem {
    String id;
    String itemId;
    List<String> customerId;
    String cuisineId;
    String categoryId;
    String categoryName;
    String subCategoryId;
    String subCategoryName;
    String itemName;
    String orderItemId;
    String itemAltName;
    String quantity;
    String initialQuantity;
    Double price;
    String subTotal;
    String comment;
    String cancelReason;
    String taxFees;
    Boolean masterKOT;
    Boolean stationKOT;
    String orderId;
    List<OrderItemOption> options = new ArrayList<>();
    @JsonProperty("name")
    String name;
    @JsonProperty("isCustomizationItem")
    Boolean isCustomizationItem;
    Boolean isHold;
    Integer sortOrder;
    Integer status;
    Timestamp timeIn;
    String kotNo;
    String priceUnit;
    Boolean isWeightBased;
}
