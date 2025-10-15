package com.example.sync.dto;


import lombok.Builder;
import lombok.Value;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;


/**
 * Used in Order create API for listing the items in the order
 */
@Value
@Builder
public class OrderItem {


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
    String quantity; //1
    String initialQuantity; //2
    Double price;
    String subTotal;
    String comment;
    String cancelReason;
    String taxFees;
    Integer classesPerMonth;
    String startDate;
    String endDate;
    Integer durationOfClasses;
    Integer totalClasses;
    Boolean isItemModified;
    Boolean masterKOT;
    Boolean stationKOT;
    String orderId;
    List<OrderItemOption> options = new ArrayList<>();
    @JsonProperty("name")
    String name;
    @JsonProperty("isCustomizationItem")
    Boolean isCustomizationItem;
    Boolean isCompOff;
    Boolean isHold;
    Integer sortOrder;
    Integer status;
    Timestamp timeIn;
    Boolean isWeightBased;
    String priceUnit;
}
