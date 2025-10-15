package com.example.sync.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@RequiredArgsConstructor
@Builder
public class KotThrottlingItemDetails {
    Integer sortOrder;
    String timeIn;
    List<KotOrderSequenceItem> items;
    String kotNo;
}
