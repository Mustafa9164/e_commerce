package com.example.e_commerce.service;

import com.example.e_commerce.dtos.CreateProductRequestDto;
import com.example.e_commerce.dtos.GetProductResponseDto;
import com.example.e_commerce.repository.CategoryRepository;
import com.example.e_commerce.repository.ProductRepository;
import com.example.e_commerce.schema.Category;
import com.example.e_commerce.schema.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    private final CategoryService categoryService;

    public List<GetProductResponseDto> getAllProducts() {
        return productRepository.findAll().stream()
                .map(product -> GetProductResponseDto.builder()
                        .title(product.getTitle())
                        .description(product.getDescription())
                        .price(product.getPrice())
                        .quantity(product.getQuantity())
                        .imageUrl(product.getImageUrl())
                        .rating(product.getRating())
                        .build())
                .collect(Collectors.toList());
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
    }

    public Product createProduct(@RequestBody CreateProductRequestDto createProductRequestDto) {

  /*      Category category = categoryService.getCategoryById(createProductRequestDto.getCategoryId());*/

        Product product = Product.builder()
                .title(createProductRequestDto.getTitle())
                .description(createProductRequestDto.getDescription())
                .price(createProductRequestDto.getPrice())
                .quantity(createProductRequestDto.getQuantity())
                .imageUrl(createProductRequestDto.getImageUrl())
                .rating(createProductRequestDto.getRating())
                /*.category(category)*/
                .build();

        return productRepository.save(product);
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    public List<Product> getProductsByCategory(String category) {
        return productRepository.findByCategory(category);
    }
}

