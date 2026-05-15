package com.example.buybuddy.service.implementation;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.buybuddy.dto.OrderRequest;
import com.example.buybuddy.exception.ResourceNotFoundException;
import com.example.buybuddy.model.Customer;
import com.example.buybuddy.model.Order;
import com.example.buybuddy.model.Product;
import com.example.buybuddy.repository.CustomerRepository;
import com.example.buybuddy.repository.OrderRepository;
import com.example.buybuddy.repository.ProductRepository;
import com.example.buybuddy.service.OrderService;


@Service
public class OrderServiceImpl implements OrderService {
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private ProductRepository productRepository;

    @Override
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
    
    @Override
    public Order getOrderById(Long id) {
        return orderRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Customer not found with given id"));
    }

    @Override
    public Order createOrder(OrderRequest orderRequest) {
        Customer customer = customerRepository.findById(orderRequest.getCustomerId()).orElseThrow(() -> new ResourceNotFoundException("Customer not found!"));
        // List<Product> products = productRepository.findAllById(orderRequest.getProductIds());
        
        List<Product> products = new ArrayList<>();
        for(Long id: orderRequest.getProductIds()) {
            Product p = productRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Product not found with id "+ id));
            products.add(p);
        }

        if(products.size() < orderRequest.getProductIds().size()) {
            throw new ResourceNotFoundException("Few products are out of stock!");
        }

        Double total = 0.0;
        for(Product product: products) {
            if(product != null && product.getPrice() != null) 
                total += product.getPrice();
        }

        Order order = new Order();
        order.setCustomer(customer);
        order.setProducts(products);
        order.setOrderDate(LocalDateTime.now());
        order.setTotalPrice(total);
        
        return orderRepository.save(order);
    }

    @Override 
    public void deleteOrder(Long id) {
        Order order = getOrderById(id);
        orderRepository.delete(order);
    }
}