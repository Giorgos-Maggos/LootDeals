package com.lootdeals.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AddGameRequestDTO {

    @NotBlank(message = "Game ID is required")
    private String gameID;

    @NotBlank(message = "Title is required")
    private String title;

    private String thumb;

    @Min(value = 0, message = "Sale price cannot be negative")
    private double salePrice;

    @Min(value = 0, message = "Normal price cannot be negative")
    private double normalPrice;

    @Min(value = 0, message = "Savings cannot be negative")
    private int savings;

    @NotBlank(message = "Store name is required")
    private String storeName;

    @NotBlank(message = "Deal URL is required")
    private String dealUrl;
}
