package com.example.pizzaproduct.repository;

import com.example.pizzaproduct.Model.Order;
import com.example.pizzaproduct.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order , Long> {
    List<Order> findByUser(User user);
}
