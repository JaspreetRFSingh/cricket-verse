package com.cricketverse.merchandise.controller;

import com.cricketverse.common.dto.ApiResponse;
import com.cricketverse.merchandise.dto.*;
import com.cricketverse.merchandise.service.MerchandiseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/merchandise")
@RequiredArgsConstructor
public class MerchandiseController {

    private final MerchandiseService merchandiseService;

    @GetMapping("/products")
    public ResponseEntity<ApiResponse<?>> getAllProducts(
            @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "12") int size) {
        return ResponseEntity.ok(ApiResponse.success(merchandiseService.getAllProducts(PageRequest.of(page, size))));
    }

    @GetMapping("/products/{productId}")
    public ResponseEntity<ApiResponse<ProductDto>> getProduct(@PathVariable String productId) {
        return ResponseEntity.ok(ApiResponse.success(merchandiseService.getProduct(productId)));
    }

    @GetMapping("/products/team/{teamId}")
    public ResponseEntity<ApiResponse<?>> getProductsByTeam(
            @PathVariable String teamId,
            @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "12") int size) {
        return ResponseEntity.ok(ApiResponse.success(merchandiseService.getProductsByTeam(teamId, PageRequest.of(page, size))));
    }

    @GetMapping("/products/featured")
    public ResponseEntity<ApiResponse<List<ProductDto>>> getFeaturedProducts() {
        return ResponseEntity.ok(ApiResponse.success(merchandiseService.getFeaturedProducts()));
    }

    @PostMapping("/products")
    public ResponseEntity<ApiResponse<ProductDto>> createProduct(@Valid @RequestBody CreateProductRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Product created", merchandiseService.createProduct(request)));
    }

    @PostMapping("/orders")
    public ResponseEntity<ApiResponse<OrderDto>> createOrder(
            @RequestHeader("X-User-Id") String userId,
            @Valid @RequestBody CreateOrderRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Order placed", merchandiseService.createOrder(userId, request)));
    }

    @GetMapping("/orders")
    public ResponseEntity<ApiResponse<?>> getMyOrders(
            @RequestHeader("X-User-Id") String userId,
            @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(ApiResponse.success(merchandiseService.getUserOrders(userId, PageRequest.of(page, size))));
    }
}
