package com.example.pizzaproduct.repository;

import com.example.pizzaproduct.Model.Image;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ImageRepository extends JpaRepository<Image, Long> {
}
