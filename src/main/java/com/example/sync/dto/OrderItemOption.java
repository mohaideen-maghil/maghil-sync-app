package com.example.sync.dto;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class OrderItemOption {
    String id;
    String orderItemId;
    String modifierOptionId;
    String optionName;
    String quantity;
    String price;
    boolean isOptionModified;
    Integer sortOrder;
}

