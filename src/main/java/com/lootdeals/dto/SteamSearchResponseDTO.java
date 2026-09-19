package com.lootdeals.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class SteamSearchResponseDTO {
    private int total;
    private List<SteamItemDTO> items;

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class SteamItemDTO {
        private Long id;
        private String name;

        @JsonProperty("tiny_image")
        private String tiny_image;

        private PriceDTO price;

        @Data
        @JsonIgnoreProperties(ignoreUnknown = true)
        public static class PriceDTO {
            private String currency;
            private double initial;

            @JsonProperty("final")
            private double final_price;

            @JsonProperty("discount_percent")
            private int discount_percent;
        }
    }
}