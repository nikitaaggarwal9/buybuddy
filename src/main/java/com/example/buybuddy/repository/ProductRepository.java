package com.example.buybuddy.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.buybuddy.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}