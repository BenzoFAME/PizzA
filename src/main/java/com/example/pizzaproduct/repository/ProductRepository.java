package com.example.pizzaproduct.repository;

import com.example.pizzaproduct.Model.Product;
import com.example.pizzaproduct.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByCatalogIdAndActiveTrue(Long catalogId);
    List<Product> findByActiveTrue();
    List<Product> findByUser(User user);

}

