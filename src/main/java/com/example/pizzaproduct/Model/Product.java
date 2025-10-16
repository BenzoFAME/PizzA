package com.example.pizzaproduct.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@Table(name = "product")
@AllArgsConstructor
@NoArgsConstructor
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name = "description")
    private String description;

    @Column(name = "price")
    private Double price;
    private boolean active = true;
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    private Catalog catalog;
    @OneToMany(cascade = CascadeType.ALL , fetch = FetchType.EAGER , mappedBy = "product")
    private List<Image> images = new ArrayList<>();
    private Long previewImageId;

    public void addImageToProduct(Image image) {
        image.setProduct(this);
        images.add(image);
    }
}

