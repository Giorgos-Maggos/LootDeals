package com.lootdeals.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class DealRequestDTO {

    @NotBlank(message = "Το όνομα του καταστήματος είναι υποχρεωτικό")
    private String storeName;

    @Min(value = 0, message = "Η τωρινή τιμή δεν μπορεί να είναι αρνητική")
    private double currentPrice;

    @Min(value = 0, message = "Η αρχική τιμή δεν μπορεί να είναι αρνητική")
    private double originalPrice;

    @NotBlank(message = "Το URL είναι υποχρεωτικό")
    private String dealUrl;

    @NotNull(message = "Το Game ID είναι υποχρεωτικό")
    private Long gameId;

    // ΠΡΟΣΘΗΚΗ: Το ID από το CheapShark για να ξέρουμε ποιο deal να ενημερώνουμε
    @NotBlank(message = "Το External Deal ID είναι υποχρεωτικό για τις ενημερώσεις")
    private String externalDealId;
}