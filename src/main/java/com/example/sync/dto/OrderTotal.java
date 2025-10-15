package com.example.sync.dto;

import lombok.Builder;
import lombok.Value;

/**
 *Used in Order Create API to list the various totals in the value
 */
@Value
@Builder
public class OrderTotal {
    String id;
    String code;
    String title;
    String value;
    String sortOrder;
}
