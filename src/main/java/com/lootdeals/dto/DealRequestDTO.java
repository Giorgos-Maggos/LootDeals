package com.lootdeals.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class DealRequestDTO {

    @NotBlank(message = "Store name is required")
    private String storeName;

    @Min(value = 0, message = "Current price cannot be negative")
    private double currentPrice;

    @Min(value = 0, message = "Original price cannot be negative")
    private double originalPrice;

    @NotBlank(message = "Deal URL is required")
    private String dealUrl;

    @NotNull(message = "Game ID is required")
    private Long gameId;

    @NotBlank(message = "External Deal ID is required for price updates")
    private String externalDealId;
}