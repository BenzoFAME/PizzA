package com.example.pizzaproduct.repository;

import com.example.pizzaproduct.Model.Cart;
import com.example.pizzaproduct.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CartRepository extends JpaRepository<Cart, Long> {
    //Optional<Cart> findCartBySessionId(String sessionId);
    Optional<Cart> findByUser(User user);
}

