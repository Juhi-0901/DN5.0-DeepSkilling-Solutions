package com.deepskilling.order.controller;

import com.deepskilling.order.client.UserClient;
import com.deepskilling.order.model.Order;
import com.deepskilling.order.repository.OrderRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderRepository repo;
    private final UserClient userClient;

    public OrderController(OrderRepository repo, UserClient userClient) {
        this.repo = repo; this.userClient = userClient;
    }

    @GetMapping public List<Order> all() { return repo.findAll(); }

    @GetMapping("/user/{userId}")
    public Map<String, Object> ordersForUser(@PathVariable Long userId) {
        Map<String, Object> user = userClient.getUser(userId);
        List<Order> orders = repo.findByUserId(userId);
        return Map.of("user", user, "orders", orders);
    }

    @PostMapping public Order create(@RequestBody Order o) { return repo.save(o); }
}
