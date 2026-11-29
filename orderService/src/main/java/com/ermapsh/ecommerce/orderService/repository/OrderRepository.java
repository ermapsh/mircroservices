package com.ermapsh.ecommerce.orderService.repository;

import com.ermapsh.ecommerce.orderService.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
