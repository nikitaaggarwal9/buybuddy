package com.example.buybuddy.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.buybuddy.model.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
} 