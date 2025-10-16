package com.example.pizzaproduct.repository;

import com.example.pizzaproduct.Model.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemReposiry extends JpaRepository<OrderItem, Long> {
}
