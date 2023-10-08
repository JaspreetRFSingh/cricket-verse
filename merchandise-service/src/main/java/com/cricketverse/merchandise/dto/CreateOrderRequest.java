package com.cricketverse.merchandise.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;
import java.util.List;

@Data
public class CreateOrderRequest {
    @NotEmpty private List<OrderItemRequest> items;
    @NotBlank private String shippingAddress;
}
