package com.cricketverse.merchandise.dto;

import lombok.*;
import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductDto {
    private String id;
    private String name;
    private String description;
    private BigDecimal price;
    private BigDecimal discountPrice;
    private String currency;
    private String category;
    private String teamId;
    private String teamName;
    private String playerId;
    private String playerName;
    private List<String> imageUrls;
    private List<String> availableSizes;
    private int stockQuantity;
    private boolean featured;
    private double rating;
    private int reviewCount;
}
