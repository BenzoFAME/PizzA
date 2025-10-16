package com.example.pizzaproduct.Service;

import com.example.pizzaproduct.Model.Catalog;
import com.example.pizzaproduct.Model.Image;
import com.example.pizzaproduct.Model.Product;
import com.example.pizzaproduct.Model.User;
import com.example.pizzaproduct.repository.CartItemRepository;
import com.example.pizzaproduct.repository.CatalogRepository;
import com.example.pizzaproduct.repository.ImageRepository;
import com.example.pizzaproduct.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final CatalogRepository catalogRepository;
    private final CartItemRepository cartItemRepository;
    private final ImageRepository imageRepository;
    private final UserService userService;

    public ProductService(ProductRepository productRepository,
                          CatalogRepository catalogRepository,
                          CartItemRepository cartItemRepository,ImageRepository imageRepository , UserService userService) {
        this.productRepository = productRepository;
        this.catalogRepository = catalogRepository;
        this.cartItemRepository = cartItemRepository;
        this.imageRepository = imageRepository;
        this.userService = userService;
    }
    public List<Product> findAll() {
        return productRepository.findByActiveTrue();
    }

    public List<Product> findByCatalogId(Long catalogId) {
        return productRepository.findByCatalogIdAndActiveTrue(catalogId);
    }

    public Product findById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Продукт с id " + id + " не найден"));
    }


    public List<Product> findByUser(User user) {
        return productRepository.findByUser(user);
    }


    public void addProduct(Product product, Long catalogId , MultipartFile file1 , MultipartFile file2, MultipartFile file3 , String userEmail) throws IOException {
        Catalog catalog = catalogRepository.findById(catalogId)
                .orElseThrow(() -> new RuntimeException("Каталог не найден"));
        product.setCatalog(catalog);
        User user = userService.findByEmail(userEmail);
        product.setUser(user);


        List<MultipartFile> files = List.of(file1, file2, file3);
        boolean previewSet = false;
        for (MultipartFile file : files) {
            if (file != null && file.getSize() != 0) {
                Image image = toImageEntity(file);
                if (!previewSet) {
                    image.setPreviewImages(true);
                    previewSet = true;
                }
                product.addImageToProduct(image);
            }
        }
        Product savedProduct = productRepository.save(product);
        if (!savedProduct.getImages().isEmpty()) {
            savedProduct.setPreviewImageId(savedProduct.getImages().get(0).getId());
            productRepository.save(savedProduct);
        }
    }
    private Image toImageEntity(MultipartFile file) throws IOException {
        Image image = new Image();
        image.setName(file.getName());
        image.setOriginalFileName(file.getOriginalFilename());
        image.setContentType(file.getContentType());
        image.setSize(file.getSize());
        image.setBytes(file.getBytes());
        return image;
    }

    @Transactional
    public void deleteProduct(Long id) {
        Product product = findById(id);
        product.setActive(false);
        productRepository.save(product);
    }

    public void updateProduct(Long id, Product updatedProduct) {
        Product product = findById(id);
        product.setName(updatedProduct.getName());
        product.setDescription(updatedProduct.getDescription());
        product.setPrice(updatedProduct.getPrice());
        product.setCatalog(updatedProduct.getCatalog());
        productRepository.save(product);
    }
}


