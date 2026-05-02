package com.klef.fsad.exam.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.klef.fsad.exam.model.Order;
import com.klef.fsad.exam.service.OrderService;

@RestController
@RequestMapping("/orders_table")
public class OrderController {

    @Autowired
    private OrderService service;

    // POST - Add Order
    @PostMapping("/add")
    public Order addOrder(@RequestBody Order order) {
        return service.addOrder(order);
    }

    // GET - Get Orders
    @GetMapping
    public List<Order> getOrders() {
        return service.getAllOrders();
    }
}