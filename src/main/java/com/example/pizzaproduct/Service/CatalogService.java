package com.example.pizzaproduct.Service;

import com.example.pizzaproduct.Model.Catalog;
import com.example.pizzaproduct.repository.CatalogRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CatalogService {
    private final CatalogRepository catalogRepository;
    public CatalogService(CatalogRepository catalogRepository) {
        this.catalogRepository = catalogRepository;
    }
    public List<Catalog> findAll(){
        return catalogRepository.findByActiveTrue();
    }
    public Catalog findById(Long id){
        return catalogRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("каталог не найден шма"));
    }

    public Catalog addCatalog(Catalog catalog){
        catalog.setActive(true);
        return catalogRepository.save(catalog);
    }
    public void deleteCatalog(Long id) {
        Catalog catalog = findById(id);
        catalog.setActive(false);
        catalogRepository.save(catalog);
    }
}

