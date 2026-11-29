package com.ermapsh.ecommerce.inventoryService.controller;

import com.ermapsh.ecommerce.inventoryService.dto.ProductDto;
import com.ermapsh.ecommerce.inventoryService.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;

import java.util.List;

@RestController
@RequestMapping("/product")
@RequiredArgsConstructor
public class ProductController {

    private final DiscoveryClient discoveryClient;

    private final ProductService productService;
    private final RestClient restClient;

    @GetMapping("/fetchFromOrders")
    public String fetchFromOrders() {
        ServiceInstance orderService = discoveryClient.getInstances("orderService").getFirst();
        return restClient.get()
                .uri(orderService.getUri() + "/api/v1/order/hello")
                .retrieve()
                .body(String.class);
    }

    // Get all products
    @GetMapping
    public List<ProductDto> getAllInventory() {
        return productService.getAllProducts();
    }

    // Get product by ID
    @GetMapping("/{id}")
    public ProductDto getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }
}