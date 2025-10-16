package com.example.pizzaproduct.repository;

import com.example.pizzaproduct.Model.Catalog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CatalogRepository extends JpaRepository<Catalog,Long> {
    List<Catalog> findByActiveTrue();
}
