package com.example.sync.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 *  Used as object for sending response for get KOTItems API
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class KOTResponse {

   private String cuisineName;
   private String cuisineId;
   private String sortOrder;
   private Double batchTotal = 0.00;
   private String kotOrderStatus;
   private String comments;
    /**
     * assigning by default Item Ready Status
     */
    private String cuisineStatus = MhStatusType.ITEM_READY.statusCode();
    private List<KOTItemResponse> itemDetails;
}
