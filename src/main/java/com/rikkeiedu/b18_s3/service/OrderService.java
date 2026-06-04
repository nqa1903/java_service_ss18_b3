package com.rikkeiedu.b18_s3.service;

import com.rikkeiedu.b18_s3.dto.OrderRequest;
import com.rikkeiedu.b18_s3.entity.Order;
import com.rikkeiedu.b18_s3.entity.OrderStatus;

import java.util.List;

public interface OrderService {

    Order createOrder(OrderRequest request);

    List<Order> getMyOrders();

    List<Order> getAllOrders();

    Order updateStatus(Long orderId, OrderStatus status);
}