package com.example.e_commerce.schema;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Builder
public class Product extends BaseEntity {

    private String title;
    private String description;
    private double price;
    private int quantity;
    private String imageUrl;
    private double rating;
    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

}
