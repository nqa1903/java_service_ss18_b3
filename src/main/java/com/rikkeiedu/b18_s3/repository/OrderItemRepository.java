package com.rikkeiedu.b18_s3.repository;

import com.rikkeiedu.b18_s3.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}