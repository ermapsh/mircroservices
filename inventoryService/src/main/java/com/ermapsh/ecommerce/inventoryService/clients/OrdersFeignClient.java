package com.ermapsh.ecommerce.inventoryService.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "orderService", path = "/orders")
public interface OrdersFeignClient {

    @GetMapping("/core/hello")
    String helloOrders();

}
