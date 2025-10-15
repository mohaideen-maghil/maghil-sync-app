package com.example.sync.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class KOTItemOptions {
    private String optionName;
    private String quantity;
    private String modifierOptionId;
    private String price;
}
