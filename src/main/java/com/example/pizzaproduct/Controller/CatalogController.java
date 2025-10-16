package com.example.pizzaproduct.Controller;

import com.example.pizzaproduct.Model.Catalog;
import com.example.pizzaproduct.Model.Product;
import com.example.pizzaproduct.Service.CatalogService;
import com.example.pizzaproduct.Service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/catalog")
public class CatalogController {

    private final CatalogService catalogService;

    public CatalogController(CatalogService catalogService) {
        this.catalogService = catalogService;
    }


    @PostMapping("/add")
    public String addCatalog(@ModelAttribute Catalog catalog) {
        catalogService.addCatalog(catalog);
        return "redirect:/";
    }

    
    @GetMapping("/delete/{id}")
    public String deleteCatalog(@PathVariable Long id) {
        catalogService.deleteCatalog(id);
        return "redirect:/";
    }
}

