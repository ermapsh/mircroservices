package com.ermapsh.ecommerce.inventoryService.controller;

import com.ermapsh.ecommerce.inventoryService.clients.OrdersFeignClient;
import com.ermapsh.ecommerce.inventoryService.dto.OrderRequestDto;
import com.ermapsh.ecommerce.inventoryService.dto.ProductDto;
import com.ermapsh.ecommerce.inventoryService.service.ProductService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
@Slf4j
public class ProductController {

    private final DiscoveryClient discoveryClient;

    private final ProductService productService;
    private final RestClient restClient;
    private final OrdersFeignClient ordersFeignClient;

    @GetMapping("/fetchFromOrders")
    public String fetchFromOrders(HttpServletRequest httpServletRequest) {

        log.debug("X-Custom-Header is {}", httpServletRequest.getHeader("X-Custom-Header"));

//        ServiceInstance orderService = discoveryClient.getInstances("orderService").getFirst();
//        String uri = orderService.getUri() + "/orders/core/hello";
//        log.debug("URI: {}", uri);
//        return restClient.get()
//                .uri(uri)
//                .retrieve()
//                .body(String.class);

        return ordersFeignClient.helloOrders();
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

    @PutMapping("reduce-stocks")
    public Double reduceStock(@RequestBody OrderRequestDto requestDto){
        return productService.reduceStocks(requestDto);
    }
}