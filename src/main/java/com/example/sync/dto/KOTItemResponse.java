package com.example.sync.dto;

import java.util.List;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class KOTItemResponse {

    private String orderId;
    private String kotId;
    private Integer itemStatus;
    private String itemId;
    private String itemName;
    private String quantity;
    private String price;
    private String itemIndividualPrice;
    private String comment;
    private List<KOTItemOptions> options;
    private String timeIn;
    private String priceUnit;
    private Boolean isWeightBased = false;
}
