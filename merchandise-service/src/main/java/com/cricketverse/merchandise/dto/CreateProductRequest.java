package com.cricketverse.merchandise.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

@Data
public class CreateProductRequest {
    @NotBlank private String name;
    private String description;
    @NotNull @Positive private BigDecimal price;
    private BigDecimal discountPrice;
    private String currency;
    @NotBlank private String category;
    private String teamId;
    private String teamName;
    private String playerId;
    private String playerName;
    private List<String> imageUrls;
    private List<String> availableSizes;
    @Positive private int stockQuantity;
    private boolean featured;
}
