package com.example.ust.monolithic_application.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.example.ust.monolithic_application.entity.Order;
import com.example.ust.monolithic_application.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public Order createOrder(@RequestBody OrderRequest request) {
        return orderService.createOrder(
                request.getProductName(),
                request.getQuantity(),
                request.getUserId()
        );
    }

    @GetMapping
    public List<Order> getOrders() {
        return orderService.getAllOrders();
    }
}