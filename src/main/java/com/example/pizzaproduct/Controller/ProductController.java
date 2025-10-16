package com.example.pizzaproduct.Controller;

import com.example.pizzaproduct.Model.Catalog;
import com.example.pizzaproduct.Model.Product;
import com.example.pizzaproduct.Service.CatalogService;
import com.example.pizzaproduct.Service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.security.Principal;

@Controller
public class ProductController {

    private final ProductService productService;
    private final CatalogService catalogService;

    public ProductController(ProductService productService, CatalogService catalogService) {
        this.productService = productService;
        this.catalogService = catalogService;
    }

    @GetMapping("/")
    public String allProducts(Model model, @RequestParam(required = false) Long catalogId) {
        if (catalogId != null) {
            model.addAttribute("products", productService.findByCatalogId(catalogId));
        } else {
            model.addAttribute("products", productService.findAll());
        }
        model.addAttribute("catalogs", catalogService.findAll());
        model.addAttribute("newProduct", new Product());
        model.addAttribute("newCatalog", new Catalog());
        return "index";
    }

    @PostMapping("/products/add")
    public String addProduct(@ModelAttribute Product product,
                             @RequestParam Long catalogId , @RequestParam("file1") MultipartFile file1,
                             @RequestParam("file2") MultipartFile file2,
                             @RequestParam("file3") MultipartFile file3 , Principal principal) throws IOException {
        productService.addProduct(product, catalogId , file1, file2, file3 , principal.getName());
        return "redirect:/";
    }

    @GetMapping("/products/delete/{id}")
    public String deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return "redirect:/";
    }

    @GetMapping("/products/edit/{id}")
    public String editProduct(@PathVariable Long id, Model model) {
        Product product = productService.findById(id);
        model.addAttribute("product", product);
        model.addAttribute("catalogs", catalogService.findAll());
        return "editProduct";
    }

    @PostMapping("/products/edit/{id}")
    public String updateProduct(@PathVariable Long id, @ModelAttribute Product product, @RequestParam Long catalogId) {
        Catalog catalog = catalogService.findById(catalogId);
        product.setCatalog(catalog);
        productService.updateProduct(id, product);
        return "redirect:/";
    }
    @GetMapping("/products/{id}")
    public String productInfo(@PathVariable Long id, Model model) {
        Product product = productService.findById(id);
        model.addAttribute("product", product);
        return "product-info";
    }
}



