package com.ermapsh.ecommerce.orderService.controller;

import com.ermapsh.ecommerce.orderService.dto.OrderRequestDto;
import com.ermapsh.ecommerce.orderService.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/core")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    // Get all orders
    @GetMapping("/hello")
    public String helloOrders(@RequestHeader("X-User-Id") Long userId) {
        return "Hello from orders service, UserId is: " + userId;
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