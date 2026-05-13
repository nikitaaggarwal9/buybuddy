package com.example.buybuddy.service;

import java.util.List;

import com.example.buybuddy.dto.OrderRequest;
import com.example.buybuddy.model.Order;

public interface OrderService {
    List<Order> getAllOrders();
    Order getOrderById(Long id);
    Order createOrder(OrderRequest orderRequest);
    void deleteOrder(Long id);
}