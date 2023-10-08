package com.cricketverse.merchandise.service;

import com.cricketverse.common.exception.ResourceNotFoundException;
import com.cricketverse.merchandise.dto.*;
import com.cricketverse.merchandise.model.*;
import com.cricketverse.merchandise.repository.OrderRepository;
import com.cricketverse.merchandise.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MerchandiseService {

    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;

    public Page<ProductDto> getAllProducts(Pageable pageable) {
        return productRepository.findByActiveTrueOrderByCreatedAtDesc(pageable).map(this::mapProductToDto);
    }

    public ProductDto getProduct(String id) {
        return mapProductToDto(productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product", "id", id)));
    }

    public Page<ProductDto> getProductsByTeam(String teamId, Pageable pageable) {
        return productRepository.findByTeamIdAndActiveTrue(teamId, pageable).map(this::mapProductToDto);
    }

    public List<ProductDto> getFeaturedProducts() {
        return productRepository.findByFeaturedTrueAndActiveTrue().stream()
                .map(this::mapProductToDto).collect(Collectors.toList());
    }

    @Transactional
    public ProductDto createProduct(CreateProductRequest request) {
        Product product = Product.builder()
                .name(request.getName()).description(request.getDescription())
                .price(request.getPrice()).discountPrice(request.getDiscountPrice())
                .currency(request.getCurrency() != null ? request.getCurrency() : "INR")
                .category(Product.Category.valueOf(request.getCategory().toUpperCase()))
                .teamId(request.getTeamId()).teamName(request.getTeamName())
                .playerId(request.getPlayerId()).playerName(request.getPlayerName())
                .imageUrls(request.getImageUrls()).availableSizes(request.getAvailableSizes())
                .stockQuantity(request.getStockQuantity()).featured(request.isFeatured())
                .active(true).rating(0.0).reviewCount(0)
                .build();
        return mapProductToDto(productRepository.save(product));
    }

    @Transactional
    public OrderDto createOrder(String userId, CreateOrderRequest request) {
        List<OrderItem> orderItems = request.getItems().stream().map(item -> {
            Product product = productRepository.findById(item.getProductId())
                    .orElseThrow(() -> new ResourceNotFoundException("Product", "id", item.getProductId()));
            BigDecimal effectivePrice = product.getDiscountPrice() != null ? product.getDiscountPrice() : product.getPrice();
            return OrderItem.builder()
                    .productId(product.getId()).productName(product.getName())
                    .quantity(item.getQuantity()).unitPrice(effectivePrice)
                    .totalPrice(effectivePrice.multiply(BigDecimal.valueOf(item.getQuantity())))
                    .size(item.getSize()).build();
        }).collect(Collectors.toList());

        BigDecimal totalAmount = orderItems.stream()
                .map(OrderItem::getTotalPrice).reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal shipping = totalAmount.compareTo(BigDecimal.valueOf(999)) > 0 ? BigDecimal.ZERO : BigDecimal.valueOf(99);

        Order order = Order.builder()
                .userId(userId).items(orderItems).totalAmount(totalAmount)
                .shippingCost(shipping).taxAmount(totalAmount.multiply(BigDecimal.valueOf(0.18)))
                .grandTotal(totalAmount.add(shipping).add(totalAmount.multiply(BigDecimal.valueOf(0.18))))
                .status(Order.OrderStatus.PENDING).shippingAddress(request.getShippingAddress())
                .build();
        orderItems.forEach(item -> item.setOrder(order));
        return mapOrderToDto(orderRepository.save(order));
    }

    public Page<OrderDto> getUserOrders(String userId, Pageable pageable) {
        return orderRepository.findByUserIdOrderByOrderedAtDesc(userId, pageable).map(this::mapOrderToDto);
    }

    private ProductDto mapProductToDto(Product p) {
        return ProductDto.builder()
                .id(p.getId()).name(p.getName()).description(p.getDescription())
                .price(p.getPrice()).discountPrice(p.getDiscountPrice()).currency(p.getCurrency())
                .category(p.getCategory().name()).teamId(p.getTeamId()).teamName(p.getTeamName())
                .playerId(p.getPlayerId()).playerName(p.getPlayerName())
                .imageUrls(p.getImageUrls()).availableSizes(p.getAvailableSizes())
                .stockQuantity(p.getStockQuantity()).featured(p.isFeatured())
                .rating(p.getRating()).reviewCount(p.getReviewCount())
                .build();
    }

    private OrderDto mapOrderToDto(Order o) {
        return OrderDto.builder()
                .id(o.getId()).userId(o.getUserId())
                .items(o.getItems().stream().map(i -> OrderItemDto.builder()
                        .productId(i.getProductId()).productName(i.getProductName())
                        .quantity(i.getQuantity()).unitPrice(i.getUnitPrice())
                        .totalPrice(i.getTotalPrice()).size(i.getSize()).build()
                ).collect(Collectors.toList()))
                .totalAmount(o.getTotalAmount()).shippingCost(o.getShippingCost())
                .grandTotal(o.getGrandTotal()).status(o.getStatus().name())
                .trackingNumber(o.getTrackingNumber()).orderedAt(o.getOrderedAt())
                .build();
    }
}
