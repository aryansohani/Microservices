package com.example.orderservice.controller;

import com.example.orderservice.model.Order;
import com.example.orderservice.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    // CREATE
    @PostMapping
    public Order createOrder(@RequestBody Order order) {
        return orderService.saveOrder(order);
    }

    // GET ALL
    @GetMapping
    public List<Order> getOrders() {
        return orderService.getAllOrders();
    }

    // 🔥 GET ORDER WITH USER DATA
    @GetMapping("/{id}")
    public String getOrder(@PathVariable Long id) {
        return orderService.getOrderWithUser(id);
    }
}