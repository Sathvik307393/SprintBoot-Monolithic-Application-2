package com.example.ust.monolithic_application.service;

import org.springframework.stereotype.Service;
import java.util.List;
import com.example.ust.monolithic_application.entity.Order;
import com.example.ust.monolithic_application.repository.OrderRepository;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;

    public OrderService(OrderRepository orderRepository,
                        UserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
    }

    public Order createOrder(String productName, int quantity, Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Order order = new Order();
        order.setProductName(productName);
        order.setQuantity(quantity);
        order.setUser(user);

        return orderRepository.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
}