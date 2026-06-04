package com.rikkeiedu.b18_s3.controller;

import com.rikkeiedu.b18_s3.dto.OrderRequest;
import com.rikkeiedu.b18_s3.entity.Order;
import com.rikkeiedu.b18_s3.entity.OrderStatus;
import com.rikkeiedu.b18_s3.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    @PreAuthorize("hasRole('CUSTOMER')")
    public Order createOrder(
            @RequestBody OrderRequest request) {

        return orderService.createOrder(request);
    }

    @GetMapping("/my")
    @PreAuthorize("hasRole('CUSTOMER')")
    public List<Order> myOrders() {

        return orderService.getMyOrders();
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('STAFF','ADMIN')")
    public List<Order> getAllOrders() {

        return orderService.getAllOrders();
    }

    @PutMapping("/{id}/status")
    @PreAuthorize("hasRole('STAFF')")
    public Order updateStatus(
            @PathVariable Long id,
            @RequestParam OrderStatus status) {

        return orderService.updateStatus(id, status);
    }
}