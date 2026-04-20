package com.example.orderservice.service;

import com.example.orderservice.model.Order;
import com.example.orderservice.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private RestTemplate restTemplate;

    // CREATE ORDER
    public Order saveOrder(Order order) {
        return orderRepository.save(order);
    }

    // GET ALL
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    // GET ORDER + USER INFO 🔥
    public String getOrderWithUser(Long id) {

        Order order = orderRepository.findById(id).orElse(null);

        // 🔥 CALL USER SERVICE
        String user = restTemplate.getForObject(
                "http://USER-SERVICE/users/" + order.getUserId(),
                String.class
        );

        return "Order: " + order.getProduct() +
                " | Quantity: " + order.getQuantity() +
                " | User: " + user;
    }
}