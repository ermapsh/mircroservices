package com.ermapsh.ecommerce.orderService.controller;

import com.ermapsh.ecommerce.orderService.config.FeatureEnableConfig;
import com.ermapsh.ecommerce.orderService.dto.OrderRequestDto;
import com.ermapsh.ecommerce.orderService.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/core")
@RequiredArgsConstructor
@RefreshScope
public class OrderController {

    private final FeatureEnableConfig config;

    @Value("${env}")
    private String env;

    private final OrderService orderService;

    // Get all orders
    @GetMapping("/hello")
    public String helloOrders(@RequestHeader("X-User-Id") Long userId) {
        return "environment is " + env + " Hello from orders service, UserId is: " + userId + " " + config.getIsUserTrackingEnabled();
    }

    // Get all orders
    @GetMapping
    public List<OrderRequestDto> getAllOrders() {
        return orderService.getAllOrders();
    }

    // Get order by ID
    @GetMapping("/{id}")
    public OrderRequestDto getOrderById(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }

    @PostMapping("/create-order")
    public OrderRequestDto createOrder(@RequestBody OrderRequestDto orderRequestDto) {
        return orderService.createOrder(orderRequestDto);
    }

}