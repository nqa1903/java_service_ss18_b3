package com.rikkeiedu.b18_s3.service.impl;

import com.rikkeiedu.b18_s3.dto.OrderItemRequest;
import com.rikkeiedu.b18_s3.dto.OrderRequest;
import com.rikkeiedu.b18_s3.entity.*;
import com.rikkeiedu.b18_s3.repository.OrderRepository;
import com.rikkeiedu.b18_s3.repository.ProductRepository;
import com.rikkeiedu.b18_s3.repository.UserRepository;
import com.rikkeiedu.b18_s3.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    @Override
    public Order createOrder(OrderRequest request) {

        Authentication auth =
                SecurityContextHolder.getContext().getAuthentication();

        User user =
                userRepository.findByUsername(auth.getName())
                        .orElseThrow();

        Order order = new Order();
        order.setCreatedDate(LocalDateTime.now());
        order.setStatus(OrderStatus.PENDING);
        order.setUser(user);

        List<OrderItem> items = new ArrayList<>();
        double total = 0;

        for (OrderItemRequest itemRequest : request.getItems()) {

            Product product =
                    productRepository.findById(itemRequest.getProductId())
                            .orElseThrow();

            OrderItem item = new OrderItem();
            item.setOrder(order);
            item.setProduct(product);
            item.setQuantity(itemRequest.getQuantity());
            item.setPriceBuy(product.getPrice());

            total += product.getPrice() * itemRequest.getQuantity();

            items.add(item);
        }

        order.setOrderItems(items);
        order.setTotalMoney(total);

        return orderRepository.save(order);
    }

    @Override
    public List<Order> getMyOrders() {

        Authentication auth =
                SecurityContextHolder.getContext().getAuthentication();

        User user =
                userRepository.findByUsername(auth.getName())
                        .orElseThrow();

        return orderRepository.findByUserId(user.getId());
    }

    @Override
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @Override
    public Order updateStatus(Long orderId, OrderStatus status) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow();

        order.setStatus(status);

        return orderRepository.save(order);
    }
}