package com.example.buybuddy.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
// import org.springframework.data.jpa.repository.Query;

import com.example.buybuddy.model.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> { // <entity_type, ID>
    List<Customer> findByEmail(String email);
    // breaks down to: find -> Select, By -> where, Email == email
    
    // List<Customer> findByEmailAndAge(String name, int age);
    // breaks down to: find -> Select, By -> where, Email == email && Age == age

    // @Query("Select * from customer, product where name = ? and ?....")
    // List<Customer> customQuery(String name, int x);
}