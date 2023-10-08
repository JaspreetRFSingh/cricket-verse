package com.cricketverse.merchandise.dto;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderDto {
    private String id;
    private String userId;
    private List<OrderItemDto> items;
    private BigDecimal totalAmount;
    private BigDecimal shippingCost;
    private BigDecimal grandTotal;
    private String status;
    private String trackingNumber;
    private LocalDateTime orderedAt;
}
