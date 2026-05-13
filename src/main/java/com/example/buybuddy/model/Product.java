package com.example.buybuddy.model;

import lombok.Data;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Data
@Table(name = "product")
public class Product {
    @Id
    @GeneratedValue
    private long id;

    private String name;
    private String category;
    private Double price;
    private Long quantity;
}