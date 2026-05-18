package com.foodapp.service;

import com.foodapp.entity.Order;
import com.foodapp.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository repository;

    public Order placeOrder(Order order) {
        order.setStatus("PLACED");
        return repository.save(order);
    }

    public List<Order> getOrders() {
        return repository.findAll();
    }
}