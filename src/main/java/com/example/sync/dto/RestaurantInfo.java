package com.example.sync.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RestaurantInfo {

    private String restaurantAddress;
    private String restaurantPhoneNumber;
    private String country_cd;
    private String currency_cd;
    private String locationSlug;
}
