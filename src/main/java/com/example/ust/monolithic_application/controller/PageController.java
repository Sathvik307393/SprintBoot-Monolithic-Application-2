package com.example.ust.monolithic_application.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.example.ust.monolithic_application.service.UserService;
import com.example.ust.monolithic_application.service.OrderService;
import com.example.ust.monolithic_application.entity.Order;
import com.example.ust.monolithic_application.entity.User;

@Controller
public class PageController {

    private final UserService userService;
    private final OrderService orderService;

    public PageController(UserService userService, OrderService orderService) {
        this.userService = userService;
        this.orderService = orderService;
    }

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/users-page")
    public String usersPage(Model model) {
        model.addAttribute("users", userService.getAllUsers());
        return "users";
    }

    @PostMapping("/add-user")
    public String addUser(User user) {
        userService.createUser(user);
        return "redirect:/users-page";
    }

    @GetMapping("/orders-page")
    public String ordersPage(Model model) {
        model.addAttribute("orders", orderService.getAllOrders());
        return "orders";
    }

    @PostMapping("/add-order")
    public String addOrder(@RequestParam String productName,
                           @RequestParam int quantity,
                           @RequestParam Long userId) {

        User user = new User();
        user.setId(userId);

        Order order = new Order();
        order.setProductName(productName);
        order.setQuantity(quantity);
        order.setUser(user);

        orderService.createOrder(order);

        return "redirect:/orders-page";
    }
}