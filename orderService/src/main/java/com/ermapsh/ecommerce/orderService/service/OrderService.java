package com.ermapsh.ecommerce.orderService.service;

import com.ermapsh.ecommerce.orderService.clients.InventoryOpenFeignClient;
import com.ermapsh.ecommerce.orderService.dto.OrderRequestDto;
import com.ermapsh.ecommerce.orderService.entity.Order;
import com.ermapsh.ecommerce.orderService.entity.OrderItem;
import com.ermapsh.ecommerce.orderService.enums.OrderStatus;
import com.ermapsh.ecommerce.orderService.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.dao.InvalidDataAccessResourceUsageException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

    private final ModelMapper modelMapper;
    private final OrderRepository orderRepository;
    private final InventoryOpenFeignClient inventoryOpenFeignClient;

    public List<OrderRequestDto> getAllOrders() {
        log.info("Fetching orders");
        List<Order> orders = orderRepository.findAll();
        return orders.stream()
                .map(order -> modelMapper.map(order, OrderRequestDto.class))
                .toList();
    }

    public OrderRequestDto getOrderById(Long id) {
        log.info("Fetching order with Id: {}", id);
        Order order = orderRepository.findById(id).orElseThrow(() ->
                new InvalidDataAccessResourceUsageException("Order Not found for " + id)
        );
        return modelMapper.map(order, OrderRequestDto.class);
    }

    public OrderRequestDto createOrder(OrderRequestDto orderRequestDto) {
        Double totalPrice = inventoryOpenFeignClient.reduceStocks(orderRequestDto);

        Order order = modelMapper.map(orderRequestDto, Order.class);
        for (OrderItem item : order.getItems()) {
            item.setOrder(order);
        }
        order.setTotalPrice(totalPrice);
        order.setOrderStatus(OrderStatus.PENDING);
        Order savedOrder = orderRepository.save(order);

        return modelMapper.map(savedOrder, OrderRequestDto.class);
    }
}
